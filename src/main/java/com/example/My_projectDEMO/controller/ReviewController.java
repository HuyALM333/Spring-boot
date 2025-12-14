package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.Review;
import com.example.My_projectDEMO.repository.ReviewRepository;
import com.example.My_projectDEMO.service.AdminActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin/reviews")
public class ReviewController {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private AdminActivityService activityService;

    /**
     * Hiển thị danh sách đánh giá (Admin)
     * URL: /admin/reviews
     */
    @GetMapping
    public String listReviews(@RequestParam(required = false) String status,
            Model model) {
        List<Review> reviews;

        if (status != null && !status.isEmpty()) {
            try {
                Review.ReviewStatus reviewStatus = Review.ReviewStatus.valueOf(status.toUpperCase());
                reviews = reviewRepository.findByStatusOrderByCreatedAtDesc(reviewStatus);
                model.addAttribute("currentStatus", status);
            } catch (IllegalArgumentException e) {
                reviews = reviewRepository.findAllByOrderByCreatedAtDesc();
            }
        } else {
            reviews = reviewRepository.findAllByOrderByCreatedAtDesc();
        }

        // Đếm số review theo trạng thái
        long pendingCount = reviewRepository.countByStatus(Review.ReviewStatus.PENDING);
        long approvedCount = reviewRepository.countByStatus(Review.ReviewStatus.APPROVED);
        long rejectedCount = reviewRepository.countByStatus(Review.ReviewStatus.REJECTED);

        model.addAttribute("reviews", reviews);
        model.addAttribute("pendingCount", pendingCount);
        model.addAttribute("approvedCount", approvedCount);
        model.addAttribute("rejectedCount", rejectedCount);
        model.addAttribute("totalCount", reviews.size());

        return "admin/reviews";
    }

    /**
     * Phê duyệt đánh giá
     * URL: POST /admin/reviews/{id}/approve
     */
    @PostMapping("/{id}/approve")
    public String approveReview(@PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        try {
            Optional<Review> reviewOpt = reviewRepository.findById(id);
            if (reviewOpt.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Không tìm thấy đánh giá!");
                return "redirect:/admin/reviews";
            }

            Review review = reviewOpt.get();
            review.setStatus(Review.ReviewStatus.APPROVED);
            review.setUpdatedAt(LocalDateTime.now());
            reviewRepository.save(review);

            // Log activity
            activityService.logActivity(
                    "APPROVE",
                    "REVIEW",
                    id,
                    "Phê duyệt đánh giá #" + id + " cho sản phẩm: " + review.getProduct().getName());

            redirectAttributes.addFlashAttribute("success", "Đã phê duyệt đánh giá!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }

        return "redirect:/admin/reviews";
    }

    /**
     * Từ chối đánh giá
     * URL: POST /admin/reviews/{id}/reject
     */
    @PostMapping("/{id}/reject")
    public String rejectReview(@PathVariable Long id,
            @RequestParam(required = false) String reason,
            RedirectAttributes redirectAttributes) {
        try {
            Optional<Review> reviewOpt = reviewRepository.findById(id);
            if (reviewOpt.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Không tìm thấy đánh giá!");
                return "redirect:/admin/reviews";
            }

            Review review = reviewOpt.get();
            review.setStatus(Review.ReviewStatus.REJECTED);
            if (reason != null && !reason.isEmpty()) {
                review.setAdminReply("Lý do từ chối: " + reason);
            }
            review.setUpdatedAt(LocalDateTime.now());
            reviewRepository.save(review);

            // Log activity
            activityService.logActivity(
                    "REJECT",
                    "REVIEW",
                    id,
                    "Từ chối đánh giá #" + id + " cho sản phẩm: " + review.getProduct().getName());

            redirectAttributes.addFlashAttribute("success", "Đã từ chối đánh giá!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }

        return "redirect:/admin/reviews";
    }

    /**
     * Xóa đánh giá
     * URL: POST /admin/reviews/{id}/delete
     */
    @PostMapping("/{id}/delete")
    public String deleteReview(@PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        try {
            Optional<Review> reviewOpt = reviewRepository.findById(id);
            if (reviewOpt.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Không tìm thấy đánh giá!");
                return "redirect:/admin/reviews";
            }

            reviewRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Đã xóa đánh giá!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }

        return "redirect:/admin/reviews";
    }

    /**
     * Trả lời đánh giá
     * URL: POST /admin/reviews/{id}/reply
     */
    @PostMapping("/{id}/reply")
    public String replyReview(@PathVariable Long id,
            @RequestParam String reply,
            RedirectAttributes redirectAttributes) {
        try {
            Optional<Review> reviewOpt = reviewRepository.findById(id);
            if (reviewOpt.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Không tìm thấy đánh giá!");
                return "redirect:/admin/reviews";
            }

            Review review = reviewOpt.get();
            review.setAdminReply(reply);
            review.setUpdatedAt(LocalDateTime.now());
            reviewRepository.save(review);

            redirectAttributes.addFlashAttribute("success", "Đã trả lời đánh giá!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }

        return "redirect:/admin/reviews";
    }
}
