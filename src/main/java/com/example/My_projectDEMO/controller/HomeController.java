package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.Product;
import com.example.My_projectDEMO.model.Coupon;
import com.example.My_projectDEMO.repository.CouponRepository;
import com.example.My_projectDEMO.repository.CouponUsageLogRepository;
import com.example.My_projectDEMO.service.ProductService;
import com.example.My_projectDEMO.service.BannerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private ProductService productService;
    @Autowired
    private BannerService bannerService;

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private CouponUsageLogRepository usageLogRepository;

    @GetMapping("/")
    public String home(@RequestParam(value = "keyword", required = false) String keyword, Model model,
            HttpSession session) {
        List<Product> products;

        if (keyword != null && !keyword.trim().isEmpty()) {

            products = productService.searchProducts(keyword.trim());
            model.addAttribute("keyword", keyword.trim());
            model.addAttribute("searchMessage",
                    "Tìm thấy " + products.size() + " sản phẩm cho từ khóa: \"" + keyword.trim() + "\"");
        } else {

            products = productService.getAllProducts();
            model.addAttribute("keyword", "");
        }

        model.addAttribute("banners", bannerService.getAllBanners());
        model.addAttribute("products", products);
        return "home";
    }

    @GetMapping("/home")
    public String homeAlias(@RequestParam(value = "keyword", required = false) String keyword, Model model) {

        if (keyword != null && !keyword.trim().isEmpty()) {
            return "redirect:/?keyword=" + keyword.trim();
        }
        return "redirect:/";
    }

    /**
     * Danh sách mã giảm giá cho user - Hiển thị TẤT CẢ mã không lọc
     */
    @GetMapping("/coupons/available")
    public String availableCoupons(Model model) {
        // Lấy tất cả coupon không lọc điều kiện
        List<Coupon> allCoupons = couponRepository.findAll();

        System.out.println("=== DEBUG COUPONS ===");
        System.out.println("Total coupons found: " + allCoupons.size());

        // Cập nhật usedCount thực tế cho hiển thị
        allCoupons.forEach(coupon -> {
            Long actualUsedCount = usageLogRepository.countByCouponId(coupon.getId());
            coupon.setUsedCount(actualUsedCount.intValue());
            System.out.println(
                    "Coupon: " + coupon.getCode() + " - Active: " + coupon.getActive() + " - Used: " + actualUsedCount);
        });

        System.out.println("=== END DEBUG ===");

        model.addAttribute("coupons", allCoupons);
        return "coupons-user";
    }
}