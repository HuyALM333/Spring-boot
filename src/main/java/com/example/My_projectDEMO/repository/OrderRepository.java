package com.example.My_projectDEMO.repository;

import org.springframework.stereotype.Repository;
import com.example.My_projectDEMO.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Tìm tất cả orders của một user, không bao gồm đơn đã xóa
    List<Order> findByUserIdAndIsDeletedFalseOrderByCreatedAtDesc(Long userId);

    // Đếm số order theo user và status, không bao gồm đơn đã xóa
    Long countByUserIdAndOrderStatusAndIsDeletedFalse(Long userId, Order.OrderStatus orderStatus);

    // Admin: Lấy tất cả orders không bị xóa
    List<Order> findByIsDeletedFalseOrderByCreatedAtDesc();

    // Admin: Lấy orders theo status không bị xóa
    List<Order> findByOrderStatusAndIsDeletedFalseOrderByCreatedAtDesc(Order.OrderStatus orderStatus);

    // Đếm số order theo status, không bao gồm đơn đã xóa
    long countByOrderStatusAndIsDeletedFalse(Order.OrderStatus orderStatus);

    // Kiểm tra user đã mua sản phẩm và đơn hàng đã giao chưa (không tính đơn đã xóa)
    @Query("SELECT CASE WHEN COUNT(o) > 0 THEN true ELSE false END FROM Order o JOIN o.items oi WHERE o.user.id = :userId AND oi.product.id = :productId AND o.orderStatus = :status AND o.isDeleted = false")
    boolean existsByUserIdAndProductIdAndStatus(Long userId, Long productId, Order.OrderStatus status);

    // Tìm order theo order number (dùng cho webhook)
    Order findByOrderNumber(String orderNumber);
}
