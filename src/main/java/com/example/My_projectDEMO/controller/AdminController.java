package com.example.My_projectDEMO.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.My_projectDEMO.service.BannerService;
import com.example.My_projectDEMO.service.ContactService;
import com.example.My_projectDEMO.service.UserService;
import com.example.My_projectDEMO.service.ProductService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private BannerService bannerService;
    
    @Autowired
    private ContactService contactService;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private ProductService productService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("pageTitle", "Dashboard");
        model.addAttribute("activePage", "dashboard");
        
        // Lấy dữ liệu thực từ service layer
        long totalBanners = bannerService.countBanners();
        long totalContacts = contactService.countContacts();
        long totalUsers = userService.countUsers();
        long totalProducts = productService.countProducts();
        
        model.addAttribute("totalBanners", totalBanners);
        model.addAttribute("totalContacts", totalContacts);
        model.addAttribute("totalMessages", 0); // Tính năng chưa phát triển
        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalProducts", totalProducts);
        
        return "admin/dashboard";
    }
}