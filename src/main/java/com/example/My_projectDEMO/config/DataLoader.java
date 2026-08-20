package com.example.My_projectDEMO.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.My_projectDEMO.model.*;
import com.example.My_projectDEMO.repository.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductDetailRepository productDetailRepository;

    @Autowired
    private ColorRepository colorRepository;

    @Autowired
    private SizeRepository sizeRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        createSampleUsers();
        createSampleProducts();
    }

    private void createSampleProducts() {
        long count = productRepository.count();
        if (count > 0) {
            System.out.println("✅ Đã có " + count + " sản phẩm trong database. Bỏ qua tạo mẫu.");
            return;
        }

        System.out.println("📦 Tạo sản phẩm thời trang mẫu...");

        // ========== SẢN PHẨM 1: Áo Thun Cotton Nam Basic ==========
        Product p1 = createProduct("Áo Thun Cotton Nam Basic", "ao-thun-cotton-nam-basic",
                "Áo thun nam 100% cotton thoáng mát, form regular fit phù hợp mọi dáng người",
                1, 1, 10, 79000, 100,
                "https://i.postimg.cc/nV12wqGR/images.jpg", true, 250);
        addProductDetails(p1, new String[][] {
                { "C01", "M", "25", "0" }, { "C01", "L", "20", "10000" }, { "C01", "XL", "15", "20000" },
                { "C02", "M", "30", "0" }, { "C02", "L", "25", "10000" }, { "C02", "XL", "20", "20000" }
        });

        // ========== SẢN PHẨM 2: Áo Thun Nữ Form Rộng ==========
        Product p2 = createProduct("Áo Thun Nữ Form Rộng Oversize", "ao-thun-nu-form-rong-oversize",
                "Áo thun nữ form rộng phong cách Hàn Quốc, chất liệu mềm mại",
                2, 1, 15, 89000, 85,
                "https://i.postimg.cc/RhPcCQPv/images-1.jpg", true, 320);
        addProductDetails(p2, new String[][] {
                { "C08", "S", "15", "0" }, { "C08", "M", "20", "5000" }, { "C08", "L", "25", "15000" },
                { "C02", "S", "15", "0" }, { "C02", "M", "20", "5000" }, { "C02", "L", "20", "15000" }
        });

        // ========== SẢN PHẨM 3: Áo Polo Nam Cổ Bẻ ==========
        Product p3 = createProduct("Áo Polo Nam Cổ Bẻ", "ao-polo-nam-co-be",
                "Áo polo nam cổ bẻ thanh lịch, chất liệu pique cotton",
                1, 1, 8, 119000, 70,
                "https://i.postimg.cc/prdFS5P4/tai-xuong-1.jpg", true, 180);
        addProductDetails(p3, new String[][] {
                { "C03", "M", "15", "0" }, { "C03", "L", "20", "10000" }, { "C03", "XL", "15", "20000" },
                { "C01", "M", "15", "0" }, { "C01", "L", "18", "10000" }, { "C01", "XL", "12", "20000" }
        });

        // ========== SẢN PHẨM 4: Áo Thun Graphic Unisex ==========
        Product p4 = createProduct("Áo Thun Graphic Unisex", "ao-thun-graphic-unisex",
                "Áo thun in hình độc đáo, phong cách streetwear",
                3, 1, 12, 95000, 90,
                "https://i.postimg.cc/sXjQBGGx/tai-xuong-2.jpg", true, 420);
        addProductDetails(p4, new String[][] {
                { "C01", "M", "30", "0" }, { "C01", "L", "30", "5000" }, { "C01", "XL", "25", "15000" },
                { "C02", "M", "30", "0" }, { "C02", "L", "25", "5000" }, { "C02", "XL", "20", "15000" }
        });

        // ========== SẢN PHẨM 5: Quần Jean Nam Straight ==========
        Product p5 = createProduct("Quần Jean Nam Straight", "quan-jean-nam-straight",
                "Quần jean nam straight fit co giãn, phong cách trẻ trung",
                1, 2, 10, 179000, 65,
                "https://i.postimg.cc/1XTfYWCV/tai-xuong-4.jpg", true, 200);
        addProductDetails(p5, new String[][] {
                { "C07", "M", "20", "0" }, { "C07", "L", "25", "10000" }, { "C07", "XL", "15", "20000" },
                { "C01", "M", "20", "0" }, { "C01", "L", "15", "10000" }, { "C01", "XL", "10", "20000" }
        });

        // ========== SẢN PHẨM 6: Quần Jean Nữ Skinny ==========
        Product p6 = createProduct("Quần Jean Nữ Skinny", "quan-jean-nu-skinny",
                "Quần jean nữ skinny ôm dáng tôn form",
                2, 2, 15, 169000, 70,
                "https://i.postimg.cc/SQt2ssSQ/tai-xuong-5.jpg", true, 310);
        addProductDetails(p6, new String[][] {
                { "C07", "S", "20", "0" }, { "C07", "M", "25", "10000" }, { "C07", "L", "20", "20000" },
                { "C01", "S", "15", "0" }, { "C01", "M", "10", "10000" }, { "C01", "L", "10", "20000" }
        });

        // ========== SẢN PHẨM 7: Áo Sơ Mi Trắng Oxford ==========
        Product p7 = createProduct("Áo Sơ Mi Trắng Oxford", "ao-so-mi-trang-oxford",
                "Áo sơ mi trắng nam Oxford cao cấp, lịch lãm",
                4, 3, 5, 179000, 50,
                "https://i.postimg.cc/15k8GjVL/tai-xuong-7.jpg", true, 240);
        addProductDetails(p7, new String[][] {
                { "C02", "M", "15", "0" }, { "C02", "L", "20", "10000" }, { "C02", "XL", "15", "20000" },
                { "C02", "XXL", "10", "30000" }
        });

        // ========== SẢN PHẨM 8: Váy Midi Xòe ==========
        Product p8 = createProduct("Váy Midi Xòe", "vay-midi-xoe",
                "Váy midi xòe kiểu công chúa, chất liệu cao cấp",
                2, 4, 15, 159000, 40,
                "https://i.postimg.cc/FzJ91hp1/tai-xuong-12.jpg", true, 300);
        addProductDetails(p8, new String[][] {
                { "C08", "S", "15", "0" }, { "C08", "M", "15", "10000" }, { "C08", "L", "10", "20000" },
                { "C02", "S", "10", "0" }, { "C02", "M", "8", "10000" }, { "C02", "L", "5", "20000" }
        });

        // ========== SẢN PHẨM 9: Áo Hoodie Zip ==========
        Product p9 = createProduct("Áo Hoodie Zip", "ao-hoodie-zip",
                "Áo hoodie có khóa kéo ấm áp, form rộng thoải mái",
                3, 5, 12, 189000, 50,
                "https://i.postimg.cc/s2L4WNNQ/tai-xuong.jpg", true, 320);
        addProductDetails(p9, new String[][] {
                { "C01", "M", "15", "0" }, { "C01", "L", "20", "10000" }, { "C01", "XL", "15", "20000" },
                { "C04", "M", "10", "0" }, { "C04", "L", "8", "10000" }, { "C04", "XL", "5", "20000" }
        });

        // ========== SẢN PHẨM 10: Quần Short Kaki Nam ==========
        Product p10 = createProduct("Quần Short Kaki Nam", "quan-short-kaki-nam",
                "Quần short kaki nam thoáng mát mùa hè",
                1, 7, 0, 129000, 75,
                "https://i.postimg.cc/0yGfRJSD/Anh14.jpg", false, 160);
        addProductDetails(p10, new String[][] {
                { "C05", "M", "25", "0" }, { "C05", "L", "25", "10000" }, { "C05", "XL", "20", "20000" },
                { "C04", "M", "25", "0" }, { "C04", "L", "20", "10000" }, { "C04", "XL", "15", "20000" }
        });

        System.out.println("✅ Đã tạo " + productRepository.count() + " sản phẩm thời trang mẫu!");
    }

    private Product createProduct(String name, String slug, String description,
            int brandId, int categoryId, double discount, double price, int quantity,
            String defaultImage, boolean featured, int viewCount) {
        Product p = new Product();
        p.setName(name);
        p.setSlug(slug);
        p.setDescription(description);
        p.setBrandId(brandId);
        p.setCategoryId(categoryId);
        p.setDiscount(discount);
        p.setPrice(price);
        p.setQuantity(quantity);
        p.setDefaultImage(defaultImage);
        p.setFeatured(featured);
        p.setViewCount(viewCount);
        p.setStatus(true);
        p.setCreatedAt(LocalDateTime.now());
        p.setUpdatedAt(LocalDateTime.now());
        return productRepository.save(p);
    }

    private void addProductDetails(Product product, String[][] details) {
        List<ProductDetail> detailList = new ArrayList<>();
        for (String[] d : details) {
            ProductDetail pd = new ProductDetail();
            pd.setProductId(product.getId());
            pd.setIdColor(d[0]);
            pd.setIdSize(d[1]);
            pd.setIdStock(Integer.parseInt(d[2]));
            pd.setPriceDetail(Double.parseDouble(d[3]));
            detailList.add(pd);
        }
        productDetailRepository.saveAll(detailList);
    }

    private void createSampleUsers() {
        // Tạo admin mặc định nếu chưa có
        if (!userRepository.existsByEmail("admin@shopfashion.com")) {
            User admin = new User();
            admin.setFullName("Administrator");
            admin.setEmail("admin@shopfashion.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setPasswordHash(passwordEncoder.encode("admin123")); // ✅ Set cả 2 field
            admin.setRole(Role.ADMIN);
            admin.setStatus(com.example.My_projectDEMO.model.UserStatus.ACTIVE); // ✅ Set ACTIVE
            admin.setPhone("0123456789");
            admin.setAddress("Hà Nội, Việt Nam");

            userRepository.save(admin);
            System.out.println("✅ Created admin user: admin@shopfashion.com / admin123");
        }

        // ✅ FORCE UPDATE SuperAdmin role
        if (userRepository.existsByEmail("superadmin@shopfashion.com")) {
            User superAdmin = userRepository.findByEmail("superadmin@shopfashion.com").orElse(null);
            if (superAdmin != null) {
                boolean needUpdate = false;
                if (superAdmin.getRole() != Role.SUPERADMIN) {
                    superAdmin.setRole(Role.SUPERADMIN);
                    needUpdate = true;
                    System.out.println("🔄 Updated SuperAdmin role to SUPERADMIN");
                }
                if (superAdmin.getStatus() != com.example.My_projectDEMO.model.UserStatus.ACTIVE) {
                    superAdmin.setStatus(com.example.My_projectDEMO.model.UserStatus.ACTIVE);
                    needUpdate = true;
                    System.out.println("🔄 Updated SuperAdmin status to ACTIVE");
                }
                if (needUpdate) {
                    userRepository.save(superAdmin);
                }
            }
        } else {
            // Tạo superadmin mới nếu chưa có
            User superAdmin = new User();
            superAdmin.setFullName("Super Administrator");
            superAdmin.setEmail("superadmin@shopfashion.com");
            superAdmin.setPassword(passwordEncoder.encode("superadmin123"));
            superAdmin.setPasswordHash(passwordEncoder.encode("superadmin123")); // ✅ Set cả 2 field
            superAdmin.setRole(Role.SUPERADMIN); // ✅ Sửa thành SUPERADMIN
            superAdmin.setStatus(com.example.My_projectDEMO.model.UserStatus.ACTIVE); // ✅ Set ACTIVE
            superAdmin.setPhone("0987654321");
            superAdmin.setAddress("TP.HCM, Việt Nam");

            userRepository.save(superAdmin);
            System.out.println("✅ Created superadmin user: superadmin@shopfashion.com / superadmin123");
        }

        // Tạo user thường mặc định nếu chưa có
        if (!userRepository.existsByEmail("user@shopfashion.com")) {
            User user = new User();
            user.setFullName("Nguyễn Văn User");
            user.setEmail("user@shopfashion.com");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setPasswordHash(passwordEncoder.encode("user123")); // ✅ Set cả 2 field
            user.setRole(Role.USER);
            user.setStatus(com.example.My_projectDEMO.model.UserStatus.ACTIVE); // ✅ Set ACTIVE
            user.setPhone("0555666777");
            user.setAddress("Đà Nẵng, Việt Nam");

            userRepository.save(user);
            System.out.println("✅ Created user: user@shopfashion.com / user123");
        }

        System.out.println("🎉 Sample users are ready!");
        System.out.println("👤 Admin: admin@shopfashion.com / admin123");
        System.out.println("👤 SuperAdmin: superadmin@shopfashion.com / superadmin123");
        System.out.println("👤 User: user@shopfashion.com / user123");
    }
}
