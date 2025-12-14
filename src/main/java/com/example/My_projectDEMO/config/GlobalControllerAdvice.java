package com.example.My_projectDEMO.config;

import com.example.My_projectDEMO.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * GlobalControllerAdvice - Tự động thêm các biến toàn cục cho tất cả các
 * controller
 * Đảm bảo cartItemCount luôn có giá trị trên mọi trang
 */
@ControllerAdvice
public class GlobalControllerAdvice {

    @Autowired
    private CartService cartService;

    /**
     * Tự động thêm cartItemCount vào model cho tất cả các trang
     * 
     * @ModelAttribute được gọi trước mọi @RequestMapping
     */
    @ModelAttribute("cartItemCount")
    public int addCartItemCount(HttpSession session) {
        try {
            // Lấy userId từ SecurityContext nếu user đã đăng nhập
            Long userId = null;
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();

            if (auth != null && auth.isAuthenticated() && !auth.getPrincipal().equals("anonymousUser")) {
                // Lấy userId từ principal nếu có
                Object principal = auth.getPrincipal();
                if (principal instanceof org.springframework.security.core.userdetails.User) {
                    // Nếu dùng UserDetails, cần custom để lấy userId
                    // Tạm thời lấy từ session
                    userId = (Long) session.getAttribute("userId");
                } else {
                    userId = (Long) session.getAttribute("userId");
                }
            }

            // Lấy số lượng item trong giỏ hàng
            return cartService.getTotalUniqueItems(session, userId);

        } catch (Exception e) {
            // Nếu có lỗi, trả về 0 để tránh crash trang
            return 0;
        }
    }
}
