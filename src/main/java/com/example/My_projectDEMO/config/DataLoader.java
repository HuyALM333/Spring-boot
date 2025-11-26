package com.example.My_projectDEMO.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.My_projectDEMO.model.Product;
import com.example.My_projectDEMO.model.User;
import com.example.My_projectDEMO.model.Role;
import com.example.My_projectDEMO.repository.ProductRepository;
import com.example.My_projectDEMO.repository.UserRepository;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // ✅ KIỂM TRA: Chỉ tạo nếu chưa có sản phẩm nào
        long count = productRepository.count();
        if (count == 0) {
            System.out.println("📦 Tạo 3 sản phẩm mẫu...");

            Product p1 = new Product();
            p1.setName("Laptop Dell Gaming");
            p1.setDefaultImage("/images/images.jpg");
            p1.setDescription("Laptop gaming chất lượng cao");
            p1.setQuantity(10);
            p1.setStatus(true);
            p1.setCreatedAt(LocalDateTime.now());
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setName("iPhone 15 Pro");
            p2.setDefaultImage("/images/banner1.png");
            p2.setDescription("Điện thoại thông minh Apple");
            p2.setQuantity(5);
            p2.setStatus(true);
            p2.setCreatedAt(LocalDateTime.now());
            productRepository.save(p2);

            Product p3 = new Product();
            p3.setName("Máy ảnh Canon");
            p3.setDefaultImage("/images/About.png");
            p3.setDescription("Máy ảnh chuyên nghiệp");
            p3.setQuantity(3);
            p3.setStatus(true);
            p3.setCreatedAt(LocalDateTime.now());
            productRepository.save(p3);

            System.out.println("✅ Đã tạo 3 sản phẩm mẫu!");
        } else {
            System.out.println("✅ Đã có " + count + " sản phẩm trong database. Bỏ qua tạo mẫu.");
        }

        // Tạo user mẫu
        createSampleUsers();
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
