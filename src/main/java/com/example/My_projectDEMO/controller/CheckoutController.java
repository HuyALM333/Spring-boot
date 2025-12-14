package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.*;
import com.example.My_projectDEMO.repository.CouponRepository;
import com.example.My_projectDEMO.repository.CouponRuleRepository;
import com.example.My_projectDEMO.service.*;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Controller
public class CheckoutController {
    private static final Logger log = LoggerFactory.getLogger(CheckoutController.class);

    @Autowired
    private CartService cartService;
    @Autowired
    private UserService userService;
    @Autowired
    private CheckoutService checkoutService;
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private CouponRepository couponRepository;
    @Autowired
    private CouponRuleRepository couponRuleRepository;
    @Autowired
    private CouponRuleEngine ruleEngine;
    @Autowired
    private StockValidationService stockValidationService;

    @GetMapping("/checkout")
    public String checkoutForm(HttpSession session, Model model) {
        // Lấy userId từ session
        Long userId = (Long) session.getAttribute("userId");

        // Lấy giỏ hàng
        Cart cart = cartService.getCart(session, userId);
        List<CartItem> allItems = cart.getItems();

        if (allItems.isEmpty()) {
            return "redirect:/cart?error=Giỏ hàng rỗng";
        }

        // Lấy danh sách sản phẩm đã chọn từ session
        @SuppressWarnings("unchecked")
        List<Long> selectedItemIds = (List<Long>) session.getAttribute("selectedCartItems");

        List<CartItem> items;
        if (selectedItemIds != null && !selectedItemIds.isEmpty()) {
            // Lọc chỉ các sản phẩm đã chọn
            items = allItems.stream()
                    .filter(item -> selectedItemIds.contains(item.getId()))
                    .toList();
        } else {
            // Nếu không có sản phẩm nào được chọn, hiển thị tất cả
            items = allItems;
        }

        if (items.isEmpty()) {
            return "redirect:/cart?error=Không có sản phẩm nào được chọn";
        }

        // Tính tổng tiền
        double total = items.stream()
                .mapToDouble(i -> i.getPriceAtAdd() * i.getQuantity())
                .sum();

        double shippingFee = 30000.0;
        double discount = 0.0;
        String appliedCouponCode = (String) session.getAttribute("appliedCouponCode");

        // Nếu có mã giảm giá đã apply
        if (appliedCouponCode != null) {
            Double sessionDiscount = (Double) session.getAttribute("couponDiscount");
            if (sessionDiscount != null) {
                discount = sessionDiscount;
            }
            model.addAttribute("appliedCoupon", appliedCouponCode);
        }

        double grandTotal = total + shippingFee - discount;

        model.addAttribute("items", items);
        model.addAttribute("total", total);
        model.addAttribute("shippingFee", shippingFee);
        model.addAttribute("discount", discount);
        model.addAttribute("grandTotal", grandTotal);

        // Nếu đã đăng nhập, lấy thông tin user
        if (userId != null) {
            Optional<User> userOpt = userService.findById(userId);
            if (userOpt.isPresent()) {
                model.addAttribute("user", userOpt.get());
            }
        }

        return "checkout"; // render checkout.html
    }

