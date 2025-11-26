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
import com.example.My_projectDEMO.model.User;
import com.example.My_projectDEMO.model.Role;
import com.example.My_projectDEMO.repository.UserRepository;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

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
            System.out.println(" ADMIN LOGIN: Admin " + auth.getName() + " tried to login via user page, redirecting to admin login");
            return "redirect:/admin/login?error=admin"; 
        }
        return "redirect:/";
    }
}
