package com.example.My_projectDEMO.service;

import com.example.My_projectDEMO.model.*;
import com.example.My_projectDEMO.repository.CouponUsageLogRepository;
import com.example.My_projectDEMO.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Rule Engine - Xử lý validation từng rule của coupon
 */
@Service
public class CouponRuleEngine {

    @Autowired
    private CouponUsageLogRepository usageLogRepository;

    @Autowired
    private OrderRepository orderRepository;

    /**
     * Validate tất cả rules của coupon
     */
    public void validateAllRules(Order order, User user, List<CouponRule> rules) {
        for (CouponRule rule : rules) {
            if (!validate(order, user, rule)) {
                throw new RuntimeException("Coupon không thỏa điều kiện: " + rule.getRuleType().getDescription());
            }
        }
    }

    /**
     * Validate từng rule cụ thể
     */
    public boolean validate(Order order, User user, CouponRule rule) {
        switch (rule.getRuleType()) {
            case MIN_ORDER:
                return validateMinOrder(order, rule);

            case CATEGORY_ONLY:
                return validateCategoryOnly(order, rule);

            case PRODUCT_ONLY:
                return validateProductOnly(order, rule);

            case ONE_TIME_PER_USER:
                return validateOneTimePerUser(user, rule);

            case TOTAL_USAGE_LIMIT:
                return validateTotalUsageLimit(rule);

            case NEW_CUSTOMER_ONLY:
                return validateNewCustomerOnly(user);

            case VIP_ONLY:
                return validateVipOnly(user);

            case FLASH_SALE_TIME:
                return validateFlashSaleTime(rule);

            default:
                return true;
        }
    }

    /**
     * Rule: MIN_ORDER - Đơn hàng tối thiểu
     */
    private boolean validateMinOrder(Order order, CouponRule rule) {
        if (rule.getNumericValue() == null)
            return true;
        return order.getTotalAmount() >= rule.getNumericValue();
    }

    /**
     * Rule: CATEGORY_ONLY - Chỉ áp dụng cho danh mục cụ thể
     */
    private boolean validateCategoryOnly(Order order, CouponRule rule) {
        if (rule.getCategoryId() == null)
            return true;

        // Kiểm tra order có chứa sản phẩm thuộc category này không
        // TODO: Implement category validation when Product has category relationship
        return true;
    }

    /**
     * Rule: PRODUCT_ONLY - Chỉ áp dụng cho sản phẩm cụ thể
     */
    private boolean validateProductOnly(Order order, CouponRule rule) {
        if (rule.getProductId() == null)
            return true;

        // Kiểm tra order có chứa sản phẩm này không
        return order.getItems().stream()
                .anyMatch(item -> item.getProduct().getId() == rule.getProductId());
    }

    /**
     * Rule: ONE_TIME_PER_USER - Mỗi user chỉ dùng 1 lần
     */
    private boolean validateOneTimePerUser(User user, CouponRule rule) {
        Long usageCount = usageLogRepository.countByCouponIdAndUserId(
                rule.getCoupon().getId(),
                user.getId());
        return usageCount == 0;
    }

    /**
     * Rule: TOTAL_USAGE_LIMIT - Giới hạn tổng số lần sử dụng
     */
    private boolean validateTotalUsageLimit(CouponRule rule) {
        if (rule.getNumericValue() == null)
            return true;

        Long totalUsage = usageLogRepository.countByCouponId(rule.getCoupon().getId());
        return totalUsage < rule.getNumericValue().longValue();
    }

    /**
     * Rule: NEW_CUSTOMER_ONLY - Chỉ dành cho khách hàng mới
     */
    private boolean validateNewCustomerOnly(User user) {
        // Khách hàng mới = chưa có đơn hàng nào hoàn thành
        long completedOrders = orderRepository.countByUserIdAndOrderStatusAndIsDeletedFalse(
                user.getId(),
                Order.OrderStatus.DELIVERED);
        return completedOrders == 0;
    }

    /**
     * Rule: VIP_ONLY - Chỉ dành cho tài khoản VIP
     */
    private boolean validateVipOnly(User user) {
        // Kiểm tra role VIP (giả sử có enum Role.VIP)
        return user.getRole() == Role.VIP || user.getRole() == Role.ADMIN;
    }

    /**
     * Rule: FLASH_SALE_TIME - Chỉ áp dụng trong khung giờ Flash Sale
     */
    private boolean validateFlashSaleTime(CouponRule rule) {
        LocalDateTime now = LocalDateTime.now();

        if (rule.getStartTime() != null && now.isBefore(rule.getStartTime())) {
            return false;
        }

        if (rule.getEndTime() != null && now.isAfter(rule.getEndTime())) {
            return false;
        }

        return true;
    }
}
