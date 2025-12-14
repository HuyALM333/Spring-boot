package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.*;
import com.example.My_projectDEMO.service.ProductService;
import com.example.My_projectDEMO.service.ProductExcelService;
import com.example.My_projectDEMO.service.AdminActivityService;
import com.example.My_projectDEMO.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductExcelService productExcelService;

    @Autowired
    private AdminActivityService activityService;

    @Autowired
    private ColorRepository colorRepository;

    @Autowired
    private SizeRepository sizeRepository;

    @Autowired
    private ProductDetailRepository productDetailRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserRepository userRepository;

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
        // Truyền danh sách productDetails để Thymeleaf hiển thị màu sắc và size
        model.addAttribute("productDetails", product.getProductDetails());
        // Lấy thông tin review
        try {
            Long productIdLong = Long.valueOf(id);

            // Lấy danh sách review đã được duyệt
            List<Review> reviews = reviewRepository.findByProductIdAndStatusOrderByCreatedAtDesc(
                    productIdLong, Review.ReviewStatus.APPROVED);
            model.addAttribute("reviews", reviews);

            // Tính rating trung bình
            Double avgRating = reviewRepository.getAverageRatingByProductId(productIdLong);
            model.addAttribute("averageRating", avgRating != null ? avgRating : 0.0);

            // Đếm số review
            long reviewCount = reviewRepository.countByProductIdAndStatus(productIdLong, Review.ReviewStatus.APPROVED);
            model.addAttribute("reviewCount", reviewCount);

            // Kiểm tra user đã login chưa
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            boolean canReview = false;
            boolean hasReviewed = false;

            if (auth != null && auth.isAuthenticated() && !auth.getPrincipal().equals("anonymousUser")) {
                String email = auth.getName();
                Optional<User> userOpt = userRepository.findByEmail(email);

                if (userOpt.isPresent()) {
                    User user = userOpt.get();
                    // Kiểm tra đã review chưa
                    hasReviewed = reviewRepository.existsByUserIdAndProductId(user.getId(), productIdLong);
                    // Chỉ cho phép review nếu chưa review
                    canReview = !hasReviewed;
                }
            }

            model.addAttribute("canReview", canReview);
            model.addAttribute("hasReviewed", hasReviewed);

        } catch (Exception e) {
            System.err.println("Error loading reviews: " + e.getMessage());
            model.addAttribute("reviews", new ArrayList<>());
            model.addAttribute("averageRating", 0.0);
            model.addAttribute("reviewCount", 0L);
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

            // Log activity
            activityService.logActivity("ADD", "PRODUCT", (long) savedProduct.getId(),
                    "Thêm sản phẩm mới: " + savedProduct.getName());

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
            Product updated = productService.saveProduct(product);

            // Log activity
            activityService.logActivity("EDIT", "PRODUCT", (long) id,
                    "Cập nhật sản phẩm: " + updated.getName());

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
            Optional<Product> productOpt = productService.getProductById(id);
            if (productOpt.isPresent()) {
                Product product = productOpt.get();
                productService.deleteProduct(id);

                // Log activity
                activityService.logActivity("DELETE", "PRODUCT", (long) id,
                        "Xóa sản phẩm: " + product.getName());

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

    /**
     * Tải file Excel mẫu
     * URL: /products/template
     */
    @GetMapping("/template")
    public ResponseEntity<byte[]> downloadTemplate() {
        try {
            byte[] excelData = productExcelService.generateTemplateExcel();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", "product_template.xlsx");

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(excelData);
        } catch (Exception e) {
            System.err.println("Error generating template: " + e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Export danh sách sản phẩm ra Excel
     * URL: /products/export
     */
    @GetMapping("/export")
    public ResponseEntity<byte[]> exportProducts() {
        try {
            byte[] excelData = productExcelService.exportProductsToExcel();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", "products_export.xlsx");

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(excelData);
        } catch (Exception e) {
            System.err.println("Error exporting products: " + e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * Import sản phẩm từ file Excel
     * URL: /products/import
     */
    @PostMapping("/import")
    public String importProducts(@RequestParam("file") MultipartFile file,
            RedirectAttributes redirectAttributes) {
        try {
            if (file.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Vui lòng chọn file Excel");
                return "redirect:/products/admin";
            }

            String filename = file.getOriginalFilename();
            if (filename == null || (!filename.endsWith(".xlsx") && !filename.endsWith(".xls"))) {
                redirectAttributes.addFlashAttribute("error",
                        "File không đúng định dạng. Vui lòng chọn file Excel (.xlsx hoặc .xls)");
                return "redirect:/products/admin";
            }

            Map<String, Object> result = productExcelService.importProductsFromExcel(file);

            int successCount = (int) result.get("success");
            int errorCount = (int) result.get("error");
            @SuppressWarnings("unchecked")
            List<String> errors = (List<String>) result.get("errors");

            if (successCount > 0) {
                redirectAttributes.addFlashAttribute("success",
                        "Import thành công " + successCount + " sản phẩm!" +
                                (errorCount > 0 ? " (" + errorCount + " lỗi)" : ""));
            }

            if (errorCount > 0 && !errors.isEmpty()) {
                redirectAttributes.addFlashAttribute("errors", errors);
            }

            return "redirect:/products/admin";
        } catch (Exception e) {
            System.err.println("Error importing products: " + e.getMessage());
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Lỗi khi import: " + e.getMessage());
            return "redirect:/products/admin";
        }
    }

}