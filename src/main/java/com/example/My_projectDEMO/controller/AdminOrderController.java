package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.Order;
import com.example.My_projectDEMO.service.OrderService;
import com.example.My_projectDEMO.service.AdminActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin/orders")
public class AdminOrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private AdminActivityService activityService;

    /**
     * Danh sách tất cả đơn hàng (Admin)
     */
    @GetMapping
    public String listOrders(@RequestParam(required = false) String status, Model model) {
        List<Order> orders;

        if (status != null && !status.isEmpty()) {
            try {
                Order.OrderStatus orderStatus = Order.OrderStatus.valueOf(status.toUpperCase());
                orders = orderService.getOrdersByStatus(orderStatus);
                model.addAttribute("selectedStatus", status);
            } catch (IllegalArgumentException e) {
                orders = orderService.getAllOrders();
                model.addAttribute("selectedStatus", "ALL");
            }
        } else {
            orders = orderService.getAllOrders();
            model.addAttribute("selectedStatus", "ALL");
        }

        model.addAttribute("orders", orders);
        model.addAttribute("orderStatuses", Order.OrderStatus.values());

        return "admin/orders";
    }

    /**
     * Chi tiết đơn hàng (Admin)
     */
    @GetMapping("/{id}")
    public String viewOrderDetail(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Order order = orderService.getOrderById(id).orElse(null);

        if (order == null) {
            redirectAttributes.addFlashAttribute("error", "Đơn hàng không tồn tại!");
            return "redirect:/admin/orders";
        }

        model.addAttribute("order", order);
        model.addAttribute("orderStatuses", Order.OrderStatus.values());

        return "admin/order-detail-admin";
    }

    /**
     * Cập nhật trạng thái đơn hàng
     */
    @PostMapping("/{id}/update-status")
    public String updateOrderStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) String note,
            RedirectAttributes redirectAttributes) {

        try {
            Order.OrderStatus newStatus = Order.OrderStatus.valueOf(status.toUpperCase());
            Order updatedOrder = orderService.updateOrderStatus(id, newStatus, note);

            if (updatedOrder != null) {
                // Log activity
                activityService.logActivity("EDIT", "ORDER", id,
                        "Cập nhật trạng thái đơn hàng #" + updatedOrder.getOrderNumber() +
                                " → " + newStatus.getDescription());

                redirectAttributes.addFlashAttribute("success",
                        "Đã cập nhật trạng thái đơn hàng #" + updatedOrder.getOrderNumber() +
                                " thành " + newStatus.getDescription());
            } else {
                redirectAttributes.addFlashAttribute("error", "Không thể cập nhật trạng thái đơn hàng!");
            }
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", "Trạng thái không hợp lệ!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }

        return "redirect:/admin/orders/" + id;
    }

    /**
     * Hủy đơn hàng
     */
    @PostMapping("/{id}/cancel")
    public String cancelOrder(
            @PathVariable Long id,
            @RequestParam(required = false) String reason,
            RedirectAttributes redirectAttributes) {

        try {
            boolean cancelled = orderService.cancelOrder(id, reason);

            if (cancelled) {
                redirectAttributes.addFlashAttribute("success", "Đã hủy đơn hàng thành công!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Không thể hủy đơn hàng này!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }

        return "redirect:/admin/orders/" + id;
    }
}
