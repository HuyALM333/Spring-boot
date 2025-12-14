package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.*;
import com.example.My_projectDEMO.repository.*;
import com.example.My_projectDEMO.repository.CouponUsageLogRepository;
import com.example.My_projectDEMO.service.AdminActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/admin/coupons")
public class CouponController {

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private CouponRuleRepository couponRuleRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CouponUsageLogRepository usageLogRepository;

    @Autowired
    private AdminActivityService activityService;

    /**
     * Danh sách tất cả coupon (Admin)
     */
    @GetMapping
    public String listCoupons(Model model) {
        List<Coupon> coupons = couponRepository.findAll();

        System.out.println("=== ADMIN COUPON LIST DEBUG ===");
        System.out.println("Total coupons in DB: " + coupons.size());

        // Tính số lượt đã dùng thực tế từ CouponUsageLog
        coupons.forEach(coupon -> {
            Long actualUsedCount = usageLogRepository.countByCouponId(coupon.getId());
            System.out.println("Coupon ID: " + coupon.getId() + " | Code: " + coupon.getCode() +
                    " | DB usedCount: " + coupon.getUsedCount() +
                    " | Actual usage from log: " + actualUsedCount);
            coupon.setUsedCount(actualUsedCount.intValue());
        });

        model.addAttribute("coupons", coupons);
        model.addAttribute("activePage", "coupons");
        return "admin/coupons";
    }

    /**
     * Form tạo coupon mới
     */
    @GetMapping("/new")
    public String newCouponForm(Model model) {
        Coupon coupon = new Coupon();
        coupon.setActive(Active.ON); // sét trạng thái
        model.addAttribute("coupon", coupon);
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("ruleTypes", CouponRule.RuleType.values());
        return "admin/coupon-form";
    }

    /**
     * Form edit coupon
     */
    @GetMapping("/{id}/edit")
    public String editCouponForm(@PathVariable Long id, Model model) {
        Coupon coupon = couponRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Coupon not found"));

        List<CouponRule> rules = couponRuleRepository.findByCouponId(id);

        model.addAttribute("coupon", coupon);
        model.addAttribute("couponRules", rules);
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("ruleTypes", CouponRule.RuleType.values());
        return "admin/coupon-form";
    }

