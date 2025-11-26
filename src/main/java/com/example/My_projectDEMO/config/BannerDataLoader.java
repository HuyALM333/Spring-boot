package com.example.My_projectDEMO.config;

import com.example.My_projectDEMO.model.Banner;
import com.example.My_projectDEMO.repository.BannerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2) // Run after ProductDataLoader
public class BannerDataLoader implements CommandLineRunner {

    @Autowired
    private BannerRepository bannerRepository;

    @Override
    public void run(String... args) throws Exception {
        if (bannerRepository.count() == 0) {
            System.out.println("🎨 Đang tạo dữ liệu Banner mẫu từ thư mục images...");
            loadBannerData();
        } else {
            System.out.println(
                    "🎨 Database đã có " + bannerRepository.count() + " banner, bỏ qua việc thêm dữ liệu mẫu.");
        }
    }

    private void loadBannerData() {
        // Danh sách banner với ảnh từ thư mục images
        Banner[] banners = {
                new Banner(
                        "🔥 BEST SEASON SALE",
                        "Giảm giá lên đến 75% cho tất cả sản phẩm thời trang mùa thu",
                        "/images/banner1.png"),
                new Banner(
                        "💥 SALE CUỐI TUẦN",
                        "Khuyến mãi đặc biệt - Mua 2 tặng 1 cho áo thun và váy",
                        "/images/Banner2.png"),
                new Banner(
                        "🌟 BỘ SƯU TẬP MỚI",
                        "Thời trang công sở thanh lịch với chất liệu cao cấp",
                        "/images/Banner3.png"),
                new Banner(
                        "🎯 FLASH SALE 24H",
                        "Giảm giá sốc 50% trong 24 giờ - Nhanh tay kẻo lỡ!",
                        "/images/Banner4.png"),
                new Banner(
                        "👗 THỜI TRANG NỮ",
                        "Bộ sưu tập váy đầm dự tiệc sang trọng cho mùa lễ hội",
                        "/images/Banner5.png"),
                new Banner(
                        "🎁 KHUYẾN MÃI ĐẶC BIỆT",
                        "Mua từ 500k - Tặng voucher 100k cho lần mua tiếp theo",
                        "/images/Banner7.png"),
                new Banner(
                        "🏷️ THỜI TRANG TRENDY",
                        "Xu hướng thời trang 2025 - Phong cách trẻ trung, hiện đại",
                        "/images/images.jpg"),
                new Banner(
                        "💎 PREMIUM COLLECTION",
                        "Bộ sưu tập cao cấp với chất liệu silk và cotton organic",
                        "/images/images (1).jpg")
        };

        // Lưu tất cả banner vào database
        for (Banner banner : banners) {
            bannerRepository.save(banner);
        }

        System.out.println(" Đã tạo thành công " + banners.length + " banner mẫu!");
        System.out.println(" Tất cả banner đều sử dụng ảnh từ thư mục /images");

        // Hiển thị thống kê
        long totalBanners = bannerRepository.count();
        System.out.println(" Tổng số banner trong database: " + totalBanners);
    }
}