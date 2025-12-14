package com.example.My_projectDEMO.service;

import com.example.My_projectDEMO.model.Cart;
import com.example.My_projectDEMO.model.CartItem;
import com.example.My_projectDEMO.model.Product;
import com.example.My_projectDEMO.repository.CartRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartService {

    @Autowired
    CartRepository cartRepo;

    /** Lấy Cart: nếu có session/user thì lấy, không có thì tạo mới */
    public Cart getCart(HttpSession session, Long userId) {

        session.setMaxInactiveInterval(30 * 60); // session sống 30 phút
        String sessionId = session.getId();

        Optional<Cart> cartDB = cartRepo.findBySessionIdOrUserId(sessionId, userId);

        if (cartDB.isPresent()) {
            session.setAttribute("cartId", cartDB.get().getId());
            return cartDB.get();
        }

        // Nếu chưa có -> tạo mới
        Cart newCart = new Cart();
        newCart.setSessionId(sessionId);
        newCart.setUserId(userId);

        cartRepo.save(newCart);
        session.setAttribute("cartId", newCart.getId());
        return newCart;
    }

    /**
     * Thêm sản phẩm với thông tin variant (màu sắc, size)
     */
    public Cart addToCart(Product product, int quantity, String variantColor, String variantSize,
            String colorName, String sizeName, HttpSession session, Long userId) {

        Cart cart = getCart(session, userId);

        // Tìm item cùng product và cùng variant
        Optional<CartItem> exist = cart.getItems().stream()
                .filter(i -> i.getProduct().getId() == product.getId()
                        && variantColor.equals(i.getVariantColor())
                        && variantSize.equals(i.getVariantSize()))
                .findFirst();

        if (exist.isPresent()) {
            exist.get().setQuantity(exist.get().getQuantity() + quantity);
        } else {
            CartItem item = new CartItem();
            item.setCart(cart);
            item.setProduct(product);
            item.setVariantId(Long.valueOf(product.getId())); // Để tương thích
            item.setQuantity(quantity);
            item.setPriceAtAdd(product.getFinalPrice());

            // Lưu thông tin variant
            item.setVariantColor(variantColor);
            item.setVariantSize(variantSize);
            item.setColorName(colorName);
            item.setSizeName(sizeName);

            cart.getItems().add(item);
        }

        return cartRepo.save(cart); // luôn lưu database
    }

    /**
     * Thêm sản phẩm -> lưu vào session + DB (backward compatibility)
     */
    public Cart addToCart(Product product, int quantity, HttpSession session, Long userId) {
        // Sử dụng màu và size mặc định nếu không được chỉ định
        return addToCart(product, quantity, "C01", "M", "Đen", "Medium", session, userId);
    }

    /** Lấy số lượng sản phẩm duy nhất để hiển thị icon cart menu */
    public int getTotalUniqueItems(HttpSession session, Long userId) {
        try {
            Cart cart = getCart(session, userId);
            return cart.getItems().size(); // Đếm số sản phẩm duy nhất, không tính quantity
        } catch (Exception e) {
            return 0;
        }
    }

    /** Lấy tổng số lượng tất cả items (dùng cho tính toán khác nếu cần) */
    public int getTotalQuantity(HttpSession session, Long userId) {
        Cart cart = getCart(session, userId);
        return cart.getItems().stream().mapToInt(CartItem::getQuantity).sum();
    }

    /** Xóa 1 item */
    public void remove(Long productId, HttpSession session, Long userId) {
        Cart cart = getCart(session, userId);
        cart.getItems().removeIf(i -> i.getProduct().getId() == productId);
        cartRepo.save(cart);
    }

    /** Cập nhật số lượng */
    public void updateQuantity(Long productId, int newQty, HttpSession session, Long userId) {
        Cart cart = getCart(session, userId);

        cart.getItems().forEach(i -> {
            if (i.getProduct().getId() == productId)
                i.setQuantity(newQty);
        });
        cartRepo.save(cart);
    }

    /** Xóa tất cả */
    public void clear(HttpSession session, Long userId) {
        Cart cart = getCart(session, userId);
        cart.getItems().clear();
        cartRepo.save(cart);
    }

    /** Chuyển cart từ session sang user khi đăng nhập */
    public void mergeSessionCartToUser(HttpSession session, Long userId) {
        String sessionId = session.getId();

        // Tìm cart của session (chưa đăng nhập)
        Optional<Cart> sessionCart = cartRepo.findBySessionId(sessionId);
        if (sessionCart.isEmpty() || sessionCart.get().getItems().isEmpty()) {
            return; // Không có cart session hoặc cart rỗng
        }

        // Tìm cart của user (đã có từ trước)
        Optional<Cart> userCart = cartRepo.findByUserId(userId);

        if (userCart.isEmpty()) {
            // User chưa có cart -> chuyển cart session thành cart user
            Cart cart = sessionCart.get();
            cart.setUserId(userId);
            cart.setSessionId(null); // Xóa sessionId
            cartRepo.save(cart);
        } else {
            // User đã có cart -> merge items từ session cart vào user cart
            Cart existingUserCart = userCart.get();
            Cart existingSessionCart = sessionCart.get();

            for (CartItem sessionItem : existingSessionCart.getItems()) {
                Optional<CartItem> existingItem = existingUserCart.getItems().stream()
                        .filter(i -> i.getProduct().getId() == sessionItem.getProduct().getId())
                        .findFirst();

                if (existingItem.isPresent()) {
                    // Cộng dồn số lượng
                    existingItem.get().setQuantity(existingItem.get().getQuantity() + sessionItem.getQuantity());
                } else {
                    // Thêm item mới vào user cart
                    sessionItem.setCart(existingUserCart);
                    existingUserCart.getItems().add(sessionItem);
                }
            }

            cartRepo.save(existingUserCart);
            // Xóa session cart
            cartRepo.delete(existingSessionCart);
        }
    }
}
