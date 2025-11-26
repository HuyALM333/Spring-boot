package com.example.My_projectDEMO.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.My_projectDEMO.repository.CartRepository;
import com.example.My_projectDEMO.model.Cart;
import com.example.My_projectDEMO.model.CartItem;

import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    // Lấy giỏ hàng từ sessionId hoặc userId
    public Cart getCart(String sessionId, Long userId) {
        List<Cart> carts = cartRepository.findAll();
        // Tìm cart theo userId hoặc sessionId
        return carts.stream()
                .filter(c -> (userId != null && userId.equals(c.getUserId())) ||
                        (sessionId != null && sessionId.equals(c.getSessionId())))
                .findFirst()
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUserId(userId);
                    newCart.setSessionId(sessionId);
                    return cartRepository.save(newCart);
                });
    }

    // Thêm sản phẩm vào cart
    public Cart addToCart(Cart cart, Long variantId, int quantity, double price) {
        Optional<CartItem> existing = cart.getItems().stream()
                .filter(i -> i.getVariantId().equals(variantId))
                .findFirst();
        if (existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + quantity);
        } else {
            CartItem item = new CartItem();
            item.setCart(cart);
            item.setVariantId(variantId);
            item.setQuantity(quantity);
            item.setPriceAtAdd(price);
            cart.getItems().add(item);
        }

        return cartRepository.save(cart);
    }

    /**
     * Lấy số lượng sản phẩm trong giỏ hàng từ session
     */
    public int getCartCount(HttpSession session) {
        if (session == null)
            return 0;

        try {
            // Set session timeout 30 phút
            session.setMaxInactiveInterval(30 * 60);

            String sessionId = session.getId();
            Cart cart = getCart(sessionId, null);

            int count = cart.getItems().stream()
                    .mapToInt(CartItem::getQuantity)
                    .sum();

            // Cập nhật session attribute
            session.setAttribute("cartCount", count);
            return count;

        } catch (Exception e) {
            return 0;
        }
    }

    // Xóa sản phẩm
    public void removeItem(Cart cart, Long variantId) {
        cart.getItems().removeIf(i -> i.getVariantId().equals(variantId));
        cartRepository.save(cart);
    }

    // Cập nhật số lượng sản phẩm
    public void updateQuantity(Cart cart, Long variantId, int newQuantity) {
        Optional<CartItem> existing = cart.getItems().stream()
                .filter(i -> i.getVariantId().equals(variantId))
                .findFirst();

        if (existing.isPresent()) {
            existing.get().setQuantity(newQuantity);
            cartRepository.save(cart);
        }
    }

    // Xóa toàn bộ
    public void clearCart(Cart cart) {
        cart.getItems().clear();
        cartRepository.save(cart);
    }
}