    @PostMapping("/checkout/pay")
    public String processPayment(HttpSession session,
            @RequestParam(required = false) String customerName,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String address,
            @RequestParam String paymentMethod,
            Model model) {

        Long userId = (Long) session.getAttribute("userId");
        Cart cart = cartService.getCart(session, userId);
        List<CartItem> allItems = cart.getItems();

        // Lấy danh sách sản phẩm đã chọn từ session
        @SuppressWarnings("unchecked")
        List<Long> selectedItemIds = (List<Long>) session.getAttribute("selectedCartItems");

        List<CartItem> items;
        if (selectedItemIds != null && !selectedItemIds.isEmpty()) {
            // Lọc chỉ các sản phẩm đã chọn
            items = allItems.stream()
                    .filter(item -> selectedItemIds.contains(item.getId()))
                    .toList();
        } else {
            // Nếu không có sản phẩm nào được chọn, xử lý tất cả
            items = allItems;
        }

        // Kiểm tra giỏ hàng
        if (items == null || items.isEmpty()) {
            model.addAttribute("error", "Giỏ hàng rỗng");
            return "checkout";
        }

        // Nếu chưa đăng nhập, yêu cầu thông tin guest
        if (userId == null) {
            if (customerName == null || customerName.trim().isEmpty() ||
                    email == null || email.trim().isEmpty() ||
                    phone == null || phone.trim().isEmpty() ||
                    address == null || address.trim().isEmpty()) {

                model.addAttribute("error", "Vui lòng điền đầy đủ thông tin");
                model.addAttribute("items", items);
                double total = items.stream().mapToDouble(i -> i.getPriceAtAdd() * i.getQuantity()).sum();
                model.addAttribute("total", total);
                model.addAttribute("shippingFee", 30000.0);
                model.addAttribute("grandTotal", total + 30000.0);
                return "checkout";
            }
        }

        // Tính tổng tiền
        double total = items.stream()
                .mapToDouble(i -> i.getPriceAtAdd() * i.getQuantity())
                .sum();

        // VALIDATE TỒN KHO TRƯỚC KHI TẠO ORDER
        List<String> stockErrors = stockValidationService.validateCartItems(items);
        if (!stockErrors.isEmpty()) {
            model.addAttribute("error", "Không thể đặt hàng:\n" + String.join("\n", stockErrors));
            model.addAttribute("items", items);
            model.addAttribute("total", total);
            model.addAttribute("shippingFee", 30000.0);
            model.addAttribute("grandTotal", total + 30000.0);

            if (userId != null) {
                userService.findById(userId).ifPresent(user -> model.addAttribute("user", user));
            }

            return "checkout";
        }

        try {
            // Lấy thông tin coupon từ session (nếu có)
            Long couponId = (Long) session.getAttribute("couponId");
            Double couponDiscount = (Double) session.getAttribute("couponDiscount");

            // Xử lý đơn hàng với coupon
            PaymentMethod payMethod = PaymentMethod.valueOf(paymentMethod.toUpperCase());
            Long orderId = checkoutService.processOrder(session, userId, items,
                    customerName, email, phone, address, payMethod, couponId, couponDiscount);

            // Tạo Payment entity
            Order order = checkoutService.getOrderById(orderId).orElse(null);
            if (order != null) {
                Payment payment = paymentService.createPayment(order, payMethod, total + 30000.0);
                log.info("Đã tạo Payment ID: {} cho Order ID: {}", payment.getId(), orderId);
            }

            // QUAN TRỌNG: KHÔNG xóa cart items khi tạo order, chỉ xóa sau khi thanh toán
            // thành công
            // Cart items chỉ được xóa trong PaymentController sau khi mock/real payment
            // success
            // session.removeAttribute("selectedCartItems"); // REMOVED - Logic sai

            // Lưu sessionId vào order để có thể xóa cart của guest user sau khi thanh toán
            // thành công
            if (userId == null) {
                session.setAttribute("orderSessionMapping_" + orderId, session.getId());
            }

            // Redirect đến payment waiting page thay vì checkout_success
            return "redirect:/payment/waiting?orderId=" + orderId;

        } catch (Exception ex) {
            log.error("Lỗi xử lý đơn hàng: ", ex);
            model.addAttribute("error", "Lỗi xử lý đơn hàng: " + ex.getMessage());
            model.addAttribute("items", items);
            model.addAttribute("total", total);
            model.addAttribute("shippingFee", 30000.0);
            model.addAttribute("grandTotal", total + 30000.0);

            // Nếu đã đăng nhập, thêm lại thông tin user
            if (userId != null) {
                userService.findById(userId).ifPresent(user -> model.addAttribute("user", user));
            }
            return "checkout";
        }
    }

