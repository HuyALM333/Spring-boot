package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.Role;
import com.example.My_projectDEMO.model.User;
import com.example.My_projectDEMO.model.UserStatus;
import com.example.My_projectDEMO.service.UserService;
import com.example.My_projectDEMO.service.AdminActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasAnyAuthority('ADMIN', 'SUPERADMIN')")
public class UserController {

    @Autowired
    private UserService userService; // ✅ Sửa từ UserRepository thành UserService
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AdminActivityService activityService;

    // Danh sách users
    @GetMapping("/users")
    public String listUsers(Model model, Authentication auth) {
        boolean isSuperAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("SUPERADMIN"));

        // SuperAdmin xem tất cả, Admin chỉ xem USER
        var users = isSuperAdmin ? userService.getAllUsers() // ✅ Sửa method call
                : userService.findByRole(Role.USER); // ✅ Sửa method call

        model.addAttribute("users", users);
        model.addAttribute("userCount", users.size());
        model.addAttribute("pageTitle", "Quản lý Người dùng");
        model.addAttribute("activePage", "users");
        return "admin/users";
    }

    // Chi tiết user
    @GetMapping("/users/{id}")
    public String viewUser(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        var user = userService.findById(id); // ✅ Sửa
        if (user.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy người dùng!");
            return "redirect:/admin/users";
        }
        model.addAttribute("user", user.get());
        return "admin/user-detail";
    }

    // Form tạo user
    @GetMapping("/users/create")
    public String createForm(Model model, Authentication auth) {
        model.addAttribute("user", new User());
        model.addAttribute("roles", getAvailableRoles(auth));
        model.addAttribute("statuses", UserStatus.values());
        return "admin/user-form";
    }

    // Tạo user
    @PostMapping("/users/create")
    public String createUser(@Valid @ModelAttribute User user, BindingResult result,
            Authentication auth, RedirectAttributes redirectAttributes, Model model) {

        // Validate role permission
        if (!canAssignRole(user.getRole(), auth)) {
            result.rejectValue("role", "error.role", "Không có quyền gán role này!");
        }

        if (userService.existsByEmail(user.getEmail())) { // ✅ Sửa
            result.rejectValue("email", "error.email", "Email đã tồn tại!");
        }

        if (result.hasErrors()) {
            model.addAttribute("roles", getAvailableRoles(auth));
            model.addAttribute("statuses", UserStatus.values());
            return "admin/user-form";
        }

        // Set password và save
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        user.setPasswordHash(encodedPassword);
        User savedUser = userService.save(user); // ✅ Sửa

        // Log activity
        activityService.logActivity("ADD", "USER", savedUser.getId(),
                "Tạo người dùng mới: " + savedUser.getEmail() + " (" + savedUser.getRole() + ")");

        redirectAttributes.addFlashAttribute("success", "Tạo người dùng thành công!");
        return "redirect:/admin/users";
    }

    // Form edit user
    @GetMapping("/users/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, Authentication auth,
            RedirectAttributes redirectAttributes) {
        var user = userService.findById(id); // ✅ Sửa
        if (user.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy người dùng!");
            return "redirect:/admin/users";
        }

        // Clear password
        user.get().setPassword("");
        model.addAttribute("user", user.get());
        model.addAttribute("roles", getAvailableRoles(auth));
        model.addAttribute("statuses", UserStatus.values());
        model.addAttribute("isEditing", true);
        return "admin/user-edit";
    }

    // Update user
    @PostMapping("/users/edit/{id}")
    public String updateUser(@PathVariable Long id, @Valid @ModelAttribute User user,
            BindingResult result, Authentication auth, RedirectAttributes redirectAttributes, Model model) {

        System.out.println("🔍 DEBUG: updateUser - ID: " + id);
        System.out.println("🔍 DEBUG: Current auth user: " + auth.getName());
        System.out.println("🔍 DEBUG: User authorities: " + auth.getAuthorities());
        System.out.println("🔍 DEBUG: Form user role: " + user.getRole());
        System.out.println("🔍 DEBUG: Form user status: " + user.getStatus());

        var existing = userService.findById(id); // ✅ Sửa
        if (existing.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy người dùng!");
            return "redirect:/admin/users";
        }

        System.out.println("🔍 DEBUG: Existing user role: " + existing.get().getRole());
        System.out.println("🔍 DEBUG: Role change: " + existing.get().getRole() + " -> " + user.getRole());

        // Validate role change
        if (!existing.get().getRole().equals(user.getRole()) && !canAssignRole(user.getRole(), auth)) {
            System.out.println("❌ DEBUG: Role change rejected - no permission");
            result.rejectValue("role", "error.role", "Không có quyền thay đổi role này!");
        }

        // Custom password validation - only validate if password is provided
        if (user.getPassword() != null && !user.getPassword().trim().isEmpty()) {
            String password = user.getPassword().trim();
            if (password.length() < 6) {
                result.rejectValue("password", "error.password", "Mật khẩu phải có ít nhất 6 ký tự!");
            }
        }

        // Check duplicate email
        if (!existing.get().getEmail().equals(user.getEmail()) && userService.existsByEmail(user.getEmail())) { // ✅ Sửa
            result.rejectValue("email", "error.email", "Email đã tồn tại!");
        }

        if (result.hasErrors()) {
            System.out.println("❌ DEBUG: Form has validation errors: " + result.getAllErrors());
            System.out.println(
                    "🔍 DEBUG: Form submitted data - Role: " + user.getRole() + ", Status: " + user.getStatus());
            System.out.println("🔍 DEBUG: Original user - Role: " + existing.get().getRole() + ", Status: "
                    + existing.get().getStatus());

            model.addAttribute("roles", getAvailableRoles(auth));
            model.addAttribute("statuses", UserStatus.values());
            model.addAttribute("isEditing", true);
            model.addAttribute("debugInfo", "Validation errors: " + result.getErrorCount() + " errors found");
            return "admin/user-edit";
        }

        // Update fields
        System.out.println("✅ DEBUG: Updating user fields...");
        existing.get().setFullName(user.getFullName());
        existing.get().setEmail(user.getEmail());
        existing.get().setPhone(user.getPhone());
        existing.get().setAddress(user.getAddress());
        existing.get().setRole(user.getRole());
        existing.get().setStatus(user.getStatus());

        System.out.println("🔍 DEBUG: After update - Role: " + existing.get().getRole() + ", Status: "
                + existing.get().getStatus());

        // Update password if provided
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            System.out.println("🔍 DEBUG: Updating password");
            String encoded = passwordEncoder.encode(user.getPassword());
            existing.get().setPassword(encoded);
            existing.get().setPasswordHash(encoded);
        }

        User updated = userService.save(existing.get()); // ✅ Sửa
        System.out.println("✅ DEBUG: User saved successfully");

        // Log activity
        activityService.logActivity("EDIT", "USER", id,
                "Cập nhật người dùng: " + updated.getEmail() + " (" + updated.getRole() + ")");

        redirectAttributes.addFlashAttribute("success", "Cập nhật người dùng thành công!");
        return "redirect:/admin/users";
    }

    // Xóa user
    @GetMapping("/users/delete/{id}")
    @PreAuthorize("hasAuthority('SUPERADMIN') or hasAuthority('ADMIN')")
    public String deleteUser(@PathVariable Long id, Authentication auth, RedirectAttributes redirectAttributes) {

        var user = userService.findById(id); // ✅ Sửa
        if (user.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy người dùng!");
            return "redirect:/admin/users";
        }

        // Không được xóa chính mình
        String currentEmail = auth.getName();
        if (user.get().getEmail().equals(currentEmail)) {
            redirectAttributes.addFlashAttribute("error", "Không thể xóa chính mình!");
            return "redirect:/admin/users";
        }

        userService.deleteById(id); // ✅ Sửa method call
        redirectAttributes.addFlashAttribute("success", "Xóa người dùng thành công!");
        return "redirect:/admin/users";
    }

    // Toggle status
    @PostMapping("/users/{id}/toggle-status")
    public String toggleStatus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        var user = userService.findById(id); // ✅ Sửa
        if (user.isPresent()) {
            var u = user.get();
            UserStatus oldStatus = u.getStatus();
            u.setStatus(u.getStatus() == UserStatus.ACTIVE ? UserStatus.LOCKED : UserStatus.ACTIVE);
            userService.save(u); // ✅ Sửa

            // Log activity
            activityService.logActivity("EDIT", "USER", id,
                    "Thay đổi trạng thái người dùng " + u.getEmail() + ": " + oldStatus + " → " + u.getStatus());

            redirectAttributes.addFlashAttribute("success", "Thay đổi trạng thái thành công!");
        }
        return "redirect:/admin/users";
    }

    // Helper methods
    private boolean canAssignRole(Role role, Authentication auth) {
        boolean isSuperAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("SUPERADMIN"));
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMIN"));

        System.out.println(
                "🔍 DEBUG canAssignRole: role=" + role + ", isSuperAdmin=" + isSuperAdmin + ", isAdmin=" + isAdmin);

        if (isSuperAdmin) {
            return true; // SuperAdmin có thể gán bất kỳ role nào
        } else if (isAdmin) {
            return role == Role.USER; // Admin chỉ có thể gán role USER
        }
        return false;
    }

    private Role[] getAvailableRoles(Authentication auth) {
        boolean isSuperAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("SUPERADMIN"));

        Role[] availableRoles = isSuperAdmin ? Role.values() : new Role[] { Role.USER };
        System.out.println("🔍 DEBUG getAvailableRoles: isSuperAdmin=" + isSuperAdmin + ", roles="
                + java.util.Arrays.toString(availableRoles));
        return availableRoles;
    }
}