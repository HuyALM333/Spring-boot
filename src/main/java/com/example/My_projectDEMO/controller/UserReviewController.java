package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.*;
import com.example.My_projectDEMO.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Controller xử lý đánh giá từ phía User
 */
@Controller
@RequestMapping("/reviews")
public class UserReviewController {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    /**
     * Submit review cho sản phẩm
     * URL: POST /reviews/submit
     */
    @PostMapping("/submit")
    public String submitReview(@RequestParam Long productId,
            @RequestParam Integer rating,
            @RequestParam(required = false) String comment,
            RedirectAttributes redirectAttributes) {
        try {
            // Lấy user đang login
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth == null || !auth.isAuthenticated() || auth.getPrincipal().equals("anonymousUser")) {
                redirectAttributes.addFlashAttribute("error", "Vui lòng đăng nhập để đánh giá!");
                return "redirect:/login";
            }

            String email = auth.getName();
            Optional<User> userOpt = userRepository.findByEmail(email);
            if (userOpt.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Không tìm thấy thông tin người dùng!");
                return "redirect:/products/" + productId;
            }

            User user = userOpt.get();

            // Kiểm tra sản phẩm có tồn tại
            Optional<Product> productOpt = productRepository.findById(productId.intValue());
            if (productOpt.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Không tìm thấy sản phẩm!");
                return "redirect:/products";
            }

            Product product = productOpt.get();

            // RÀNG BUỘC 1: Kiểm tra user đã mua sản phẩm này chưa (đơn phải đã giao)
            boolean hasPurchased = orderRepository.existsByUserIdAndProductIdAndStatus(
                    user.getId(),
                    productId,
                    Order.OrderStatus.DELIVERED);

            if (!hasPurchased) {
                redirectAttributes.addFlashAttribute("error",
                        "Bạn chỉ có thể đánh giá sản phẩm sau khi đơn hàng đã được giao thành công!");
                return "redirect:/products/" + productId;
            }

            // RÀNG BUỘC 2: Kiểm tra đã review chưa (mỗi người chỉ được đánh giá 1 lần)
            if (reviewRepository.existsByUserIdAndProductId(user.getId(), productId)) {
                redirectAttributes.addFlashAttribute("error", "Bạn đã đánh giá sản phẩm này rồi!");
                return "redirect:/products/" + productId;
            }

            // Tạo review mới
            Review review = new Review();
            review.setProduct(product);
            review.setUser(user);
            review.setRating(rating);
            review.setComment(comment);
            review.setIsVerifiedPurchase(hasPurchased);
            review.setStatus(Review.ReviewStatus.PENDING); // Chờ admin duyệt
            review.setCreatedAt(LocalDateTime.now());
            review.setUpdatedAt(LocalDateTime.now());

            reviewRepository.save(review);

            redirectAttributes.addFlashAttribute("success",
                    "Cảm ơn bạn đã đánh giá! Đánh giá của bạn đang chờ được duyệt.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
            e.printStackTrace();
        }

        return "redirect:/products/" + productId;
    }

    /**
     * Like/helpful review
     * URL: POST /reviews/{id}/helpful
     */
    @PostMapping("/{id}/helpful")
    @ResponseBody
    public String markHelpful(@PathVariable Long id) {
        try {
            Optional<Review> reviewOpt = reviewRepository.findById(id);
            if (reviewOpt.isEmpty()) {
                return "{\"success\": false, \"message\": \"Không tìm thấy đánh giá\"}";
            }

            Review review = reviewOpt.get();
            review.setHelpfulCount(review.getHelpfulCount() + 1);
            reviewRepository.save(review);

            return "{\"success\": true, \"count\": " + review.getHelpfulCount() + "}";
        } catch (Exception e) {
            return "{\"success\": false, \"message\": \"" + e.getMessage() + "\"}";
        }
    }
}
