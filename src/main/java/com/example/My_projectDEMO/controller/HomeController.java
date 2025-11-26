package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.Product;
import com.example.My_projectDEMO.service.ProductService;
import com.example.My_projectDEMO.service.BannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private ProductService productService;
    @Autowired
    private BannerService bannerService;

    @GetMapping("/")
    public String home(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<Product> products;

        if (keyword != null && !keyword.trim().isEmpty()) {
            
            products = productService.searchProducts(keyword.trim());
            model.addAttribute("keyword", keyword.trim());
            model.addAttribute("searchMessage",
                    "Tìm thấy " + products.size() + " sản phẩm cho từ khóa: \"" + keyword.trim() + "\"");
        } else {
            
            products = productService.getAllProducts();
            model.addAttribute("keyword", "");
        }
        model.addAttribute("banners", bannerService.getAllBanners());
        model.addAttribute("products", products);
        return "home";
    }

    @GetMapping("/home")
    public String homeAlias(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            return "redirect:/?keyword=" + keyword.trim();
        }
        return "redirect:/";
    }
}