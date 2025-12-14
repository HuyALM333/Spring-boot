package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.Order;
import com.example.My_projectDEMO.repository.OrderRepository;
import com.example.My_projectDEMO.service.InvoiceService;
import com.example.My_projectDEMO.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private InvoiceService invoiceService;

    @Autowired
    private OrderService orderService;

    /**
     * Hiển thị danh sách đơn hàng của user
     * URL: /orders
     */
    @GetMapping("/orders")
    public String viewOrders(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");

        List<Order> orders;
        if (userId != null) {
            // Nếu user đã đăng nhập, lấy orders theo user_id (không bao gồm đơn đã xóa)
            orders = orderRepository.findByUserIdAndIsDeletedFalseOrderByCreatedAtDesc(userId);
        } else {
            // Nếu guest, có thể hiển thị thông báo hoặc redirect đến login
            orders = List.of(); // Trả về danh sách rỗng
        }

        model.addAttribute("orders", orders);

        return "orders"; // Trả về template orders.html
    }

    /**
     * Xem chi tiết đơn hàng
     * URL: /orders/{id}
     */
    @GetMapping("/orders/{id}")
    public String viewOrderDetail(@PathVariable Long id, HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");

        Optional<Order> orderOpt = orderRepository.findById(id);
        if (orderOpt.isEmpty()) {
            return "redirect:/orders?error=Đơn hàng không tồn tại";
        }

        Order order = orderOpt.get();

        // Kiểm tra quyền xem: chỉ user sở hữu mới được xem
        if (userId == null || !order.getUser().getId().equals(userId)) {
            return "redirect:/orders?error=Bạn không có quyền xem đơn hàng này";
        }

        model.addAttribute("order", order);

        return "order-detail"; // Trả về template order-detail.html
    }

    /**
     * Xuất hóa đơn PDF cho đơn hàng
     * URL: /orders/{id}/invoice
     */
    @GetMapping("/orders/{id}/invoice")
    public ResponseEntity<Resource> downloadInvoice(@PathVariable Long id, HttpSession session) {
        try {
            Long userId = (Long) session.getAttribute("userId");

            // Lấy order
            Optional<Order> orderOpt = orderRepository.findById(id);
            if (orderOpt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Order order = orderOpt.get();

            // Kiểm tra quyền: chỉ user sở hữu mới được tải
            if (userId == null || !order.getUser().getId().equals(userId)) {
                return ResponseEntity.status(403).build();
            }

            // Tạo PDF
            System.out.println("Generating invoice for order: " + order.getId());
            System.out.println("Order has " + (order.getItems() != null ? order.getItems().size() : "null") + " items");

            byte[] pdfBytes = invoiceService.generateInvoicePdf(order);
            ByteArrayResource resource = new ByteArrayResource(pdfBytes);

            // Trả về file PDF
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=hoa-don-" + order.getId() + ".pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .contentLength(pdfBytes.length)
                    .body(resource);

        } catch (Exception e) {
            System.err.println("Error generating invoice for order " + id);
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Hủy đơn hàng (User)
     * URL: POST /orders/{id}/cancel
     */
    @PostMapping("/orders/{id}/cancel")
    public String cancelOrder(@PathVariable Long id, 
                            @RequestParam(required = false) String cancelReason,
                            HttpSession session, 
                            RedirectAttributes redirectAttributes) {
        try {
            Long userId = (Long) session.getAttribute("userId");

            // Lấy order
            Optional<Order> orderOpt = orderRepository.findById(id);
            if (orderOpt.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Đơn hàng không tồn tại!");
                return "redirect:/orders";
            }

            Order order = orderOpt.get();

            // Kiểm tra quyền: chỉ user sở hữu mới được hủy
            if (userId == null || !order.getUser().getId().equals(userId)) {
                redirectAttributes.addFlashAttribute("error", "Bạn không có quyền hủy đơn hàng này!");
                return "redirect:/orders";
            }

            // Kiểm tra trạng thái có thể hủy không
            if (!order.getOrderStatus().canBeCancelled()) {
                redirectAttributes.addFlashAttribute("error", 
                    "Đơn hàng đang ở trạng thái " + order.getOrderStatus().getDescription() + " không thể hủy!");
                return "redirect:/orders/" + id;
            }

            // Hủy đơn hàng
            String reason = cancelReason != null ? cancelReason : "Khách hàng hủy đơn";
            boolean success = orderService.cancelOrder(id, reason);

            if (success) {
                redirectAttributes.addFlashAttribute("success", "Đã hủy đơn hàng thành công!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Không thể hủy đơn hàng!");
            }

            return "redirect:/orders/" + id;

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
            return "redirect:/orders";
        }
    }
}