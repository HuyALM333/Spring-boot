package com.example.My_projectDEMO.service;

import com.example.My_projectDEMO.model.Order;
import com.example.My_projectDEMO.model.OrderItem;
import com.example.My_projectDEMO.model.Variant;
import com.example.My_projectDEMO.repository.OrderRepository;
import com.example.My_projectDEMO.repository.VariantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private VariantRepository variantRepository;

    /**
     * Lấy tất cả đơn hàng (không bao gồm đơn đã xóa)
     */
    public List<Order> getAllOrders() {
        return orderRepository.findByIsDeletedFalseOrderByCreatedAtDesc();
    }

    /**
     * Lấy đơn hàng theo trạng thái (không bao gồm đơn đã xóa)
     */
    public List<Order> getOrdersByStatus(Order.OrderStatus status) {
        return orderRepository.findByOrderStatusAndIsDeletedFalseOrderByCreatedAtDesc(status);
    }

    /**
     * Lấy đơn hàng theo ID
     */
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    /**
     * Lấy đơn hàng của user (không bao gồm đơn đã xóa)
     */
    public List<Order> getUserOrders(Long userId) {
        return orderRepository.findByUserIdAndIsDeletedFalseOrderByCreatedAtDesc(userId);
    }

    /**
     * Cập nhật trạng thái đơn hàng
     */
    @Transactional
    public Order updateOrderStatus(Long orderId, Order.OrderStatus newStatus, String note) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        
        if (orderOpt.isEmpty()) {
            return null;
        }

        Order order = orderOpt.get();
        Order.OrderStatus oldStatus = order.getOrderStatus();
        
        // Validate transition
        if (!isValidStatusTransition(oldStatus, newStatus)) {
            throw new IllegalStateException("Không thể chuyển từ " + oldStatus + " sang " + newStatus);
        }

        order.setOrderStatus(newStatus);
        order.setUpdatedAt(LocalDateTime.now());
        
        // Nếu hủy đơn, hoàn stock
        if (newStatus == Order.OrderStatus.CANCELLED && oldStatus != Order.OrderStatus.CANCELLED) {
            restoreStock(order);
        }
        
        // Nếu confirmed từ pending, trừ stock
        if (newStatus == Order.OrderStatus.CONFIRMED && oldStatus == Order.OrderStatus.PENDING) {
            decreaseStock(order);
        }

        return orderRepository.save(order);
    }

    /**
     * Hủy đơn hàng
     */
    @Transactional
    public boolean cancelOrder(Long orderId, String reason) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        
        if (orderOpt.isEmpty()) {
            return false;
        }

        Order order = orderOpt.get();
        
        if (!order.getOrderStatus().canBeCancelled()) {
            throw new IllegalStateException("Đơn hàng này không thể hủy!");
        }

        order.setOrderStatus(Order.OrderStatus.CANCELLED);
        order.setUpdatedAt(LocalDateTime.now());
        
        // Hoàn stock
        restoreStock(order);
        
        orderRepository.save(order);
        return true;
    }

    /**
     * Kiểm tra chuyển trạng thái hợp lệ
     */
    private boolean isValidStatusTransition(Order.OrderStatus from, Order.OrderStatus to) {
        if (from == to) return true;
        
        switch (from) {
            case PENDING:
                return to == Order.OrderStatus.CONFIRMED || to == Order.OrderStatus.CANCELLED;
            case CONFIRMED:
                return to == Order.OrderStatus.PROCESSING || to == Order.OrderStatus.CANCELLED;
            case PROCESSING:
                return to == Order.OrderStatus.SHIPPING || to == Order.OrderStatus.CANCELLED;
            case SHIPPING:
                return to == Order.OrderStatus.DELIVERED;
            case DELIVERED:
                return to == Order.OrderStatus.REFUNDED;
            case CANCELLED:
            case REFUNDED:
                return false; // Không thể chuyển từ trạng thái cuối
            default:
                return false;
        }
    }

    /**
     * Giảm stock khi confirm order
     */
    @Transactional
    private void decreaseStock(Order order) {
        for (OrderItem item : order.getOrderItems()) {
            if (item.getVariant() != null) {
                Variant variant = item.getVariant();
                variant.decreaseStock(item.getQuantity());
                variantRepository.save(variant);
            }
        }
    }

    /**
     * Hoàn stock khi hủy order
     */
    @Transactional
    private void restoreStock(Order order) {
        for (OrderItem item : order.getOrderItems()) {
            if (item.getVariant() != null) {
                Variant variant = item.getVariant();
                variant.increaseStock(item.getQuantity());
                variantRepository.save(variant);
            }
        }
    }
}
