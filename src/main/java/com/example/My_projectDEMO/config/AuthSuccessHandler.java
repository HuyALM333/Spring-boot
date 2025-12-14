package com.example.My_projectDEMO.config;

import com.example.My_projectDEMO.model.User;
import com.example.My_projectDEMO.repository.UserRepository;
import com.example.My_projectDEMO.service.CartService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AuthSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException {

        HttpSession session = request.getSession();
        String userEmail = authentication.getName();

        // Lấy thông tin user từ database
        User user = userRepository.findByEmail(userEmail).orElse(null);
        if (user != null) {
            // Lưu user info vào session
            session.setAttribute("userId", user.getId());
            session.setAttribute("userEmail", user.getEmail());
            session.setAttribute("userRole", user.getRole().toString());

            // Merge cart từ session vào user cart
            cartService.mergeSessionCartToUser(session, user.getId());
        }

        // Redirect theo role
        String role = authentication.getAuthorities().iterator().next().getAuthority();
        if ("USER".equals(role)) {
            response.sendRedirect("/");
        } else if ("ADMIN".equals(role) || "SUPERADMIN".equals(role)) {
            response.sendRedirect("/admin/dashboard");
        } else {
            response.sendRedirect("/");
        }
    }
}