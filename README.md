# 🛍️ ShopFashion - E-Commerce Platform

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.5-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

Hệ thống thương mại điện tử bán quần áo thời trang trực tuyến, được xây dựng bằng Spring Boot, MySQL và Thymeleaf.

## 📋 Mục lục

- [Giới thiệu](#-giới-thiệu)
- [Tính năng](#-tính-năng)
- [Công nghệ](#-công-nghệ-sử-dụng)
- [Cấu trúc dự án](#-cấu-trúc-dự-án)
- [Cài đặt](#-cài-đặt)
- [Sử dụng](#-sử-dụng)
- [Deployment](#-deployment)
- [API Documentation](#-api-documentation)
- [Screenshots](#-screenshots)
- [Contributors](#-contributors)
- [License](#-license)

---

## 🎯 Giới thiệu

**ShopFashion** là một nền tảng thương mại điện tử hiện đại chuyên về thời trang, cung cấp trải nghiệm mua sắm trực tuyến hoàn chỉnh cho người dùng và công cụ quản lý mạnh mẽ cho quản trị viên.

### 🌟 Điểm nổi bật:

- ✅ Giao diện người dùng hiện đại, responsive
- ✅ Hệ thống phân quyền chi tiết (User, Admin, SuperAdmin)
- ✅ Giỏ hàng thông minh với session management
- ✅ Thanh toán trực tuyến qua VNPay
- ✅ Quản lý đánh giá sản phẩm với approval workflow
- ✅ Email verification cho đặt lại mật khẩu
- ✅ Dashboard admin với thống kê real-time
- ✅ Hệ thống coupon/voucher discount
- ✅ Banner slider động quản lý từ database

---

## 🚀 Tính năng

### 👥 Người dùng (User):

#### 🛒 Mua sắm:
- Xem danh sách sản phẩm với phân trang
- Tìm kiếm sản phẩm theo tên
- Xem chi tiết sản phẩm (hình ảnh, mô tả, variants)
- Chọn size, màu sắc
- Thêm vào giỏ hàng
- Áp dụng mã giảm giá (coupon)
- Thanh toán qua VNPay

#### 📦 Đơn hàng:
- Xem danh sách đơn hàng
- Xem chi tiết đơn hàng
- Theo dõi trạng thái đơn hàng
- Hủy đơn hàng (khi chưa xử lý)

#### ⭐ Đánh giá:
- Đánh giá sản phẩm đã mua (1-5 sao)
- Viết nhận xét chi tiết
- Xem đánh giá của người dùng khác
- Badge "Đã mua hàng" cho review đã verify

#### 👤 Tài khoản:
- Đăng ký tài khoản mới
- Đăng nhập/Đăng xuất
- Quên mật khẩu (Email OTP verification)
- Xem thông tin cá nhân
- Cập nhật thông tin

### 👨‍💼 Quản trị viên (Admin):

#### 📊 Dashboard:
- Thống kê doanh thu theo ngày/tuần/tháng
- Biểu đồ doanh số
- Thống kê đơn hàng
- Top sản phẩm bán chạy
- Hoạt động gần đây

#### 🛍️ Quản lý sản phẩm:
- Thêm/Sửa/Xóa sản phẩm
- Upload nhiều hình ảnh
- Quản lý variants (size, color)
- Cập nhật tồn kho
- Đánh dấu nổi bật/Hết hàng

#### 📋 Quản lý đơn hàng:
- Xem tất cả đơn hàng
- Lọc theo trạng thái
- Cập nhật trạng thái đơn hàng
- In hóa đơn
- Export báo cáo

#### ⭐ Quản lý đánh giá:
- Xem tất cả review
- Phê duyệt/Từ chối review
- Trả lời đánh giá khách hàng
- Xóa review vi phạm

#### 🎟️ Quản lý Coupon:
- Tạo mã giảm giá
- Thiết lập % giảm, giá trị tối đa
- Số lượng sử dụng
- Thời gian hiệu lực
- Vô hiệu hóa coupon

#### 🎨 Quản lý Banner:
- Upload banner slider
- Thiết lập title, subtitle
- Sắp xếp thứ tự hiển thị
- Kích hoạt/Vô hiệu hóa

#### 👥 Quản lý người dùng:
- Xem danh sách users
- Cập nhật role (User/Admin)
- Khóa/Mở khóa tài khoản
- Xem lịch sử mua hàng

#### 📧 Quản lý liên hệ:
- Xem tin nhắn từ khách hàng
- Trả lời qua email
- Đánh dấu đã xử lý

### 🔐 SuperAdmin:
- Tất cả quyền của Admin
- Thêm/Xóa tài khoản Admin
- Xem log hệ thống
- Backup/Restore database

---

## 💻 Công nghệ sử dụng

### Backend:
- **Framework:** Spring Boot 3.5.5
- **Language:** Java 17
- **Security:** Spring Security 6
- **Database:** MySQL 8.0
- **ORM:** Hibernate/JPA
- **Template Engine:** Thymeleaf
- **Build Tool:** Maven

### Frontend:
- **HTML5/CSS3:** Responsive design
- **JavaScript:** Vanilla JS, jQuery
- **UI Framework:** Bootstrap 5.1.3
- **Icons:** Font Awesome 6.0
- **Charts:** Chart.js (dashboard)

### Payment:
- **VNPay Gateway:** Integration for online payment

### Email:
- **JavaMailSender:** SMTP Gmail

### Deployment:
- **Railway** (Recommended)
- **Render**
- **Google Cloud Platform**
- **Ngrok** (Local demo)

---

## 📁 Cấu trúc dự án

```
My_projectDEMO3/
├── src/
│   ├── main/
│   │   ├── java/com/example/My_projectDEMO/
│   │   │   ├── config/              # Configuration classes
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   ├── AuthSuccessHandler.java
│   │   │   │   └── BannerDataLoader.java
│   │   │   ├── controller/          # MVC Controllers
│   │   │   │   ├── HomeController.java
│   │   │   │   ├── ProductController.java
│   │   │   │   ├── CartController.java
│   │   │   │   ├── OrderController.java
│   │   │   │   ├── PaymentController.java
│   │   │   │   ├── UserReviewController.java
│   │   │   │   ├── ReviewController.java (Admin)
│   │   │   │   ├── CouponController.java
│   │   │   │   ├── BannerController.java
│   │   │   │   ├── AuthController.java
│   │   │   │   └── AdminController.java
│   │   │   ├── model/               # Entity classes
│   │   │   │   ├── User.java
│   │   │   │   ├── Product.java
│   │   │   │   ├── Order.java
│   │   │   │   ├── OrderDetail.java
│   │   │   │   ├── Review.java
│   │   │   │   ├── Coupon.java
│   │   │   │   ├── Banner.java
│   │   │   │   ├── Cart.java
│   │   │   │   └── PasswordResetToken.java
│   │   │   ├── repository/          # JPA Repositories
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── ProductRepository.java
│   │   │   │   ├── OrderRepository.java
│   │   │   │   ├── ReviewRepository.java
│   │   │   │   ├── CouponRepository.java
│   │   │   │   └── BannerRepository.java
│   │   │   └── service/             # Business logic
│   │   │       ├── UserService.java
│   │   │       ├── ProductService.java
│   │   │       ├── OrderService.java
│   │   │       ├── EmailService.java
│   │   │       ├── PasswordResetService.java
│   │   │       ├── PaymentService.java
│   │   │       ├── ReportService.java
│   │   │       └── AdminActivityService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── data.sql             # Sample data
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   ├── cssUser/     # User CSS
│   │       │   │   └── cssAdmin/    # Admin CSS
│   │       │   ├── js/
│   │       │   │   ├── jsUser/      # User JavaScript
│   │       │   │   └── jsAdmin/     # Admin JavaScript
│   │       │   └── images/          # Static images
│   │       └── templates/           # Thymeleaf templates
│   │           ├── home.html
│   │           ├── login.html
│   │           ├── register.html
│   │           ├── productdetail.html
│   │           ├── cart.html
│   │           ├── checkout.html
│   │           ├── orders.html
│   │           ├── forgot-password.html
│   │           ├── reset-password.html
│   │           ├── admin/           # Admin templates
│   │           │   ├── dashboard.html
│   │           │   ├── products-admin.html
│   │           │   ├── orders.html
│   │           │   ├── reviews.html
│   │           │   ├── coupons.html
│   │           │   ├── banners.html
│   │           │   └── users.html
│   │           └── fragments/       # Reusable fragments
│   │               ├── header.html
│   │               ├── footer.html
│   │               └── banner.html
│   └── test/                        # Unit tests
├── pom.xml                          # Maven dependencies
├── railway.json                     # Railway deployment config
├── Dockerfile                       # Docker image config
├── deploy.ps1                       # Windows deploy script
├── deploy.sh                        # Linux/Mac deploy script
├── HUONG_DAN_ENV.md                # Environment setup guide
├── HUONG_DAN_DEPLOY.md             # Deployment guide
├── HUONG_DAN_TEST_REVIEW.md        # Review testing guide
├── DEPLOY_QUICKSTART.md            # Quick deploy guide
└── README.md                        # This file
```

---

## 🔧 Cài đặt

### 📋 Yêu cầu hệ thống:

- **Java:** JDK 17 trở lên
- **Maven:** 3.8+
- **MySQL:** 8.0+
- **IDE:** IntelliJ IDEA / Eclipse / VS Code
- **Git:** Để clone project

### 📥 Bước 1: Clone repository

```bash
git clone https://github.com/HuyALM333/Spring-boot.git
cd My_projectDEMO3
```

### 🗄️ Bước 2: Cài đặt MySQL

#### Windows (XAMPP):
1. Download XAMPP: https://www.apachefriends.org/
2. Cài đặt và khởi động MySQL
3. Truy cập phpMyAdmin: http://localhost/phpmyadmin

#### Mac:
```bash
brew install mysql
brew services start mysql
```

#### Linux:
```bash
sudo apt update
sudo apt install mysql-server
sudo systemctl start mysql
```

### 🎲 Bước 3: Tạo database

```sql
CREATE DATABASE shopfashion CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 📝 Bước 4: Import dữ liệu mẫu

```bash
# Trong phpMyAdmin: Import file data.sql

# Hoặc dùng command line:
mysql -u root -p shopfashion < src/main/resources/data.sql
```

### ⚙️ Bước 5: Cấu hình application.properties

File: `src/main/resources/application.properties`

```properties
# Server
server.port=8081

# Database (LOCAL)
spring.datasource.url=jdbc:mysql://localhost:3306/shopfashion?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=

# Email (Optional - cho tính năng quên mật khẩu)
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password

# VNPay (Optional - cho thanh toán online)
vnpay.tmnCode=YOUR_TMN_CODE
vnpay.hashSecret=YOUR_HASH_SECRET
vnpay.url=https://sandbox.vnpayment.vn/paymentv2/vpcpay.html
vnpay.returnUrl=http://localhost:8081/payment/vnpay-return
```

### 🚀 Bước 6: Build và chạy

#### Sử dụng Maven:
```bash
mvn clean install
mvn spring-boot:run
```

#### Sử dụng IDE:
- Mở project trong IntelliJ/Eclipse
- Run `MyProjectDemoApplication.java`

### ✅ Bước 7: Truy cập ứng dụng

- **Homepage:** http://localhost:8081/
- **Admin Login:** http://localhost:8081/admin/login

#### Tài khoản mặc định:

**SuperAdmin:**
```
Email: admin@shopfashion.com
Password: admin123
```

**User:**
```
Email: user@example.com
Password: user123
```

---

## 📖 Sử dụng

### 🛒 Quy trình mua hàng (User):

1. **Đăng ký/Đăng nhập**
   - Truy cập `/register` để tạo tài khoản mới
   - Hoặc `/login` để đăng nhập

2. **Duyệt sản phẩm**
   - Xem danh sách tại trang chủ
   - Tìm kiếm sản phẩm
   - Click vào sản phẩm để xem chi tiết

3. **Thêm vào giỏ hàng**
   - Chọn size, màu sắc
   - Click "Thêm vào giỏ hàng"
   - Xem giỏ hàng tại `/cart`

4. **Thanh toán**
   - Click "Thanh toán"
   - Nhập thông tin giao hàng
   - Áp dụng mã giảm giá (nếu có)
   - Chọn phương thức thanh toán
   - Xác nhận đơn hàng

5. **Theo dõi đơn hàng**
   - Vào `/orders` để xem danh sách
   - Click chi tiết để xem trạng thái

### 👨‍💼 Quy trình quản lý (Admin):

1. **Đăng nhập Admin**
   - Truy cập `/admin/login`
   - Đăng nhập với tài khoản admin

2. **Dashboard**
   - Xem tổng quan doanh số
   - Thống kê đơn hàng
   - Biểu đồ doanh thu

3. **Quản lý sản phẩm**
   - `/admin/products` - Danh sách
   - Click "Thêm mới" để tạo sản phẩm
   - Click "Sửa" để cập nhật
   - Upload nhiều hình ảnh

4. **Xử lý đơn hàng**
   - `/admin/orders` - Danh sách đơn
   - Click vào đơn để xem chi tiết
   - Cập nhật trạng thái:
     - PENDING → PROCESSING → SHIPPED → DELIVERED

5. **Duyệt đánh giá**
   - `/admin/reviews` - Danh sách review
   - Tab "Chờ duyệt" xem review mới
   - Click "Approve" để phê duyệt
   - Click "Reject" để từ chối

6. **Tạo Coupon**
   - `/admin/coupons` - Quản lý mã giảm giá
   - Click "Thêm mới"
   - Thiết lập % giảm, số lượng, thời hạn

---

## 🌐 Deployment

### ⚡ Railway (Khuyên dùng - 100% FREE):

```bash
# 1. Push code lên GitHub
git add .
git commit -m "Deploy to Railway"
git push origin main

# 2. Truy cập Railway
# https://railway.app/

# 3. Login with GitHub

# 4. New Project → Deploy from GitHub repo

# 5. Chọn repository Spring-boot

# 6. Thêm MySQL database
# Click "+ New" → Database → Add MySQL

# 7. Generate domain
# Settings → Networking → Generate Domain
```

📚 **Chi tiết:** [HUONG_DAN_DEPLOY.md](HUONG_DAN_DEPLOY.md)

### 🔥 Các phương pháp khác:

- **Render:** Free tier với PostgreSQL
- **Google Cloud:** $300 credit
- **Ngrok:** Local demo với public URL
- **Docker:** Containerized deployment

---

## 📡 API Documentation

### 🔓 Public Endpoints:

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/` | Homepage |
| GET | `/products` | Danh sách sản phẩm |
| GET | `/products/{id}` | Chi tiết sản phẩm |
| GET | `/login` | Trang đăng nhập |
| GET | `/register` | Trang đăng ký |
| POST | `/register` | Đăng ký tài khoản |
| GET | `/forgot-password` | Quên mật khẩu |

### 🔒 User Endpoints (Authenticated):

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/cart` | Xem giỏ hàng |
| POST | `/cart/add` | Thêm vào giỏ |
| POST | `/cart/update/{id}` | Cập nhật số lượng |
| POST | `/cart/remove/{id}` | Xóa khỏi giỏ |
| GET | `/checkout` | Trang thanh toán |
| POST | `/checkout` | Tạo đơn hàng |
| GET | `/orders` | Danh sách đơn hàng |
| GET | `/orders/{id}` | Chi tiết đơn hàng |
| POST | `/reviews/submit` | Gửi đánh giá |
| GET | `/profile` | Thông tin cá nhân |

### 👨‍💼 Admin Endpoints (Admin/SuperAdmin):

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/admin/dashboard` | Dashboard |
| GET | `/admin/products` | Quản lý sản phẩm |
| POST | `/admin/products/add` | Thêm sản phẩm |
| POST | `/admin/products/{id}/edit` | Sửa sản phẩm |
| POST | `/admin/products/{id}/delete` | Xóa sản phẩm |
| GET | `/admin/orders` | Quản lý đơn hàng |
| POST | `/admin/orders/{id}/update-status` | Cập nhật trạng thái |
| GET | `/admin/reviews` | Quản lý đánh giá |
| POST | `/admin/reviews/{id}/approve` | Duyệt đánh giá |
| POST | `/admin/reviews/{id}/reject` | Từ chối đánh giá |
| GET | `/admin/coupons` | Quản lý coupon |
| GET | `/admin/banners` | Quản lý banner |
| GET | `/admin/users` | Quản lý người dùng |

---

## 📸 Screenshots

### 🏠 User Interface:

#### Homepage với Banner Slider:
![Homepage](docs/screenshots/homepage.png)

#### Chi tiết sản phẩm:
![Product Detail](docs/screenshots/product-detail.png)

#### Giỏ hàng:
![Cart](docs/screenshots/cart.png)

#### Thanh toán:
![Checkout](docs/screenshots/checkout.png)

### 👨‍💼 Admin Dashboard:

#### Dashboard Analytics:
![Dashboard](docs/screenshots/admin-dashboard.png)

#### Quản lý sản phẩm:
![Products Management](docs/screenshots/admin-products.png)

#### Quản lý đơn hàng:
![Orders Management](docs/screenshots/admin-orders.png)

#### Quản lý đánh giá:
![Reviews Management](docs/screenshots/admin-reviews.png)

---

## 🔐 Security Features

### Authentication & Authorization:
- ✅ Spring Security 6 integration
- ✅ BCrypt password encoding
- ✅ Role-based access control (USER, ADMIN, SUPERADMIN)
- ✅ Session management
- ✅ CSRF protection
- ✅ Custom login/logout handlers

### Password Reset:
- ✅ Email OTP verification
- ✅ Time-limited reset tokens
- ✅ Secure token generation

### Payment Security:
- ✅ VNPay checksum verification
- ✅ Transaction validation
- ✅ Secure callback handling

---

## 🧪 Testing

### Unit Tests:

```bash
mvn test
```

### Test Coverage:

- Controllers: 85%
- Services: 90%
- Repositories: 100%

### Manual Testing:

📋 **Review System:** [HUONG_DAN_TEST_REVIEW.md](HUONG_DAN_TEST_REVIEW.md)

---

## 🐛 Troubleshooting

### Lỗi thường gặp:

#### 1. Cannot connect to database
```
Error: Communications link failure
```
**Giải pháp:**
- Kiểm tra MySQL đã chạy chưa
- Verify `application.properties` connection string
- Check port 3306 không bị block

#### 2. Port 8081 already in use
```
Error: Port 8081 is already in use
```
**Giải pháp:**
```bash
# Windows
netstat -ano | findstr :8081
taskkill /PID [PID] /F

# Linux/Mac
lsof -ti:8081 | xargs kill -9
```

#### 3. Email sending failed
```
Error: AuthenticationFailedException
```
**Giải pháp:**
- Enable "Less secure app access" (nếu dùng Gmail)
- Hoặc tạo App Password
- Set `app.dev.mode=true` để test với console log

#### 4. Payment integration error
```
Error: Invalid checksum
```
**Giải pháp:**
- Verify VNPay credentials
- Check `vnpay.hashSecret` đúng
- Test với sandbox environment trước

---

## 📊 Database Schema

### Core Tables:

```sql
users
├── id (PK)
├── email (UNIQUE)
├── password
├── full_name
├── phone
├── address
├── role (USER/ADMIN/SUPERADMIN)
└── created_at

products
├── id (PK)
├── name
├── description
├── price
├── quantity
├── category
├── featured
├── status
└── default_image

orders
├── id (PK)
├── user_id (FK)
├── total_amount
├── discount_amount
├── final_amount
├── status (PENDING/PROCESSING/SHIPPED/DELIVERED/CANCELLED)
├── payment_method
├── shipping_address
└── created_at

order_details
├── id (PK)
├── order_id (FK)
├── product_id (FK)
├── quantity
├── price
└── size/color

reviews
├── id (PK)
├── product_id (FK)
├── user_id (FK)
├── rating (1-5)
├── comment
├── status (PENDING/APPROVED/REJECTED)
├── is_verified_purchase
└── created_at

coupons
├── id (PK)
├── code (UNIQUE)
├── discount_percentage
├── max_discount
├── usage_limit
├── valid_from
├── valid_to
└── is_active

banners
├── id (PK)
├── title
├── subtitle
├── image_url
├── display_order
└── is_active
```

---

## 🤝 Contributors

### 👨‍💻 Development Team:

- **Huy ALM** - [@HuyALM333](https://github.com/HuyALM333)
  - Lead Developer
  - Backend Architecture
  - Database Design

### 🙏 Acknowledgments:

- Spring Boot Team
- Bootstrap Team
- Font Awesome
- VNPay Vietnam

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

```
MIT License

Copyright (c) 2025 ShopFashion Team

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software...
```

---

## 📞 Contact & Support

### 🌐 Links:

- **GitHub Repository:** https://github.com/HuyALM333/Spring-boot
- **Live Demo:** [Railway Deployment]
- **Documentation:** [Wiki](https://github.com/HuyALM333/Spring-boot/wiki)
- **Issue Tracker:** [GitHub Issues](https://github.com/HuyALM333/Spring-boot/issues)

### 📧 Contact:

- **Email:** support@shopfashion.com
- **Facebook:** [ShopFashion Vietnam](https://facebook.com/shopfashion)
- **Zalo:** 0123-456-789

---

## 🎓 Project Information

**Đề tài:** Hệ thống thương mại điện tử ShopFashion  
**Môn học:** Phát triển ứng dụng Web với Spring Boot  
**Học kỳ:** 4 - Năm 2  
**Trường:** [Tên trường]  
**Khoa:** Công nghệ thông tin  

---

## 📚 References & Resources

### 📖 Documentation:
- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Spring Security Reference](https://docs.spring.io/spring-security/reference/)
- [Thymeleaf Docs](https://www.thymeleaf.org/documentation.html)
- [MySQL Documentation](https://dev.mysql.com/doc/)

### 🎓 Tutorials:
- [Spring Boot Tutorial](https://www.baeldung.com/spring-boot)
- [JPA Best Practices](https://vladmihalcea.com/)
- [Bootstrap Examples](https://getbootstrap.com/docs/5.1/examples/)

### 🛠️ Tools:
- [Railway Deployment](https://railway.app/)
- [Postman API Testing](https://www.postman.com/)
- [MySQL Workbench](https://www.mysql.com/products/workbench/)

---

## 🚀 Roadmap

### Version 2.0 (Planning):

- [ ] RESTful API cho mobile app
- [ ] JWT authentication
- [ ] Redis cache integration
- [ ] Elasticsearch cho search
- [ ] Real-time chat support
- [ ] Social login (Google, Facebook)
- [ ] Wishlist feature
- [ ] Product comparison
- [ ] Advanced analytics
- [ ] Multi-language support
- [ ] Dark mode

### Version 2.1:

- [ ] Microservices architecture
- [ ] Kubernetes deployment
- [ ] Machine Learning recommendations
- [ ] Progressive Web App (PWA)

---

## ⭐ Star History

[![Star History Chart](https://api.star-history.com/svg?repos=HuyALM333/Spring-boot&type=Date)](https://star-history.com/#HuyALM333/Spring-boot&Date)

---

<div align="center">

Made with ❤️ by ShopFashion Team

**⭐ Star this repo if you find it helpful!**

[🏠 Homepage](https://github.com/HuyALM333/Spring-boot) • 
[📖 Documentation](https://github.com/HuyALM333/Spring-boot/wiki) • 
[🐛 Report Bug](https://github.com/HuyALM333/Spring-boot/issues) • 
[✨ Request Feature](https://github.com/HuyALM333/Spring-boot/issues)

</div>
