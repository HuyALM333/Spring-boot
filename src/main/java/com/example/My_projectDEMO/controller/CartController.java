package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.Cart;
import com.example.My_projectDEMO.model.Product;
import com.example.My_projectDEMO.service.CartService;
import com.example.My_projectDEMO.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    /** ================= HIỂN THỊ GIỎ HÀNG ================= */
    @GetMapping
    public String viewCart(HttpSession session, Model model,
            @RequestParam(value = "error", required = false) String error) {
        Long userId = (Long) session.getAttribute("userId");
        Cart cart = cartService.getCart(session, userId); // luôn có cart
        model.addAttribute("cart", cart);

        double total = cart.getItems()
                .stream()
                .mapToDouble(i -> i.getPriceAtAdd() * i.getQuantity())
                .sum();
        model.addAttribute("total", total);

        if (error != null) {
            model.addAttribute("cartError", error);
        }
        return "cart"; // => trả về template cart.html
    }

    /** ================= THÊM SẢN PHẨM VỚI VARIANT ================= */
    @PostMapping("/add/{productId}")
    public String addToCart(
            @PathVariable Long productId,
            @RequestParam(defaultValue = "1") int quantity,
            @RequestParam(required = false) String variantColor,
            @RequestParam(required = false) String variantSize,
            @RequestParam(required = false) String colorName,
            @RequestParam(required = false) String sizeName,
            HttpSession session) {
        // Lấy user từ session nếu đã đăng nhập
        Long userId = (Long) session.getAttribute("userId");

        Optional<Product> p = productService.getProductById(productId.intValue());
        if (p.isEmpty()) {
            return "redirect:/cart?error=Không tìm thấy sản phẩm!";
        }
        if (quantity <= 0) {
            return "redirect:/cart?error=Số lượng phải lớn hơn 0!";
        }

        // Thêm với thông tin variant nếu có
        if (variantColor != null && variantSize != null) {
            cartService.addToCart(p.get(), quantity, variantColor, variantSize,
                    colorName != null ? colorName : "",
                    sizeName != null ? sizeName : "",
                    session, userId);
        } else {
            // Dùng method cũ nếu không có variant
            cartService.addToCart(p.get(), quantity, session, userId);
        }

        return "redirect:/cart";
    }

    /** ================= XÓA SẢN PHẨM ================= */
    @PostMapping("/remove/{productId}")
    public String removeItem(
            @PathVariable Long productId,
            HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        Cart cart = cartService.getCart(session, userId);
        boolean existed = cart.getItems().stream().anyMatch(i -> i.getProduct().getId() == productId);
        if (!existed) {
            return "redirect:/cart?error=Sản phẩm không tồn tại trong giỏ hàng!";
        }
        cartService.remove(productId, session, userId);
        return "redirect:/cart";
    }

    /** ================= CẬP NHẬT SỐ LƯỢNG ================= */
    @PostMapping("/update/{productId}")
    public String updateQuantity(
            @PathVariable Long productId,
            @RequestParam int quantity,
            HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        Cart cart = cartService.getCart(session, userId);
        boolean existed = cart.getItems().stream().anyMatch(i -> i.getProduct().getId() == productId);
        if (!existed) {
            return "redirect:/cart?error=Sản phẩm không tồn tại trong giỏ hàng!";
        }
        if (quantity <= 0) {
            return "redirect:/cart?error=Số lượng phải lớn hơn 0!";
        }
        cartService.updateQuantity(productId, quantity, session, userId);
        return "redirect:/cart";
    }

    /** ================= XÓA TOÀN BỘ GIỎ HÀNG ================= */
    @PostMapping("/clear")
    public String clearCart(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        cartService.clear(session, userId);
        return "redirect:/cart";
    }

    /** ================= CHECKOUT CÁC SẢN PHẨM ĐÃ CHỌN ================= */
    @PostMapping("/checkout-selected")
    public String checkoutSelected(@RequestParam(value = "selectedItems", required = false) List<Long> selectedItemIds,
            HttpSession session) {
        try {
            if (selectedItemIds == null || selectedItemIds.isEmpty()) {
                return "redirect:/cart?error=Vui lòng chọn ít nhất một sản phẩm";
            }

            // Lưu danh sách các item đã chọn vào session
            session.setAttribute("selectedCartItems", selectedItemIds);

            return "redirect:/checkout";
        } catch (Exception e) {
            return "redirect:/cart?error=" + e.getMessage();
        }
    }

}
