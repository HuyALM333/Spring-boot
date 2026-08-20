package com.example.My_projectDEMO.config;

import com.example.My_projectDEMO.model.User;
import com.example.My_projectDEMO.repository.UserRepository;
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
 * Đảm bảo cartItemCount và currentUser luôn có giá trị trên mọi trang
 */
@ControllerAdvice
public class GlobalControllerAdvice {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserRepository userRepository;

    /**
     * Tự động thêm currentUser vào model cho tất cả các trang (nếu đã đăng nhập)
     */
    @ModelAttribute("currentUser")
    public User addCurrentUser(HttpSession session) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.isAuthenticated() && !auth.getPrincipal().equals("anonymousUser")) {
                // Ưu tiên lấy từ session để tránh query DB nhiều lần
                User sessionUser = (User) session.getAttribute("currentUser");
                if (sessionUser != null) {
                    return sessionUser;
                }
                // Nếu chưa có trong session, query từ DB
                Long userId = (Long) session.getAttribute("userId");
                if (userId != null) {
                    return userRepository.findById(userId).orElse(null);
                }
                String email = (String) session.getAttribute("userEmail");
                if (email != null) {
                    return userRepository.findByEmail(email).orElse(null);
                }
            }
        } catch (Exception e) {
            // Không crash trang nếu có lỗi
        }
        return null;
    }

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
                userId = (Long) session.getAttribute("userId");
            }

            // Lấy số lượng item trong giỏ hàng
            return cartService.getTotalUniqueItems(session, userId);

        } catch (Exception e) {
            // Nếu có lỗi, trả về 0 để tránh crash trang
            return 0;
        }
    }
}
