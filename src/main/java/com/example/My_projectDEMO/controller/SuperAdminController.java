package com.example.My_projectDEMO.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.My_projectDEMO.model.User;
import com.example.My_projectDEMO.model.Role;
import com.example.My_projectDEMO.service.UserService;

@Controller
@RequestMapping("/superadmin")
public class SuperAdminController {
    @Autowired
    private UserService userService; 

    

    // SUPERADMIN có thể đổi tất cả quyền
    @PostMapping("/change-role")
    public String changeRole(@RequestParam Long userId, @RequestParam Role newRole) {
        User user = userService.findById(userId).orElseThrow(); 
        user.setRole(newRole);
        userService.save(user); 
        return "redirect:/admin/dashboard";
    }
}
