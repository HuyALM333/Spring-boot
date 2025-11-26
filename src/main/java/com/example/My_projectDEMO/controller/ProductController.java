package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.Product;
import com.example.My_projectDEMO.model.Color;
import com.example.My_projectDEMO.model.Size;
import com.example.My_projectDEMO.model.ProductDetail;
import com.example.My_projectDEMO.service.ProductService;
import com.example.My_projectDEMO.repository.ColorRepository;
import com.example.My_projectDEMO.repository.SizeRepository;
import com.example.My_projectDEMO.repository.ProductDetailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ColorRepository colorRepository;

    @Autowired
    private SizeRepository sizeRepository;

    @Autowired
    private ProductDetailRepository productDetailRepository;

    /**
     * Trang danh sách sản phẩm
     * URL: /products
     */
    @GetMapping
    public String getAllProducts(Model model) {

        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        model.addAttribute("totalProducts", products.size());
        return "home";
    }

    /**
     * Trang admin quản lý sản phẩm
     * URL: /products/admin
     */
    @GetMapping("/admin")
    public String adminProductsPage(Model model) {
        List<Product> products = productService.getAllProducts();

        // Tính toán thống kê
        int totalProducts = products.size();
        int totalStock = products.stream().mapToInt(Product::getQuantity).sum();
        int totalViews = products.stream().mapToInt(Product::getViewCount).sum();
        long featuredCount = products.stream().filter(Product::isFeatured).count();

        // Thêm vào model
        model.addAttribute("products", products);
        model.addAttribute("totalProducts", totalProducts);
        model.addAttribute("totalStock", totalStock);
        model.addAttribute("totalViews", totalViews);
        model.addAttribute("featuredCount", featuredCount);
        model.addAttribute("pageTitle", "Quản lý sản phẩm");
        model.addAttribute("activePage", "products");

        return "admin/products-admin";
    }

    /**
     * Trang chi tiết sản phẩm
     * URL: /products/{id}
     */
    @GetMapping("/{id}")
    public String getProductDetail(@PathVariable("id") int id, Model model) {
        Optional<Product> productOpt = productService.getProductByIdWithDetails(id);

        if (productOpt.isEmpty()) {
            model.addAttribute("error", "Không tìm thấy sản phẩm với ID: " + id);
            return "error";
        }

        Product product = productOpt.get();
        model.addAttribute("product", product);

        // Thêm productDetails vào model nếu có
        if (product.getProductDetails() != null) {
            model.addAttribute("productDetails", product.getProductDetails());
        }

        // Lấy sản phẩm gợi ý an toàn
        try {
            List<Product> suggestedProducts = productService.findSimiProducts(
                    product.getName() != null ? product.getName() : "",
                    product.getId());

            System.out.println("=== DEBUG: Suggested Products ===");
            System.out.println("Product ID: " + product.getId() + ", Name: " + product.getName());
            System.out
                    .println("Suggested products count: " + (suggestedProducts != null ? suggestedProducts.size() : 0));

            if (suggestedProducts != null && !suggestedProducts.isEmpty()) {
                for (Product p : suggestedProducts) {
                    System.out.println("- Product ID: " + p.getId() + ", Name: " + p.getName());
                }
            }

            model.addAttribute("suggestedProducts", suggestedProducts != null ? suggestedProducts : new ArrayList<>());
        } catch (Exception e) {
            System.err.println("Error loading suggested products: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("suggestedProducts", new ArrayList<>());
        }

        return "productdetail"; // trả về template productdetail.html
    }

    /**
     * Trang thêm sản phẩm mới
     * URL: /products/new
     */
    @GetMapping("/new")
    public String showAddProductForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("pageTitle", "Thêm sản phẩm mới");
        model.addAttribute("activePage", "products");

        // Lấy tất cả màu sắc và size có sẵn
        try {
            List<Color> allColors = colorRepository.findAll();
            List<Size> allSizes = sizeRepository.findAll();

            model.addAttribute("allColors", allColors);
            model.addAttribute("allSizes", allSizes);

            System.out.println("Loaded " + allColors.size() + " colors and " + allSizes.size() + " sizes");
        } catch (Exception e) {
            System.err.println("Error loading colors and sizes: " + e.getMessage());
            model.addAttribute("allColors", new ArrayList<>());
            model.addAttribute("allSizes", new ArrayList<>());
        }

        return "admin/addproduct-admin"; // template form thêm sản phẩm
    }

    /**
     * Xử lý form thêm sản phẩm mới
     */
    @PostMapping("/new")
    public String addProduct(@ModelAttribute Product product,
            @RequestParam(value = "selectedColors", required = false) String[] selectedColors,
            @RequestParam(value = "selectedSizes", required = false) String[] selectedSizes,
            RedirectAttributes redirectAttributes) {
        try {
            // Lưu sản phẩm trước
            Product savedProduct = productService.saveProduct(product);

            // Tạo ProductDetail cho mỗi tổ hợp màu sắc và size
            if (selectedColors != null && selectedSizes != null) {
                for (String colorId : selectedColors) {
                    for (String sizeId : selectedSizes) {
                        ProductDetail productDetail = new ProductDetail();
                        productDetail.setProductId(savedProduct.getId());
                        productDetail.setIdColor(colorId);
                        productDetail.setIdSize(sizeId);
                        productDetail.setIdStock(product.getQuantity()); // Dùng quantity từ sản phẩm
                        productDetail.setPriceDetail(product.getPrice()); // Dùng price từ sản phẩm

                        productDetailRepository.save(productDetail);
                    }
                }
                System.out.println("Created ProductDetails for " + selectedColors.length + " colors and "
                        + selectedSizes.length + " sizes");
            }

            redirectAttributes.addFlashAttribute("success", "Thêm sản phẩm thành công!");
            return "redirect:/products/admin"; // redirect về trang admin
        } catch (Exception e) {
            System.err.println("Error adding product: " + e.getMessage());
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Lỗi khi thêm sản phẩm: " + e.getMessage());
            return "redirect:/products/new";
        }
    }

    /**
     * Trang sửa sản phẩm
     * URL: /products/{id}/edit
     */
    @GetMapping("/{id}/edit")
    public String showEditProductForm(@PathVariable("id") int id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Product> productOpt = productService.getProductById(id);

        if (productOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy sản phẩm với ID: " + id);
            return "redirect:/products/admin";
        }

        model.addAttribute("product", productOpt.get());
        model.addAttribute("pageTitle", "Sửa sản phẩm");
        model.addAttribute("activePage", "products");
        return "admin/editproduct-admin"; // template form sửa sản phẩm
    }

    /**
     * Xử lý form sửa sản phẩm
     */
    @PostMapping("/{id}/edit")
    public String updateProduct(@PathVariable("id") int id, @ModelAttribute Product product,
            RedirectAttributes redirectAttributes) {
        try {
            product.setId(id);
            productService.saveProduct(product);
            redirectAttributes.addFlashAttribute("success", "Cập nhật sản phẩm thành công!");
            return "redirect:/products/admin"; // redirect về trang admin
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi cập nhật sản phẩm: " + e.getMessage());
            return "redirect:/products/" + id + "/edit";
        }
    }

    /**
     * Xóa sản phẩm
     * URL: /products/{id}/delete
     */
    @PostMapping("/{id}/delete")
    public String deleteProduct(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        try {
            if (productService.getProductById(id).isPresent()) {
                productService.deleteProduct(id);
                redirectAttributes.addFlashAttribute("success", "Xóa sản phẩm thành công!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Không tìm thấy sản phẩm với ID: " + id);
            }
            return "redirect:/products/admin";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi khi xóa sản phẩm: " + e.getMessage());
            return "redirect:/products/admin";
        }
    }

}