package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.service.UserService;
import com.example.My_projectDEMO.model.User;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminAuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Show admin login page
     */
    @GetMapping("/login")
    public String showAdminLogin(Model model, 
                                @RequestParam(value = "error", required = false) String error,
                                @RequestParam(value = "logout", required = false) String logout) {
        
        if (error != null) {
            model.addAttribute("errorMessage", "Email hoặc mật khẩu admin không đúng!");
        }
        
        if (logout != null) {
            model.addAttribute("successMessage", "Đăng xuất admin thành công!");
        }
        
        return "admin/admin-login";
    }

    /**
     * Handle admin login form submission
     */
    @PostMapping("/login")
    public String processAdminLogin(@RequestParam("username") String email,
                                   @RequestParam("password") String password,
                                   HttpSession session,
                                   RedirectAttributes redirectAttributes) {
        
        System.out.println("🔍 ADMIN LOGIN: Attempting admin login for: " + email);
        
        try {
            // Tìm user
            Optional<User> userOpt = userService.findByEmail(email);
            
            if (userOpt.isEmpty()) {
                System.out.println("ADMIN LOGIN: Admin not found: " + email);
                redirectAttributes.addFlashAttribute("errorMessage", "Email admin không tồn tại!");
                return "redirect:/admin/login?error=true";
            }
            
            User user = userOpt.get();
            
            // Kiểm tra role ADMIN hoặc SUPERADMIN
            if (!user.getRole().name().equals("ADMIN") && !user.getRole().name().equals("SUPERADMIN")) {
                System.out.println("ADMIN LOGIN: User không có quyền admin: " + email + ", Role: " + user.getRole());
                redirectAttributes.addFlashAttribute("errorMessage", "Bạn không có quyền truy cập admin!");
                return "redirect:/admin/login?error=true";
            }
            
            // Kiểm tra password
            if (!passwordEncoder.matches(password, user.getPassword())) {
                System.out.println("ADMIN LOGIN: Wrong password for admin: " + email);
                redirectAttributes.addFlashAttribute("errorMessage", "Mật khẩu admin không đúng!");
                return "redirect:/admin/login?error=true";
            }
            
            System.out.println(" ADMIN LOGIN: Admin login successful: " + email + ", Role: " + user.getRole());
            
            // Tạo admin authentication riêng
            UsernamePasswordAuthenticationToken authToken = 
                new UsernamePasswordAuthenticationToken(email, null, 
                    java.util.List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority(user.getRole().name())));
            
            SecurityContextHolder.getContext().setAuthentication(authToken);
            
            // Đặt admin flag trong session
            session.setAttribute("ADMIN_AUTHENTICATED", true);
            session.setAttribute("ADMIN_EMAIL", email);
            session.setAttribute("ADMIN_ROLE", user.getRole().name());
            
            return "redirect:/admin/dashboard";
            
        } catch (Exception e) {
            System.out.println("ADMIN LOGIN ERROR: " + e.getMessage());
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi hệ thống đăng nhập admin!");
            return "redirect:/admin/login?error=true";
        }
    }

    /**
     * Admin logout
     */
    @GetMapping("/logout") 
    public String adminLogout(HttpSession session) {
        System.out.println(" ADMIN LOGOUT: Logging out admin");
        
        // Xóa admin session attributes
        session.removeAttribute("ADMIN_AUTHENTICATED");
        session.removeAttribute("ADMIN_EMAIL");
        session.removeAttribute("ADMIN_ROLE");
        
        // Clear security context
        SecurityContextHolder.clearContext();
        
        return "redirect:/admin/login?logout=true";
    }
}