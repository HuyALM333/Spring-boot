package com.example.My_projectDEMO.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.My_projectDEMO.model.User;
import com.example.My_projectDEMO.model.Role;
import com.example.My_projectDEMO.repository.UserRepository;
import com.example.My_projectDEMO.service.PasswordResetService;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PasswordResetService passwordResetService;

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerSubmit(@ModelAttribute User user, Model model) {
        if (userRepo.existsByEmail(user.getEmail())) {
            model.addAttribute("error", "Email đã tồn tại!");
            return "register";
        }
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword); // Set password
        user.setPasswordHash(encodedPassword); // Set password_hash
        user.setRole(Role.USER); // mặc định USER
        userRepo.save(user);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            Model model) {
        if (error != null) {
            model.addAttribute("error", "Email hoặc mật khẩu không đúng!");
        }
        if (logout != null) {
            model.addAttribute("message", "Đăng xuất thành công!");
        }
        return "login";
    }

    // Redirect sau login dựa theo role
    @GetMapping("/default")
    public String defaultAfterLogin(Authentication auth) {
        String role = auth.getAuthorities().iterator().next().getAuthority();

        System.out.println("🔍 DEFAULT REDIRECT: User " + auth.getName() + " has role: " + role);

        if (role.equals("USER"))
            return "redirect:/"; // User về trang chủ
        if (role.equals("ADMIN") || role.equals("SUPERADMIN")) {
            // Admin cần đăng nhập ở admin login page riêng
            System.out.println(" ADMIN LOGIN: Admin " + auth.getName()
                    + " tried to login via user page, redirecting to admin login");
            return "redirect:/admin/login?error=admin";
        }
        return "redirect:/";
    }

    // ==================== FORGOT PASSWORD ====================

    // Bước 1: Hiển thị form nhập email
    @GetMapping("/forgot-password")
    public String showForgotPasswordForm() {
        return "forgot-password";
    }

    // Bước 2: Xử lý gửi mã xác thực qua email
    @PostMapping("/forgot-password")
    public String processForgotPassword(@RequestParam String email, RedirectAttributes redirectAttributes) {
        try {
            passwordResetService.sendResetCode(email);
            redirectAttributes.addFlashAttribute("message", "Mã xác thực đã được gửi đến email của bạn!");
            redirectAttributes.addFlashAttribute("email", email);
            return "redirect:/verify-code";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/forgot-password";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi gửi email: " + e.getMessage());
            return "redirect:/forgot-password";
        }
    }

    // Bước 3: Hiển thị form nhập mã xác thực
    @GetMapping("/verify-code")
    public String showVerifyCodeForm() {
        return "verify-code";
    }

    // Bước 4: Xác thực mã
    @PostMapping("/verify-code")
    public String processVerifyCode(@RequestParam String email,
            @RequestParam String code,
            RedirectAttributes redirectAttributes) {
        try {
            passwordResetService.verifyCode(email, code);
            redirectAttributes.addFlashAttribute("message", "Xác thực thành công! Vui lòng nhập mật khẩu mới.");
            redirectAttributes.addFlashAttribute("email", email);
            redirectAttributes.addFlashAttribute("token", code);
            return "redirect:/reset-password";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            redirectAttributes.addFlashAttribute("email", email);
            return "redirect:/verify-code";
        }
    }

    // Bước 5: Hiển thị form đặt lại mật khẩu
    @GetMapping("/reset-password")
    public String showResetPasswordForm() {
        return "reset-password";
    }

    // Bước 6: Xử lý đặt lại mật khẩu
    @PostMapping("/reset-password")
    public String processResetPassword(@RequestParam String email,
            @RequestParam String token,
            @RequestParam String newPassword,
            @RequestParam String confirmPassword,
            RedirectAttributes redirectAttributes) {
        try {
            passwordResetService.resetPassword(email, token, newPassword, confirmPassword);
            redirectAttributes.addFlashAttribute("message", "Đặt lại mật khẩu thành công! Vui lòng đăng nhập.");
            return "redirect:/login";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            redirectAttributes.addFlashAttribute("email", email);
            redirectAttributes.addFlashAttribute("token", token);
            return "redirect:/reset-password";
        }
    }
}
