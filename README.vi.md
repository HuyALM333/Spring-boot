# ShopFashion - Ứng dụng Thương mại Điện tử Thời trang

> **Nền tảng thương mại điện tử thời trang đầy đủ tính năng, xây dựng với Spring Boot 3.5, Thymeleaf và H2/PostgreSQL.**

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.5-6DB33F?logo=spring-boot)
![Java](https://img.shields.io/badge/Java-21-007396?logo=java)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-005F0F?logo=thymeleaf)
![H2 Database](https://img.shields.io/badge/H2_Database-2.3-0047AB)
![License](https://img.shields.io/badge/License-MIT-green)

---

## 📋 Mục lục

- [Tổng quan](#-tổng-quan)
- [Công nghệ sử dụng](#️-công-nghệ-sử-dụng)
- [Kiến trúc hệ thống](#️-kiến-trúc-hệ-thống)
- [Sơ đồ thực thể](#-sơ-đồ-thực-thể-entity-relationship)
- [Sơ đồ tuần tự](#-sơ-đồ-tuần-tự-sequence-diagram)
  - [Luồng đăng nhập](#1-luồng-đăng-nhập)
  - [Luồng mua hàng & thanh toán](#2-luồng-mua-hàng--thanh-toán)
  - [Luồng quản lý đơn hàng](#3-luồng-quản-lý-đơn-hàng)
  - [Luồng quản lý sản phẩm (Admin)](#4-luồng-quản-lý-sản-phẩm-admin)
- [Cấu trúc dự án](#-cấu-trúc-dự-án)
- [Hướng dẫn chạy](#-hướng-dẫn-chạy)
- [Danh sách API](#-danh-sách-api)
- [Ảnh chụp màn hình](#-ảnh-chụp-màn-hình)
- [Tính năng](#-tính-năng)
- [Giấy phép](#-giấy-phép)

---

## 📖 Tổng quan

**ShopFashion** là ứng dụng web thương mại điện tử toàn diện chuyên về thời trang. Hệ thống cung cấp trải nghiệm mua sắm trực tuyến hoàn chỉnh bao gồm duyệt sản phẩm, quản lý giỏ hàng, thanh toán an toàn, theo dõi đơn hàng, và bảng quản trị cho việc quản lý cửa hàng.

Ứng dụng được thiết kế để **phát triển local** với cơ sở dữ liệu H2 (chế độ tương thích MySQL) và sẵn sàng **triển khai production** trên Supabase (PostgreSQL) hoặc bất kỳ nền tảng đám mây nào.

### Khả năng chính

- **Khách hàng**: Duyệt sản phẩm, tìm kiếm, lọc theo màu sắc/kích thước, thêm vào giỏ, thanh toán, quản lý hồ sơ, xem lịch sử đơn hàng
- **Quản trị**: Bảng điều khiển phân tích, CRUD sản phẩm, quản lý đơn hàng, quản lý người dùng, hệ thống mã giảm giá, quản lý liên hệ, báo cáo doanh thu
- **Bảo mật**: Phân quyền (USER, ADMIN, SUPERADMIN), Spring Security, BCrypt, sẵn sàng Google OAuth2
- **Thanh toán**: Tích hợp cổng thanh toán VNPay, tạo mã QR, tạo hóa đơn PDF

---

## 🛠️ Công nghệ sử dụng

### Backend

| Công nghệ | Phiên bản | Mục đích |
|-----------|-----------|----------|
| Java | 21 | Ngôn ngữ lập trình chính |
| Spring Boot | 3.5.5 | Framework ứng dụng |
| Spring MVC | 6.2.10 | Tầng web (REST + MVC) |
| Spring Data JPA / Hibernate | 6.6.26 | ORM & truy cập dữ liệu |
| Spring Security | 6.x | Xác thực & phân quyền |
| Spring Validation | 6.x | Kiểm tra dữ liệu đầu vào |
| Spring Mail | 6.x | Gửi email |
| Spring WebSocket | 6.x | (Dependency có sẵn, chưa triển khai) |
| Thymeleaf | 3.1 | Template engine phía server |
| Thymeleaf Spring Security | 3.1 | Thẻ bảo mật cho template |
| JJWT | 0.11.5 | Xử lý JWT token |
| Apache POI | 5.2.5 | Xuất/nhập Excel |
| Apache PDFBox | 2.0.29 | Tạo hóa đơn PDF |
| ZXing | 3.5.1 | Tạo mã QR |

### Cơ sở dữ liệu

| Công nghệ | Mục đích |
|-----------|----------|
| H2 Database (chế độ MySQL) | Phát triển local |
| PostgreSQL | Production (Supabase) |
| HikariCP | Kết nối pool |

### Frontend

| Công nghệ | Mục đích |
|-----------|----------|
| Thymeleaf | Render HTML phía server |
| Bootstrap 4.6 | Framework UI & responsive |
| Font Awesome 6 | Thư viện icon |
| jQuery 3.6 | Thao tác DOM |
| SockJS + STOMP | (Dependency có sẵn, chưa triển khai) |
| Chart.js | Biểu đồ quản trị |

### DevOps & Công cụ

| Công cụ | Mục đích |
|---------|----------|
| Maven Wrapper 3.9.11 | Công cụ build |
| Supabase (PostgreSQL) | Cơ sở dữ liệu production |
| H2 Console | Trình duyệt database (dev) |
| Spring Actuator | Kiểm tra sức khỏe & giám sát |

---

## 🏗️ Kiến trúc hệ thống

```
┌─────────────────────────────────────────────────────────────────────┐
│                        TRÌNH DUYỆT KHÁCH HÀNG                        │
│  (HTML/CSS/JS - Bootstrap 4, jQuery, Thymeleaf templates)           │
└──────────────────────┬──────────────────────────────────────────────┘
                       │ HTTP
                       ▼
┌─────────────────────────────────────────────────────────────────────┐
│                   SPRING BOOT APPLICATION (Cổng 8081)                │
│                                                                      │
│  ┌───────────────────┐  ┌──────────────────┐  ┌──────────────────┐  │
│  │  Controllers      │  │  Spring Security │  │  Services Layer  │  │
│  │  (Người dùng)     │  │  (Auth + Vai trò) │  │  Logic nghiệp vụ │  │
│  │  Home, Product,   │  │  Đăng nhập form  │  │  Transactional   │  │
│  │  Cart, Checkout,  │  │  OAuth2 (Google) │  │  Validation      │  │
│  │  Order, Profile,  │  │  BCrypt mật khẩu │  │  Email, Invoice  │  │
│  │  Auth, Contact    │  │                  │  │                  │  │
│  └────────┬──────────┘  └──────────────────┘  └──────────────────┘  │
│           │                                                         │
│  ┌────────▼──────────┐  ┌──────────────────┐  ┌──────────────────┐  │
│  │  Admin Controllers │  │  Services Layer  │  │  Config          │  │
│  │  Dashboard, Banners│  │  Logic nghiệp vụ │  │  DataLoader,     │  │
│  │  Products, Orders, │──┤  Transactional   │──┤  SecurityConfig, │  │
│  │  Users, Reports,   │  │  Validation      │  │  SupabaseClient, │  │
│  │  Coupons, Contacts │  │  Email, Invoice  │  │  AuthSuccess     │  │
│  └────────┬──────────┘  └────────┬─────────┘  └──────────────────┘  │
│           │                      │                                   │
│           └──────────────────────┘                                   │
│                      │                                               │
│           ┌──────────▼──────────┐                                    │
│           │  Repository Layer   │                                    │
│           │  (Spring Data JPA)  │                                    │
│           └──────────┬──────────┘                                    │
└──────────────────────┼────────────────────────────────────────────────┘
                       │ JDBC / JPA
                       ▼
┌─────────────────────────────────────────────────────────────────────┐
│                        TẦNG CƠ SỞ DỮ LIỆU                           │
│                                                                      │
│  ┌──────────────────────────────────────────────────────────────┐   │
│  │  H2 (Local dev) / PostgreSQL (Production)                      │   │
│  │  Bảng: products, users, orders, carts, productdetail,        │   │
│  │  colors, sizes, reviews, coupons, banners, contacts,          │   │
│  │  payments, order_items, cart_items, variants, v.v. (20+)     │   │
│  └──────────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────────┘
```

### Các tầng kiến trúc

1. **Tầng trình bày** — Thymeleaf templates + Bootstrap UI
2. **Tầng Web** — Spring MVC Controllers (20 controllers)
3. **Tầng nghiệp vụ** — Service classes (15 services) với logic nghiệp vụ
4. **Tầng lưu trữ** — Spring Data JPA Repositories (20 repositories)
5. **Tầng dữ liệu** — H2 (dev) / PostgreSQL (production)

---

## 📊 Sơ đồ thực thể (Entity Relationship)

```
┌───────────┐     ┌──────────────┐     ┌──────────────┐
│   User    │1───▶│    Order     │1───▶│  OrderItem   │
└───────────┘     └──────────────┘     └──────────────┘
      │                  │                   │
      │                  │                   │
      ▼                  ▼                   ▼
┌───────────┐     ┌──────────────┐     ┌──────────────┐
│   Cart    │     │   Payment    │     │   Product    │
└───────────┘     └──────────────┘     └──────┬───────┘
      │                                       │
      ▼                                       │
┌───────────┐     ┌──────────────┐            │
│ CartItem  │────▶│ ProductDetail│◀───────────┘
└───────────┘     └──────┬───────┘
                         │
                    ┌────┴────┐
                    │         │
                    ▼         ▼
              ┌────────┐ ┌────────┐
              │ Color  │ │  Size  │
              └────────┘ └────────┘

┌───────────┐     ┌──────────────┐     ┌──────────────┐
│  Coupon   │     │   Review     │     │   Banner     │
└───────────┘     └──────────────┘     └──────────────┘

┌───────────┐     ┌──────────────┐     ┌──────────────┐
│  Contact  │     │AdminActivity │     │PasswordReset │
└───────────┘     └──────────────┘     └───────┬──────┘
                                               │
                                          ┌────┴────┐
                                          │  User   │
                                          └─────────┘
```

### Các thực thể chính

| Thực thể | Mô tả | Quan hệ chính |
|----------|-------|---------------|
| **User** | Khách hàng & quản trị (3 vai trò: USER, ADMIN, SUPERADMIN) | Có Orders, Cart, Reviews |
| **Product** | Sản phẩm thời trang với giá, giảm giá, ảnh, SEO | Có ProductDetails, Variants |
| **ProductDetail** | Cấp SKU: màu + size + tồn kho + giá | Liên kết với Color, Size, Product |
| **Color** | Màu sắc tham chiếu (C01-C10) | Được tham chiếu bởi ProductDetail |
| **Size** | Kích thước tham chiếu (S-XXL) | Được tham chiếu bởi ProductDetail |
| **Order** | Đơn hàng khách hàng với theo dõi trạng thái | Có OrderItems, liên kết User, Coupon |
| **OrderItem** | Sản phẩm trong đơn hàng | Liên kết Product, Order |
| **Cart** | Giỏ hàng (theo session hoặc user) | Có CartItems |
| **CartItem** | Sản phẩm trong giỏ kèm số lượng | Liên kết Product |
| **Coupon** | Mã giảm giá với quy tắc | Có CouponRules, UsageLogs |
| **Review** | Đánh giá sản phẩm | Liên kết Product, User |
| **Payment** | Giao dịch thanh toán | Liên kết Order |
| **Banner** | Banner trang chủ | Độc lập |
| **Contact** | Biểu mẫu liên hệ | Độc lập |
| **AdminActivity** | Nhật ký hoạt động quản trị | Liên kết User |

---

## 🔄 Sơ đồ tuần tự (Sequence Diagram)

### 1. Luồng đăng nhập

```
┌─────────┐     ┌───────────┐     ┌────────────┐     ┌──────────┐     ┌──────────┐
│ Browser │     │ AuthFilter│     │ AuthSuccess │     │ UserSvc  │     │   DB     │
│ (Client)│     │(Security) │     │  Handler   │     │          │     │          │
└────┬────┘     └─────┬─────┘     └─────┬──────┘     └────┬─────┘     └────┬─────┘
     │                │                  │                 │               │
     │  GET /login    │                  │                 │               │
     │───────────────▶│                  │                 │               │
     │  Trang đăng nhập│                  │                 │               │
     │◀───────────────│                  │                 │               │
     │                │                  │                 │               │
     │ POST /login    │                  │                 │               │
     │ (email+pass)   │                  │                 │               │
     │───────────────▶│                  │                 │               │
     │                │ Xác thực         │                 │               │
     │                │─────────────────▶│                 │               │
     │                │                  │ loadUserByEmail │               │
     │                │                  │────────────────▶│               │
     │                │                  │                 │──────────────▶│
     │                │                  │                 │◀──────────────│
     │                │                  │ Tìm thấy User   │               │
     │                │                  │◀────────────────│               │
     │                │                  │                 │               │
     │                │                  │ BCrypt khớp?    │               │
     │                │                  │ Lưu session     │               │
     │                │                  │ (userId, email) │               │
     │                │                  │                 │               │
     │                │   Thành công     │ Merge cart      │               │
     │                │◀─────────────────│                 │               │
     │                │                  │                 │               │
     │  Redirect /    │                  │                 │               │
     │◀───────────────│                  │                 │               │
     │                │                  │                 │               │
```

### 2. Luồng mua hàng & thanh toán

```
┌─────────┐     ┌───────────┐     ┌──────────┐     ┌──────────┐     ┌──────────┐     ┌───────────┐
│ Browser │     │ CartCtrl  │     │Checkout  │     │ OrderSvc │     │PaymentSvc│     │ VNPay GW │
│(Client) │     │           │     │Controller│     │          │     │          │     │          │
└────┬────┘     └─────┬─────┘     └────┬─────┘     └────┬─────┘     └────┬─────┘     └─────┬────┘
     │                │                │                 │               │                 │
     │ POST /cart/add │                │                 │               │                 │
     │───────────────▶│                │                 │               │                 │
     │◀───────────────│                │                 │               │                 │
     │                │                │                 │               │                 │
     │ GET /checkout  │                │                 │               │                 │
     │────────────────────────────────▶│                 │               │                 │
     │                │                │ Kiểm tra tồn    │               │                 │
     │                │                │────────────────▶│               │                 │
     │                │                │◀────────────────│               │                 │
     │ Form thanh toán│                │                 │               │                 │
     │◀────────────────────────────────│                 │               │                 │
     │                │                │                 │               │                 │
     │ POST /checkout │                │                 │               │                 │
     │────────────────────────────────▶│                 │               │                 │
     │                │                │ Tạo đơn hàng    │               │                 │
     │                │                │────────────────▶│               │                 │
     │                │                │ Áp mã giảm giá  │               │                 │
     │                │                │ Tạo thanh toán  │               │                 │
     │                │                │                 │──────────────▶│                 │
     │                │                │                 │               │  Tạo QR         │
     │                │                │                 │               │────────────────▶│
     │                │                │                 │               │◀────────────────│
     │                │                │  URL thanh toán │               │                 │
     │                │                │◀────────────────│               │                 │
     │  Redirect đến  │                │                 │               │                 │
     │  VNPay URL     │                │                 │               │                 │
     │◀────────────────────────────────│                 │               │                 │
     │                │                │                 │               │                 │
     │  (Người dùng thanh toán trên VNPay)               │               │                 │
     │─────────────────────────────────────────────────────────────────▶│                 │
     │◀──────────────────────────────────────────────────────────────────│                 │
     │                │                │                 │               │                 │
     │ GET /checkout/ │                │                 │               │                 │
     │ success?order= │                │                 │               │                 │
     │────────────────────────────────▶│                 │               │                 │
     │                │                │ Xác nhận đơn    │               │                 │
     │                │                │ Gửi email       │               │                 │
     │ Trang thành công│                │ Tạo hóa đơn    │               │                 │
     │◀────────────────────────────────│                 │               │                 │
```

### 3. Luồng quản lý đơn hàng

```
┌─────────┐     ┌───────────┐     ┌──────────┐     ┌──────────┐     ┌──────────┐
│ Browser │     │OrderCtrl  │     │ OrderSvc │     │  Email   │     │   DB     │
│(Client) │     │           │     │          │     │ Service  │     │          │
└────┬────┘     └─────┬─────┘     └────┬─────┘     └────┬─────┘     └────┬─────┘
     │                │                │                 │               │
     │ GET /orders    │                │                 │               │
     │───────────────▶│                │                 │               │
     │                │ findByUser()   │                 │               │
     │                │────────────────▶│                 │               │
     │                │                │────────────────▶│               │
     │                │◀────────────────│                 │               │
     │ Danh sách đơn  │◀────────────────│                 │               │
     │◀───────────────│                │                 │               │
     │                │                │                 │               │
     │ GET /orders/5  │                │                 │               │
     │───────────────▶│                │                 │               │
     │                │ findById()     │                 │               │
     │                │────────────────▶│                 │               │
     │                │◀────────────────│                 │               │
     │ Chi tiết đơn   │                │                 │               │
     │◀───────────────│                │                 │               │
     │                │                │                 │               │
     │ POST /orders/5 │                │                 │               │
     │ /cancel        │                │                 │               │
     │───────────────▶│                │                 │               │
     │                │ Hủy đơn hàng   │                 │               │
     │                │────────────────▶│                 │               │
     │                │                │ Hoàn tồn kho    │               │
     │                │                │ Gửi email hủy   │               │
     │                │                │────────────────▶│               │
     │                │◀────────────────│                 │               │
     │◀───────────────│                │                 │               │
```

### 4. Luồng quản lý sản phẩm (Admin)

```
┌─────────┐     ┌───────────┐     ┌──────────┐     ┌──────────┐     ┌──────────┐
│ Browser │     │ AdminCtrl │     │ProductSvc│     │Activity  │     │   DB     │
│(Client) │     │           │     │          │     │ Service  │     │          │
└────┬────┘     └─────┬─────┘     └────┬─────┘     └────┬─────┘     └────┬─────┘
     │                │                 │               │               │
     │ GET /admin/    │                 │               │               │
     │ products       │                 │               │               │
     │───────────────▶│                 │               │               │
     │                │ getAllProducts()│               │               │
     │                │────────────────▶│               │               │
     │                │◀────────────────│               │               │
     │ DS sản phẩm    │                 │               │               │
     │◀───────────────│                 │               │               │
     │                │                 │               │               │
     │ POST /admin/   │                 │               │               │
     │ products/save  │                 │               │               │
     │───────────────▶│                 │               │               │
     │                │ Tạo sản phẩm    │               │               │
     │                │────────────────▶│               │               │
     │                │  Lưu sản phẩm   │               │               │
     │                │                 │──────────────▶│               │
     │                │                 │               │ Ghi log       │
     │                │                 │               │──────────────▶│
     │                │◀────────────────│               │               │
     │ Redirect về    │                 │               │               │
     │ DS sản phẩm    │                 │               │               │
     │◀───────────────│                 │               │               │
```

---

## 📁 Cấu trúc dự án

```
src/
├── main/
│   ├── java/com/example/My_projectDEMO/
│   │   ├── config/                  # Cấu hình ứng dụng
│   │   │   ├── SecurityConfig.java      # Cấu hình Spring Security
│   │   │   ├── AuthSuccessHandler.java  # Xử lý sau đăng nhập
│   │   │   ├── GlobalControllerAdvice.java  # Thuộc tính toàn cục
│   │   │   ├── DataLoader.java          # Khởi tạo dữ liệu mẫu
│   │   │   ├── BannerDataLoader.java    # Dữ liệu banner mẫu
│   │   │   ├── ColorSizeDataLoader.java # Dữ liệu màu & size
│   │   │   ├── ContactDataLoader.java   # Dữ liệu liên hệ mẫu
│   │   │   ├── PasswordConfig.java      # Mã hóa BCrypt
│   │   │   └── SupabaseClient.java      # Client REST API Supabase
│   │   │
│   │   ├── controller/              # MVC Controllers (20 files)
│   │   │   ├── HomeController.java      # Trang chủ, tìm kiếm, /quanao, /tuixach
│   │   │   ├── AuthController.java      # Đăng nhập, đăng ký, quên mật khẩu
│   │   │   ├── ProductController.java   # Chi tiết sản phẩm, danh sách
│   │   │   ├── CartController.java      # Thao tác giỏ hàng
│   │   │   ├── CheckoutController.java  # Quy trình thanh toán
│   │   │   ├── OrderController.java     # Quản lý đơn hàng
│   │   │   ├── ProfileController.java   # Hồ sơ người dùng
│   │   │   ├── ReviewController.java    # Đánh giá sản phẩm
│   │   │   ├── ContactController.java   # Biểu mẫu liên hệ
│   │   │   ├── PaymentController.java   # Cổng thanh toán
│   │   │   ├── CouponController.java    # Hiển thị mã giảm giá
│   │   │   ├── BannerController.java    # Hiển thị banner
│   │   │   ├── AboutController.java     # Trang giới thiệu
│   │   │   ├── AdminController.java     # Bảng điều khiển admin
│   │   │   ├── AdminAuthController.java # Đăng nhập admin
│   │   │   ├── AdminOrderController.java# Quản lý đơn hàng admin
│   │   │   ├── UserController.java      # Quản lý người dùng admin
│   │   │   ├── SuperAdminController.java# Tính năng super admin
│   │   │   ├── ReportController.java    # Báo cáo doanh thu
│   │   │   └── UserReviewController.java# Quản lý đánh giá
│   │   │
│   │   ├── model/                   # JPA Entities (24 files)
│   │   │   ├── User.java               # Tài khoản người dùng
│   │   │   ├── Role.java               # Enum vai trò
│   │   │   ├── UserStatus.java         # Enum trạng thái
│   │   │   ├── Product.java            # Sản phẩm
│   │   │   ├── ProductDetail.java      # SKU: màu + size + tồn kho
│   │   │   ├── ProductDetailID.java    # Khóa phức hợp cho ProductDetail
│   │   │   ├── Variant.java            # Biến thể sản phẩm
│   │   │   ├── Color.java              # Màu tham chiếu
│   │   │   ├── Size.java               # Kích thước tham chiếu
│   │   │   ├── Cart.java               # Giỏ hàng
│   │   │   ├── CartItem.java           # Sản phẩm trong giỏ
│   │   │   ├── Order.java              # Đơn hàng
│   │   │   ├── OrderItem.java          # Sản phẩm trong đơn
│   │   │   ├── OrderStatus.java        # Enum trạng thái đơn
│   │   │   ├── Payment.java            # Giao dịch thanh toán
│   │   │   ├── PaymentMethod.java      # Enum phương thức thanh toán
│   │   │   ├── Coupon.java             # Mã giảm giá
│   │   │   ├── CouponRule.java         # Quy tắc mã giảm giá
│   │   │   ├── CouponUsageLog.java     # Lịch sử sử dụng mã
│   │   │   ├── Review.java             # Đánh giá sản phẩm
│   │   │   ├── Banner.java             # Banner trang chủ
│   │   │   ├── Contact.java            # Liên hệ
│   │   │   ├── AdminActivity.java      # Nhật ký admin
│   │   │   └── PasswordResetToken.java # Token đặt lại mật khẩu
│   │   │
│   │   ├── repository/              # Spring Data JPA Repositories (20 files)
│   │   ├── service/                 # Business Logic Services (15 files)
│   │   └── MyProjectDemoApplication.java  # Điểm vào chính
│   │
│   └── resources/
│       ├── templates/               # Thymeleaf templates
│       │   ├── fragments/               # Fragment dùng chung (header, footer, banner)
│       │   ├── admin/                   # Giao diện quản trị (20+ trang)
│       │   │   └── fragments/           # Layout & thông báo admin
│       │   ├── home.html, login.html, register.html, cart.html,
│       │   ├── checkout.html, profile.html, orders.html, ...
│       │   └── about.html, contact.html, coupons-user.html, ...
│       │
│       ├── static/                  # Tài nguyên tĩnh
│       │   ├── css/                     # Stylesheets
│       │   ├── js/                      # JavaScript files
│       │   └── images/                  # Ảnh
│       │
│       └── application.properties   # Cấu hình ứng dụng
│
└── test/                            # Kiểm thử
```

---

## 🚀 Hướng dẫn chạy

### Yêu cầu

- **Java 21** trở lên (khuyến nghị JDK 24)
- **Maven 3.9+** (hoặc dùng Maven Wrapper đi kèm)
- **Git** (để clone)

### Chạy nhanh (Phát triển local)

```bash
# 1. Clone repository
git clone https://github.com/your-username/ShopFashion.git
cd ShopFashion

# 2. Chạy ứng dụng (H2 database - không cần cài đặt)
# Trên Windows (PowerShell):
.\mvnw spring-boot:run

# Trên macOS/Linux:
./mvnw spring-boot:run

# 3. Mở trình duyệt
# http://localhost:8081
```

### Tài khoản mẫu

Ứng dụng tự động tạo dữ liệu mẫu khi chạy lần đầu:

| Vai trò | Email | Mật khẩu |
|---------|-------|----------|
| 👤 **Người dùng** | `user@shopfashion.com` | `user123` |
| 👑 **Quản trị** | `admin@shopfashion.com` | `admin123` |
| ⭐ **SuperAdmin** | `superadmin@shopfashion.com` | `superadmin123` |

### Các đường dẫn truy cập

| Trang | URL |
|-------|-----|
| 🏠 Trang chủ | http://localhost:8081 |
| 🔐 Đăng nhập | http://localhost:8081/login |
| 📝 Đăng ký | http://localhost:8081/register |
| 🛒 Giỏ hàng | http://localhost:8081/cart |
| 👤 Hồ sơ | http://localhost:8081/profile |
| 📦 Đơn hàng | http://localhost:8081/orders |
| 🛠️ Quản trị | http://localhost:8081/admin/dashboard |
| 🗄️ H2 Console | http://localhost:8081/h2-console (JDBC: `jdbc:h2:file:./data/shop`) |

### Triển khai Production (Supabase)

Để triển khai với Supabase PostgreSQL:

1. Tạo project Supabase và chạy `supabase-schema.sql` trong SQL Editor
2. Chạy `supabase-seed.sql` để có dữ liệu mẫu
3. Bỏ comment cấu hình PostgreSQL trong `application.properties`
4. Comment lại cấu hình H2
5. Cập nhật thông tin Supabase
6. Build và deploy

```bash
# Build JAR
.\mvnw clean package -DskipTests

# Chạy với cấu hình production
java -jar target/My_projectDEMO-0.0.1-SNAPSHOT.jar
```

---

## 🌐 Danh sách API

### API công khai

| Phương thức | URL | Mô tả |
|-------------|-----|-------|
| GET | `/` | Trang chủ với danh sách sản phẩm |
| GET | `/products/{id}` | Chi tiết sản phẩm |
| GET | `/quanao` | Danh mục quần áo |
| GET | `/tuixach` | Danh mục túi xách |
| GET | `/about` | Trang giới thiệu |
| GET | `/lienhe` | Biểu mẫu liên hệ |
| POST | `/lienhe` | Gửi liên hệ |
| GET | `/login` | Trang đăng nhập |
| POST | `/login` | Xử lý đăng nhập |
| GET | `/register` | Trang đăng ký |
| POST | `/register` | Xử lý đăng ký |
| GET | `/forgot-password` | Quên mật khẩu |
| GET | `/coupons/available` | Mã giảm giá có sẵn |

### API yêu cầu đăng nhập (USER)

| Phương thức | URL | Mô tả |
|-------------|-----|-------|
| GET | `/profile` | Xem hồ sơ |
| POST | `/profile/update` | Cập nhật hồ sơ |
| POST | `/profile/change-password` | Đổi mật khẩu |
| GET | `/cart` | Xem giỏ hàng |
| POST | `/cart/add` | Thêm vào giỏ |
| POST | `/cart/update` | Cập nhật số lượng |
| POST | `/cart/remove` | Xóa khỏi giỏ |
| GET | `/checkout` | Trang thanh toán |
| POST | `/checkout` | Đặt hàng |
| GET | `/orders` | Lịch sử đơn hàng |
| GET | `/orders/{id}` | Chi tiết đơn hàng |
| POST | `/orders/{id}/cancel` | Hủy đơn hàng |
| POST | `/reviews/submit` | Gửi đánh giá |

### API quản trị (ADMIN/SUPERADMIN)

| Phương thức | URL | Mô tả |
|-------------|-----|-------|
| GET | `/admin/dashboard` | Bảng điều khiển |
| GET | `/admin/products` | Quản lý sản phẩm |
| GET | `/admin/products/add` | Thêm sản phẩm |
| POST | `/admin/products/save` | Lưu sản phẩm |
| GET | `/admin/orders` | Quản lý đơn hàng |
| GET | `/admin/users` | Quản lý người dùng |
| GET | `/admin/contacts` | Quản lý liên hệ |
| GET | `/admin/banners` | Quản lý banner |
| GET | `/admin/coupons` | Quản lý mã giảm giá |
| GET | `/admin/reports` | Báo cáo doanh thu |

---

## 📸 Ảnh chụp màn hình

> *Chèn ảnh chụp màn hình vào đây để giới thiệu ứng dụng*

### Trang chủ
<!-- ![Trang chủ](screenshots/homepage.png) -->

### Chi tiết sản phẩm
<!-- ![Chi tiết sản phẩm](screenshots/product-detail.png) -->

### Giỏ hàng
<!-- ![Giỏ hàng](screenshots/cart.png) -->

### Thanh toán
<!-- ![Thanh toán](screenshots/checkout.png) -->

### Bảng điều khiển Admin
<!-- ![Admin Dashboard](screenshots/admin-dashboard.png) -->

### Trang hồ sơ
<!-- ![Hồ sơ](screenshots/profile.png) -->

---

## ✨ Tính năng

### Tính năng khách hàng
- ✅ Duyệt sản phẩm với tìm kiếm & lọc
- ✅ Chi tiết sản phẩm với chọn màu sắc/kích thước
- ✅ Quản lý giỏ hàng
- ✅ Thanh toán an toàn qua VNPay
- ✅ Theo dõi đơn hàng & lịch sử
- ✅ Quản lý hồ sơ người dùng
- ✅ Đổi mật khẩu
- ✅ Đánh giá & xếp hạng sản phẩm
- ✅ Thông báo qua email
- ✅ Mã giảm giá / khuyến mãi
- ✅ Biểu mẫu liên hệ
- ✅ Quên mật khẩu / đặt lại mật khẩu

### Tính năng quản trị
- ✅ Bảng điều khiển với thống kê & biểu đồ
- ✅ CRUD sản phẩm (với ảnh, màu sắc, kích thước)
- ✅ Quản lý đơn hàng (cập nhật trạng thái)
- ✅ Quản lý người dùng (vai trò & quyền hạn)
- ✅ Quản lý mã giảm giá (với engine quy tắc)
- ✅ Quản lý banner
- ✅ Quản lý liên hệ
- ✅ Báo cáo doanh thu & phân tích
- ✅ Nhật ký hoạt động
- ✅ Xuất/nhập Excel
- ✅ Tạo hóa đơn PDF
- ✅ Thanh toán qua mã QR

### Tính năng bảo mật
- ✅ Phân quyền (USER, ADMIN, SUPERADMIN)
- ✅ Mã hóa mật khẩu BCrypt
- ✅ Quản lý phiên (kiểm soát đồng thời)
- ✅ Sẵn sàng Google OAuth2
- ✅ Custom authentication provider
- ✅ Cổng đăng nhập admin riêng

---

## 📄 Giấy phép

Dự án này được cấp phép theo MIT License - xem file [LICENSE](LICENSE) để biết chi tiết.

---

## 🙏 Cảm ơn

- [Spring Boot](https://spring.io/projects/spring-boot)
- [Thymeleaf](https://www.thymeleaf.org/)
- [Bootstrap](https://getbootstrap.com/)
- [Font Awesome](https://fontawesome.com/)
- [Supabase](https://supabase.com/)
- [VNPay](https://vnpay.vn/)