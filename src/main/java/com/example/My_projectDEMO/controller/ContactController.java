package com.example.My_projectDEMO.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.My_projectDEMO.service.ContactService;
import com.example.My_projectDEMO.model.Contact;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@RequestMapping({"/admin/contacts","/user/contacts"})
public class ContactController {

    @Autowired
    private ContactService contactService;

    // ==========================
    // 1) Hiển thị trang quản lý contacts với danh sách
    // ==========================
    @GetMapping
    public String contactsPage(Model model) {
        List<Contact> contacts = contactService.getAllContacts();
        model.addAttribute("contacts", contacts);
        model.addAttribute("pageTitle", "Quản lý liên hệ");
        model.addAttribute("activePage", "contacts");
        return "admin/contacts";
    }

    // ==========================
    // 2) Hiển thị form thêm contact
    // ==========================
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("contact", new Contact());
        model.addAttribute("pageTitle", "Thêm liên hệ mới");
        model.addAttribute("activePage", "contacts");
        return "admin/contact-form";
    }

    // ==========================
    // 3) Xử lý thêm contact
    // ==========================
    @PostMapping("/add")
    public String addContact(@ModelAttribute Contact contact, RedirectAttributes redirectAttributes) {
        try {
            contactService.saveContact(contact);
            redirectAttributes.addFlashAttribute("successMessage", "Thêm liên hệ thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra khi thêm liên hệ!");
        }
        return "redirect:/admin/contacts";
    }

    // ==========================
    // 4) Hiển thị form sửa contact
    // ==========================
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Contact contact = contactService.getContactById(id);
            if (contact != null) {
                model.addAttribute("contact", contact);
                model.addAttribute("pageTitle", "Sửa liên hệ");
                model.addAttribute("activePage", "contacts");
                return "admin/contact-form";
            } else {
                redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy liên hệ!");
                return "redirect:/admin/contacts";
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra!");
            return "redirect:/admin/contacts";
        }
    }

    // ==========================
    // 5) Xử lý cập nhật contact
    // ==========================
    @PostMapping("/edit/{id}")
    public String updateContact(@PathVariable int id, @ModelAttribute Contact contact, RedirectAttributes redirectAttributes) {
        try {
            contact.setId(id);
            contactService.saveContact(contact);
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật liên hệ thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra khi cập nhật liên hệ!");
        }
        return "redirect:/admin/contacts";
    }

    // ==========================
    // 6) Xóa contact
    // ==========================
    @PostMapping("/delete/{id}")
    public String deleteContact(@PathVariable int id, RedirectAttributes redirectAttributes) {
        try {
            contactService.deleteContact(id);
            redirectAttributes.addFlashAttribute("successMessage", "Xóa liên hệ thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra khi xóa liên hệ!");
        }
        return "redirect:/admin/contacts";
    }

    // ==========================
    // 7) Xem chi tiết contact
    // ==========================
    @GetMapping("/view/{id}")
    public String viewContact(@PathVariable int id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Contact contact = contactService.getContactById(id);
            if (contact != null) {
                model.addAttribute("contact", contact);
                model.addAttribute("pageTitle", "Chi tiết liên hệ");
                model.addAttribute("activePage", "contacts");
                return "admin/contact-detail";
            } else {
                redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy liên hệ!");
                return "redirect:/admin/contacts";
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra!");
            return "redirect:/admin/contacts";
        }
    }

    // ==========================
    // 8) nhận form từ trang người dùng (homepage)
    // ==========================
    @PostMapping("/form")
    public String submitContactForm(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String message,
            RedirectAttributes redirectAttributes) {

        Contact contact = new Contact();
        contact.setName(name);
        contact.setEmail(email);
        contact.setMessage(message);

        try {
            contactService.saveContact(contact);
            redirectAttributes.addFlashAttribute("success", "Cảm ơn! Chúng tôi sẽ liên hệ sớm.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Có lỗi xảy ra. Vui lòng thử lại!");
        }

        return "redirect:/";
    }
}