    /**
     * Apply coupon code
     */
    @PostMapping("/checkout/apply-coupon")
    public String applyCoupon(@RequestParam String couponCode,
            HttpSession session,
            RedirectAttributes redirectAttributes) {
        try {
            Long userId = (Long) session.getAttribute("userId");

            // Tìm coupon
            Optional<Coupon> couponOpt = couponRepository.findByCode(couponCode.trim().toUpperCase());
            if (couponOpt.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Mã giảm giá không tồn tại!");
                return "redirect:/checkout";
            }

            Coupon coupon = couponOpt.get();

            // Validate cơ bản
            if (coupon.getActive() != Active.ON) {
                redirectAttributes.addFlashAttribute("error", "Mã giảm giá không còn hiệu lực!");
                return "redirect:/checkout";
            }

            LocalDateTime now = LocalDateTime.now();
            if (coupon.getStartsAt() != null && now.isBefore(coupon.getStartsAt())) {
                redirectAttributes.addFlashAttribute("error", "Mã giảm giá chưa đến thời gian sử dụng!");
                return "redirect:/checkout";
            }
            if (coupon.getEndsAt() != null && now.isAfter(coupon.getEndsAt())) {
                redirectAttributes.addFlashAttribute("error", "Mã giảm giá đã hết hạn!");
                return "redirect:/checkout";
            }

            // Lấy giỏ hàng và items
            Cart cart = cartService.getCart(session, userId);
            @SuppressWarnings("unchecked")
            List<Long> selectedItemIds = (List<Long>) session.getAttribute("selectedCartItems");
            List<CartItem> items = selectedItemIds != null && !selectedItemIds.isEmpty()
                    ? cart.getItems().stream().filter(item -> selectedItemIds.contains(item.getId())).toList()
                    : cart.getItems();

            double total = items.stream().mapToDouble(i -> i.getPriceAtAdd() * i.getQuantity()).sum();

            // Kiểm tra đơn tối thiểu
            if (coupon.getMinOrderAmount() != null && total < coupon.getMinOrderAmount()) {
                redirectAttributes.addFlashAttribute("error",
                        "Đơn hàng tối thiểu " + String.format("%,.0f", coupon.getMinOrderAmount())
                                + "₫ để áp dụng mã này!");
                return "redirect:/checkout";
            }

            // Load rules và validate (nếu user đã login)
            List<CouponRule> rules = couponRuleRepository.findByCouponId(coupon.getId());
            if (userId != null && !rules.isEmpty()) {
                User user = userService.findById(userId).orElse(null);
                if (user != null) {
                    // Tạo mock order để validate rules
                    Order mockOrder = new Order();
                    mockOrder.setTotalAmount(total);
                    // TODO: Set order items if needed for rule validation

                    try {
                        ruleEngine.validateAllRules(mockOrder, user, rules);
                    } catch (Exception e) {
                        redirectAttributes.addFlashAttribute("error", e.getMessage());
                        return "redirect:/checkout";
                    }
                }
            }

            // Tính discount
            double discount = 0.0;
            double shippingFee = 30000.0;

            switch (coupon.getType()) {
                case PERCENT:
                    discount = total * (coupon.getValue() / 100.0);
                    break;
                case FIXED:
                    discount = coupon.getValue();
                    break;
                case FREE_SHIPPING:
                    discount = shippingFee;
                    break;
            }

            // Đảm bảo discount không vượt quá tổng tiền
            discount = Math.min(discount, total + shippingFee);

            // Lưu vào session
            session.setAttribute("appliedCouponCode", coupon.getCode());
            session.setAttribute("couponDiscount", discount);
            session.setAttribute("couponId", coupon.getId());

            redirectAttributes.addFlashAttribute("success",
                    "Áp dụng mã giảm giá thành công! Giảm " + String.format("%,.0f", discount) + "₫");
            return "redirect:/checkout";

        } catch (Exception e) {
            log.error("Error applying coupon: ", e);
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
            return "redirect:/checkout";
        }
    }

    /**
     * Remove applied coupon
     */
    @PostMapping("/checkout/remove-coupon")
    public String removeCoupon(HttpSession session, RedirectAttributes redirectAttributes) {
        session.removeAttribute("appliedCouponCode");
        session.removeAttribute("couponDiscount");
        session.removeAttribute("couponId");

        redirectAttributes.addFlashAttribute("success", "Đã xóa mã giảm giá!");
        return "redirect:/checkout";
    }
}