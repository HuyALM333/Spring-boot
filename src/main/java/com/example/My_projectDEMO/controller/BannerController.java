package com.example.My_projectDEMO.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import com.example.My_projectDEMO.service.BannerService;
import com.example.My_projectDEMO.service.AdminActivityService;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.My_projectDEMO.model.Banner;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;

@Controller
public class BannerController {

    @Autowired
    private BannerService bannerService;

    @Autowired
    private AdminActivityService activityService;

    /**
     *
     * Hiển thị danh sách banner trong admin panel
     */
    @GetMapping("/admin/banners")
    public String showBannerList(Model model) {
        List<Banner> banners = bannerService.getAllBanners();
        model.addAttribute("banners", banners);
        model.addAttribute("pageTitle", "Quản lý Banner");
        model.addAttribute("activePage", "banners");
        return "admin/banners";
    }

    /**
     * Hiển thị form thêm banner mới
     */
    @GetMapping("/admin/banners/add")
    public String showAddBannerForm(Model model) {
        model.addAttribute("banner", new Banner());
        model.addAttribute("pageTitle", "Thêm Banner Mới");
        model.addAttribute("activePage", "banners");
        return "admin/banner-form";
    }

    /**
     * Xử lý thêm banner mới
     */
    @PostMapping("/admin/banners/add")
    public String addBanner(@ModelAttribute Banner banner, RedirectAttributes redirectAttributes) {
        try {
            bannerService.saveBanner(banner);

            // Log activity
            activityService.logActivity("ADD", "BANNER", (long) banner.getId(),
                    "Thêm banner mới: " + banner.getTitle());

            redirectAttributes.addFlashAttribute("successMessage", "Thêm banner thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra khi thêm banner!");
        }
        return "redirect:/admin/banners";
    }

    /**
     * Hiển thị form sửa banner
     */
    @GetMapping("/admin/banners/edit/{id}")
    public String showEditBannerForm(@PathVariable int id, Model model, RedirectAttributes redirectAttributes) {
        return bannerService.getBannerById(id)
                .map(banner -> {
                    model.addAttribute("banner", banner);
                    model.addAttribute("pageTitle", "Sửa Banner");
                    model.addAttribute("activePage", "banners");
                    return "admin/banner-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy banner!");
                    return "redirect:/admin/banners";
                });
    }

    /**
     * Xử lý cập nhật banner
     */
    @PostMapping("/admin/banners/edit/{id}")
    public String updateBanner(@PathVariable int id, @ModelAttribute Banner banner,
            RedirectAttributes redirectAttributes) {
        try {
            banner.setId(id);
            bannerService.saveBanner(banner);

            // Log activity
            activityService.logActivity("EDIT", "BANNER", (long) id,
                    "Cập nhật banner: " + banner.getTitle());

            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật banner thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra khi cập nhật banner!");
        }
        return "redirect:/admin/banners";
    }

    /**
     * Xóa banner
     */
    @PostMapping("/admin/banners/delete/{id}")
    public String deleteBanner(@PathVariable int id, RedirectAttributes redirectAttributes) {
        try {
            Banner banner = bannerService.getBannerById(id).orElse(null);
            bannerService.deleteBanner(id);

            // Log activity
            activityService.logActivity("DELETE", "BANNER", (long) id,
                    "Xóa banner" + (banner != null ? ": " + banner.getTitle() : " #" + id));

            redirectAttributes.addFlashAttribute("successMessage", "Xóa banner thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra khi xóa banner!");
        }
        return "redirect:/admin/banners";
    }

    @GetMapping("/banner")
    public String homePage(Model model) {
        model.addAttribute("banners", bannerService.getAllBanners());
        return "fragments/banner :: banners";
    }

}