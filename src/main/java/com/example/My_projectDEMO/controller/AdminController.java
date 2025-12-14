package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.AdminActivity;
import com.example.My_projectDEMO.model.Order;
import com.example.My_projectDEMO.model.Review;
import com.example.My_projectDEMO.repository.*;
import com.example.My_projectDEMO.service.AdminActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.My_projectDEMO.service.BannerService;
import com.example.My_projectDEMO.service.ContactService;
import com.example.My_projectDEMO.service.UserService;
import com.example.My_projectDEMO.service.ProductService;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private BannerService bannerService;

    @Autowired
    private ContactService contactService;

    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    @Autowired
    private AdminActivityService activityService;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private MessagesRepository messagesRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("pageTitle", "Dashboard");
        model.addAttribute("activePage", "dashboard");

        // ========== THỐNG KÊ CƠ BẢN ==========
        long totalBanners = bannerService.countBanners();
        long totalContacts = contactService.countContacts();
        long totalUsers = userService.countUsers();
        long totalProducts = productService.countProducts();
        long totalOrders = orderRepository.count();
        long totalReviews = reviewRepository.count();
        long totalCoupons = couponRepository.count();
        long totalMessages = messagesRepository.count();

        model.addAttribute("totalBanners", totalBanners);
        model.addAttribute("totalContacts", totalContacts);
        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalProducts", totalProducts);
        model.addAttribute("totalOrders", totalOrders);
        model.addAttribute("totalReviews", totalReviews);
        model.addAttribute("totalCoupons", totalCoupons);
        model.addAttribute("totalMessages", totalMessages);

        // ========== THỐNG KÊ ĐỢN HÀNG THEO TRẠNG THÁI ==========
        long pendingOrders = orderRepository.countByOrderStatusAndIsDeletedFalse(Order.OrderStatus.PENDING);
        long confirmedOrders = orderRepository.countByOrderStatusAndIsDeletedFalse(Order.OrderStatus.CONFIRMED);
        long shippingOrders = orderRepository.countByOrderStatusAndIsDeletedFalse(Order.OrderStatus.SHIPPING);
        long deliveredOrders = orderRepository.countByOrderStatusAndIsDeletedFalse(Order.OrderStatus.DELIVERED);
        long cancelledOrders = orderRepository.countByOrderStatusAndIsDeletedFalse(Order.OrderStatus.CANCELLED);

        model.addAttribute("pendingOrders", pendingOrders);
        model.addAttribute("confirmedOrders", confirmedOrders);
        model.addAttribute("shippingOrders", shippingOrders);
        model.addAttribute("deliveredOrders", deliveredOrders);
        model.addAttribute("cancelledOrders", cancelledOrders);

        // ========== THỐNG KÊ REVIEW THEO TRẠNG THÁI ==========
        long pendingReviews = reviewRepository.countByStatus(Review.ReviewStatus.PENDING);
        long approvedReviews = reviewRepository.countByStatus(Review.ReviewStatus.APPROVED);
        long rejectedReviews = reviewRepository.countByStatus(Review.ReviewStatus.REJECTED);

        model.addAttribute("pendingReviews", pendingReviews);
        model.addAttribute("approvedReviews", approvedReviews);
        model.addAttribute("rejectedReviews", rejectedReviews);

        // ========== HOẠT ĐỘNG GẦN ĐÂY ==========
        List<AdminActivity> recentActivities = activityService.getRecentActivities();
        model.addAttribute("recentActivities", recentActivities);

        // Đếm hoạt động hôm nay
        long todayActivities = activityService.countTodayActivities();
        model.addAttribute("todayActivities", todayActivities);

        return "admin/dashboard";
    }
}