    /**
     * Lưu coupon (create hoặc update)
     */
    @PostMapping("/save")
    public String saveCoupon(
            @ModelAttribute Coupon coupon,
            @RequestParam(required = false) String rule_MIN_ORDER,
            @RequestParam(required = false) String rule_CATEGORY_ONLY,
            @RequestParam(required = false) String rule_PRODUCT_ONLY,
            @RequestParam(required = false) String rule_ONE_TIME_PER_USER,
            @RequestParam(required = false) String rule_TOTAL_USAGE_LIMIT,
            @RequestParam(required = false) String rule_NEW_CUSTOMER_ONLY,
            @RequestParam(required = false) String rule_VIP_ONLY,
            @RequestParam(required = false) String rule_FLASH_SALE_TIME_start,
            @RequestParam(required = false) String rule_FLASH_SALE_TIME_end,
            @RequestParam(required = false, defaultValue = "OFF") String active,
            RedirectAttributes redirectAttributes) {

        try {
            // Set active status
            coupon.setActive("ON".equalsIgnoreCase(active) ? Active.ON : Active.OFF);

            // Lưu coupon
            Coupon savedCoupon = couponRepository.save(coupon);

            // Xóa rules cũ nếu update
            if (coupon.getId() != null) {
                couponRuleRepository.findByCouponId(coupon.getId())
                        .forEach(couponRuleRepository::delete);
            }

            // Tạo rules mới
            if (rule_MIN_ORDER != null && !rule_MIN_ORDER.isEmpty()) {
                CouponRule rule = new CouponRule(savedCoupon, CouponRule.RuleType.MIN_ORDER);
                rule.setNumericValue(Double.parseDouble(rule_MIN_ORDER));
                couponRuleRepository.save(rule);
            }

            if (rule_CATEGORY_ONLY != null && !rule_CATEGORY_ONLY.isEmpty()) {
                CouponRule rule = new CouponRule(savedCoupon, CouponRule.RuleType.CATEGORY_ONLY);
                rule.setCategoryId(Integer.parseInt(rule_CATEGORY_ONLY));
                couponRuleRepository.save(rule);
            }

            if (rule_PRODUCT_ONLY != null && !rule_PRODUCT_ONLY.isEmpty()) {
                CouponRule rule = new CouponRule(savedCoupon, CouponRule.RuleType.PRODUCT_ONLY);
                rule.setProductId(Integer.parseInt(rule_PRODUCT_ONLY));
                couponRuleRepository.save(rule);
            }

            if (rule_ONE_TIME_PER_USER != null) {
                CouponRule rule = new CouponRule(savedCoupon, CouponRule.RuleType.ONE_TIME_PER_USER);
                rule.setBooleanValue(true);
                couponRuleRepository.save(rule);
            }

            if (rule_TOTAL_USAGE_LIMIT != null && !rule_TOTAL_USAGE_LIMIT.isEmpty()) {
                CouponRule rule = new CouponRule(savedCoupon, CouponRule.RuleType.TOTAL_USAGE_LIMIT);
                rule.setNumericValue(Double.parseDouble(rule_TOTAL_USAGE_LIMIT));
                couponRuleRepository.save(rule);
            }

            if (rule_NEW_CUSTOMER_ONLY != null) {
                CouponRule rule = new CouponRule(savedCoupon, CouponRule.RuleType.NEW_CUSTOMER_ONLY);
                rule.setBooleanValue(true);
                couponRuleRepository.save(rule);
            }

            if (rule_VIP_ONLY != null) {
                CouponRule rule = new CouponRule(savedCoupon, CouponRule.RuleType.VIP_ONLY);
                rule.setBooleanValue(true);
                couponRuleRepository.save(rule);
            }

            if (rule_FLASH_SALE_TIME_start != null && rule_FLASH_SALE_TIME_end != null &&
                    !rule_FLASH_SALE_TIME_start.isEmpty() && !rule_FLASH_SALE_TIME_end.isEmpty()) {
                CouponRule rule = new CouponRule(savedCoupon, CouponRule.RuleType.FLASH_SALE_TIME);
                rule.setStartTime(LocalDateTime.parse(rule_FLASH_SALE_TIME_start));
                rule.setEndTime(LocalDateTime.parse(rule_FLASH_SALE_TIME_end));
                couponRuleRepository.save(rule);
            }

            // Log activity
            String action = coupon.getId() != null ? "EDIT" : "ADD";
            String desc = coupon.getId() != null ? "Cập nhật coupon: " : "Tạo coupon mới: ";
            activityService.logActivity(action, "COUPON", savedCoupon.getId(),
                    desc + savedCoupon.getCode() + " (giảm " + savedCoupon.getValue() + ")");

            redirectAttributes.addFlashAttribute("success", "Coupon đã được lưu thành công!");
            return "redirect:/admin/coupons";

        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
            return "redirect:/admin/coupons/new";
        }
    }

    /**
     * Coupon coupon = couponRepository.findById(id).orElse(null);
     * 
     * // Xóa rules trước
     * couponRuleRepository.findByCouponId(id)
     * .forEach(couponRuleRepository::delete);
     * 
     * // Xóa coupon
     * couponRepository.deleteById(id);
     * 
     * // Log activity
     * activityService.logActivity("DELETE", "COUPON", id,
     * "Xóa coupon" + (coupon != null ? ": " + coupon.getCode() : " #" + id)
     * // Xóa rules trước
     * couponRuleRepository.findByCouponId(id)
     * .forEach(couponRuleRepository::delete);
     * 
     * // Xóa coupon
     * couponRepository.deleteById(id);
     * 
     * redirectAttributes.addFlashAttribute("success", "Coupon đã được xóa!");
     * return "redirect:/admin/coupons";
     * 
     * } catch (Exception e) {
     * redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
     * return "redirect:/admin/coupons";
     * }
     * }
     * 
     * /**
     * Trạng thái kích hoạt/deactivate coupon
     */
    @PostMapping("/{id}/toggle")
    public String toggleActive(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            Coupon coupon = couponRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Coupon not found"));

            Active oldStatus = coupon.getActive();
            coupon.setActive(coupon.getActive() == Active.ON ? Active.OFF : Active.ON);
            couponRepository.save(coupon);

            // Log activity
            activityService.logActivity("EDIT", "COUPON", id,
                    "Thay đổi trạng thái coupon " + coupon.getCode() + ": " + oldStatus + " → " + coupon.getActive());

            redirectAttributes.addFlashAttribute("success", "Trạng thái đã được cập nhật!");
            return "redirect:/admin/coupons";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
            return "redirect:/admin/coupons";
        }
    }
}
