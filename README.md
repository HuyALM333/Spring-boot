# ShopFashion - E-Commerce Web Application

> **A full-featured fashion e-commerce platform built with Spring Boot 3.5, Thymeleaf, and H2/PostgreSQL.**

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.5-6DB33F?logo=spring-boot)
![Java](https://img.shields.io/badge/Java-21-007396?logo=java)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-005F0F?logo=thymeleaf)
![H2 Database](https://img.shields.io/badge/H2_Database-2.3-0047AB)
![License](https://img.shields.io/badge/License-MIT-green)

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Tech Stack](#️-tech-stack)
- [System Architecture](#️-system-architecture)
- [Entity Relationship Diagram](#-entity-relationship-diagram)
- [Sequence Diagrams](#-sequence-diagrams)
  - [User Authentication Flow](#1-user-authentication-flow)
  - [Shopping Cart & Checkout Flow](#2-shopping-cart--checkout-flow)
  - [Order Management Flow](#3-order-management-flow)
  - [Admin Product Management Flow](#4-admin-product-management-flow)
- [Project Structure](#-project-structure)
- [How to Run](#-how-to-run)
- [API Endpoints](#-api-endpoints)
- [Screenshots](#-screenshots)
- [Features](#-features)
- [License](#-license)

---

## 📖 Overview

**ShopFashion** is a full-stack e-commerce web application specializing in fashion retail. It provides a complete online shopping experience including product browsing, shopping cart management, secure checkout, order tracking, and an admin dashboard for store management.

The application is designed for **local development** with H2 database (MySQL compatibility mode) and ready for **production deployment** on Supabase (PostgreSQL) or any cloud platform.

### Key Capabilities

- **Customer-facing**: Browse products, search, filter by color/size, add to cart, checkout, manage profile, view order history
- **Admin panel**: Dashboard analytics, product CRUD, order management, user management, coupon system, contact management, sales reports
- **Security**: Role-based access control (USER, ADMIN, SUPERADMIN), Spring Security, BCrypt password hashing, Google OAuth2 ready
- **Payment**: Integrated VNPay payment gateway, QR code generation, invoice PDF generation

---

## 🛠️ Tech Stack

### Backend

| Technology | Version | Purpose |
|-----------|---------|---------|
| Java | 21 | Core programming language |
| Spring Boot | 3.5.5 | Application framework |
| Spring MVC | 6.2.10 | Web layer (REST + MVC) |
| Spring Data JPA / Hibernate | 6.6.26 | ORM & database access |
| Spring Security | 6.x | Authentication & authorization |
| Spring Validation | 6.x | Input validation |
| Spring Mail | 6.x | Email sending |
| Spring WebSocket | 6.x | (Dependency available, not yet implemented) |
| Thymeleaf | 3.1 | Server-side template engine |
| Thymeleaf Spring Security | 3.1 | Security taglib for templates |
| JJWT | 0.11.5 | JWT token handling |
| Apache POI | 5.2.5 | Excel export/import |
| Apache PDFBox | 2.0.29 | PDF invoice generation |
| ZXing | 3.5.1 | QR code generation |

### Database

| Technology | Purpose |
|-----------|---------|
| H2 Database (MySQL mode) | Local development |
| PostgreSQL | Production (Supabase) |
| HikariCP | Connection pooling |

### Frontend

| Technology | Purpose |
|-----------|---------|
| Thymeleaf | Server-side HTML rendering |
| Bootstrap 4.6 | UI framework & responsive design |
| Font Awesome 6 | Icon library |
| jQuery 3.6 | DOM manipulation |
| SockJS + STOMP | (Dependency available, not yet implemented) |
| Chart.js | Admin dashboard charts |

### DevOps & Tools

| Tool | Purpose |
|-----|---------|
| Maven Wrapper 3.9.11 | Build tool |
| Supabase (PostgreSQL) | Production database |
| H2 Console | Database browser (dev) |
| Spring Actuator | Health checks & monitoring |

---

## 🏗️ System Architecture

```
┌─────────────────────────────────────────────────────────────────────┐
│                        CLIENT BROWSER                                │
│  (HTML/CSS/JS - Bootstrap 4, jQuery, Thymeleaf templates)           │
└──────────────────────┬──────────────────────────────────────────────┘
                       │ HTTP
                       ▼
┌─────────────────────────────────────────────────────────────────────┐
│                   SPRING BOOT APPLICATION (Port 8081)                │
│                                                                      │
│  ┌───────────────────┐  ┌──────────────────┐  ┌──────────────────┐  │
│  │  Controllers      │  │  Spring Security │  │  Services Layer  │  │
│  │  (User-facing)    │  │  (Auth + Roles)  │  │  Business Logic  │  │
│  │  Home, Product,   │  │  LOGIN form      │  │  Transactional   │  │
│  │  Cart, Checkout,  │  │  OAuth2 (Google) │  │  Validation      │  │
│  │  Order, Profile,  │  │  BCrypt password │  │  Email, Invoice  │  │
│  │  Auth, Contact    │  │                  │  │                  │  │
│  └────────┬──────────┘  └──────────────────┘  └──────────────────┘  │
│           │                                                         │
│  ┌────────▼──────────┐  ┌──────────────────┐  ┌──────────────────┐  │
│  │  Admin Controllers │  │  Services Layer  │  │  Config          │  │
│  │  Dashboard, Banners│  │  Business Logic  │  │  DataLoader,     │  │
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
│                        DATABASE LAYER                                │
│                                                                      │
│  ┌──────────────────────────────────────────────────────────────┐   │
│  │  H2 (Local dev) / PostgreSQL (Production)                      │   │
│  │  Tables: products, users, orders, carts, productdetail,       │   │
│  │  colors, sizes, reviews, coupons, banners, contacts,          │   │
│  │  payments, order_items, cart_items, variants, etc. (20+)      │   │
│  └──────────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────────┘
```

### Architecture Layers

1. **Presentation Layer** — Thymeleaf templates + Bootstrap UI
2. **Web Layer** — Spring MVC Controllers (20 controllers)
3. **Business Layer** — Service classes (15 services) with business logic
4. **Persistence Layer** — Spring Data JPA Repositories (20 repositories)
5. **Database Layer** — H2 (dev) / PostgreSQL (production)

---

## 📊 Entity Relationship Diagram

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

### Key Entities

| Entity | Description | Key Relationships |
|--------|-------------|-------------------|
| **User** | Customers & admins (3 roles: USER, ADMIN, SUPERADMIN) | Has Orders, Cart, Reviews |
| **Product** | Fashion items with price, discount, images, SEO | Has ProductDetails, Variants |
| **ProductDetail** | SKU-level: color + size + stock + price | Links to Color, Size, Product |
| **Color** | Reference colors (C01-C10) | Referenced by ProductDetail |
| **Size** | Reference sizes (S-XXL) | Referenced by ProductDetail |
| **Order** | Customer orders with status tracking | Has OrderItems, links to User, Coupon |
| **OrderItem** | Individual items in an order | Links to Product, Order |
| **Cart** | Shopping cart (session or user-based) | Has CartItems |
| **CartItem** | Items in cart with quantity | Links to Product |
| **Coupon** | Discount codes with rules | Has CouponRules, UsageLogs |
| **Review** | Product reviews by users | Links to Product, User |
| **Payment** | Payment transactions | Links to Order |
| **Banner** | Homepage banners | Standalone |
| **Contact** | Contact form submissions | Standalone |
| **AdminActivity** | Audit log for admin actions | Links to User |

---

## 🔄 Sequence Diagrams

### 1. User Authentication Flow

```
┌─────────┐     ┌───────────┐     ┌────────────┐     ┌──────────┐     ┌──────────┐
│ Browser │     │ AuthFilter│     │ AuthSuccess │     │ UserSvc  │     │   DB     │
│ (Client)│     │(Security) │     │  Handler   │     │          │     │          │
└────┬────┘     └─────┬─────┘     └─────┬──────┘     └────┬─────┘     └────┬─────┘
     │                │                  │                 │               │
     │  GET /login    │                  │                 │               │
     │───────────────▶│                  │                 │               │
     │  Login page    │                  │                 │               │
     │◀───────────────│                  │                 │               │
     │                │                  │                 │               │
     │ POST /login    │                  │                 │               │
     │ (email+pass)   │                  │                 │               │
     │───────────────▶│                  │                 │               │
     │                │ Authenticate     │                 │               │
     │                │─────────────────▶│                 │               │
     │                │                  │  loadUserByEmail│               │
     │                │                  │────────────────▶│               │
     │                │                  │                 │──────────────▶│
     │                │                  │                 │◀──────────────│
     │                │                  │  User found     │               │
     │                │                  │◀────────────────│               │
     │                │                  │                 │               │
     │                │                  │  BCrypt match?  │               │
     │                │                  │  Set session    │               │
     │                │                  │  (userId, email)│               │
     │                │                  │                 │               │
     │                │   Success        │  Merge cart     │               │
     │                │◀─────────────────│                 │               │
     │                │                  │                 │               │
     │  Redirect /    │                  │                 │               │
     │◀───────────────│                  │                 │               │
     │                │                  │                 │               │
```

### 2. Shopping Cart & Checkout Flow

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
     │                │                │ Validate stock  │               │                 │
     │                │                │────────────────▶│               │                 │
     │                │                │◀────────────────│               │                 │
     │ Checkout form  │                │                 │               │                 │
     │◀────────────────────────────────│                 │               │                 │
     │                │                │                 │               │                 │
     │ POST /checkout │                │                 │               │                 │
     │────────────────────────────────▶│                 │               │                 │
     │                │                │ Create Order    │               │                 │
     │                │                │────────────────▶│               │                 │
     │                │                │ Apply coupon    │               │                 │
     │                │                │ Create payment  │               │                 │
     │                │                │                 │──────────────▶│                 │
     │                │                │                 │               │  Build QR       │
     │                │                │                 │               │────────────────▶│
     │                │                │                 │               │◀────────────────│
     │                │                │  Payment URL    │               │                 │
     │                │                │◀────────────────│               │                 │
     │  Redirect to   │                │                 │               │                 │
     │  VNPay URL     │                │                 │               │                 │
     │◀────────────────────────────────│                 │               │                 │
     │                │                │                 │               │                 │
     │  (User pays on VNPay page)      │                 │               │                 │
     │─────────────────────────────────────────────────────────────────▶│                 │
     │◀──────────────────────────────────────────────────────────────────│                 │
     │                │                │                 │               │                 │
     │ GET /checkout/ │                │                 │               │                 │
     │ success?order= │                │                 │               │                 │
     │────────────────────────────────▶│                 │               │                 │
     │                │                │ Confirm order   │               │                 │
     │                │                │ Send email      │               │                 │
     │ Success page   │                │ Generate invoice│               │                 │
     │◀────────────────────────────────│                 │               │                 │
```

### 3. Order Management Flow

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
     │ Order list     │◀────────────────│                 │               │
     │◀───────────────│                │                 │               │
     │                │                │                 │               │
     │ GET /orders/5  │                │                 │               │
     │───────────────▶│                │                 │               │
     │                │ findById()     │                 │               │
     │                │────────────────▶│                 │               │
     │                │◀────────────────│                 │               │
     │ Order detail   │                │                 │               │
     │◀───────────────│                │                 │               │
     │                │                │                 │               │
     │ POST /orders/5 │                │                 │               │
     │ /cancel        │                │                 │               │
     │───────────────▶│                │                 │               │
     │                │ Cancel order   │                 │               │
     │                │────────────────▶│                 │               │
     │                │                │ Restore stock   │               │
     │                │                │ Send cancel     │               │
     │                │                │ email           │               │
     │                │                │────────────────▶│               │
     │                │◀────────────────│                 │               │
     │◀───────────────│                │                 │               │
```

### 4. Admin Product Management Flow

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
     │ Product list   │                 │               │               │
     │◀───────────────│                 │               │               │
     │                │                 │               │               │
     │ POST /admin/   │                 │               │               │
     │ products/save  │                 │               │               │
     │───────────────▶│                 │               │               │
     │                │ Create product  │               │               │
     │                │────────────────▶│               │               │
     │                │  Save product   │               │               │
     │                │                 │──────────────▶│               │
     │                │                 │               │ Log activity  │
     │                │                 │               │──────────────▶│
     │                │◀────────────────│               │               │
     │ Redirect to    │                 │               │               │
     │ product list   │                 │               │               │
     │◀───────────────│                 │               │               │
```

---

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/example/My_projectDEMO/
│   │   ├── config/                  # Application configuration
│   │   │   ├── SecurityConfig.java      # Spring Security setup
│   │   │   ├── AuthSuccessHandler.java  # Post-login handler
│   │   │   ├── GlobalControllerAdvice.java  # Global model attributes
│   │   │   ├── DataLoader.java          # Sample data initializer
│   │   │   ├── BannerDataLoader.java    # Banner seed data
│   │   │   ├── ColorSizeDataLoader.java # Color & size seed data
│   │   │   ├── ContactDataLoader.java   # Contact seed data
│   │   │   ├── PasswordConfig.java      # BCrypt password encoder
│   │   │   └── SupabaseClient.java      # Supabase REST API client
│   │   │
│   │   ├── controller/              # MVC Controllers (20 files)
│   │   │   ├── HomeController.java      # Home, search, /quanao, /tuixach
│   │   │   ├── AuthController.java      # Login, register, password reset
│   │   │   ├── ProductController.java   # Product detail, listing
│   │   │   ├── CartController.java      # Cart operations
│   │   │   ├── CheckoutController.java  # Checkout process
│   │   │   ├── OrderController.java     # Order management
│   │   │   ├── ProfileController.java   # User profile
│   │   │   ├── ReviewController.java    # Product reviews
│   │   │   ├── ContactController.java   # Contact form
│   │   │   ├── PaymentController.java   # Payment gateway
│   │   │   ├── CouponController.java    # Coupon display
│   │   │   ├── BannerController.java    # Banner display
│   │   │   ├── AboutController.java     # About page
│   │   │   ├── AdminController.java     # Admin dashboard
│   │   │   ├── AdminAuthController.java # Admin login
│   │   │   ├── AdminOrderController.java# Admin order management
│   │   │   ├── UserController.java      # Admin user management
│   │   │   ├── SuperAdminController.java# Super admin features
│   │   │   ├── ReportController.java    # Sales reports
│   │   │   └── UserReviewController.java# User review management
│   │   │
│   │   ├── model/                   # JPA Entities (24 files)
│   │   │   ├── User.java               # User account
│   │   │   ├── Role.java               # User role enum
│   │   │   ├── UserStatus.java         # User status enum
│   │   │   ├── Product.java            # Product
│   │   │   ├── ProductDetail.java      # SKU: color + size + stock
│   │   │   ├── ProductDetailID.java    # Composite key for ProductDetail
│   │   │   ├── Variant.java            # Product variant
│   │   │   ├── Color.java              # Reference color
│   │   │   ├── Size.java               # Reference size
│   │   │   ├── Cart.java               # Shopping cart
│   │   │   ├── CartItem.java           # Cart line item
│   │   │   ├── Order.java              # Order
│   │   │   ├── OrderItem.java          # Order line item
│   │   │   ├── OrderStatus.java        # Order status enum
│   │   │   ├── Payment.java            # Payment transaction
│   │   │   ├── PaymentMethod.java      # Payment method enum
│   │   │   ├── Coupon.java             # Discount coupon
│   │   │   ├── CouponRule.java         # Coupon usage rules
│   │   │   ├── CouponUsageLog.java     # Coupon usage log
│   │   │   ├── Review.java             # Product review
│   │   │   ├── Banner.java             # Homepage banner
│   │   │   ├── Contact.java            # Contact form submission
│   │   │   ├── AdminActivity.java      # Admin audit log
│   │   │   └── PasswordResetToken.java # Password reset token
│   │   │
│   │   ├── repository/              # Spring Data JPA Repositories (20 files)
│   │   ├── service/                 # Business Logic Services (15 files)
│   │   └── MyProjectDemoApplication.java  # Main entry point
│   │
│   └── resources/
│       ├── templates/               # Thymeleaf templates
│       │   ├── fragments/               # Reusable fragments (header, footer, banner)
│       │   ├── admin/                   # Admin panel templates (20+ pages)
│       │   │   └── fragments/           # Admin layout & notifications
│       │   ├── home.html, login.html, register.html, cart.html,
│       │   ├── checkout.html, profile.html, orders.html, ...
│       │   └── about.html, contact.html, coupons-user.html, ...
│       │
│       ├── static/                  # Static resources
│       │   ├── css/                     # Stylesheets
│       │   ├── js/                      # JavaScript files
│       │   └── images/                  # Image assets
│       │
│       └── application.properties   # Application configuration
│
└── test/                            # Unit tests
```

---

## 🚀 How to Run

### Prerequisites

- **Java 21** or later (JDK 24 recommended)
- **Maven 3.9+** (or use the included Maven Wrapper)
- **Git** (for cloning)

### Quick Start (Local Development)

```bash
# 1. Clone the repository
git clone https://github.com/your-username/ShopFashion.git
cd ShopFashion

# 2. Run the application (H2 database - no setup needed)
# On Windows (PowerShell):
.\mvnw spring-boot:run

# On macOS/Linux:
./mvnw spring-boot:run

# 3. Open in browser
# http://localhost:8081
```

### Sample Accounts

The application automatically creates sample data on first run:

| Role | Email | Password |
|------|-------|----------|
| 👤 **User** | `user@shopfashion.com` | `user123` |
| 👑 **Admin** | `admin@shopfashion.com` | `admin123` |
| ⭐ **SuperAdmin** | `superadmin@shopfashion.com` | `superadmin123` |

### Access Points

| Page | URL |
|------|-----|
| 🏠 Homepage | http://localhost:8081 |
| 🔐 Login | http://localhost:8081/login |
| 📝 Register | http://localhost:8081/register |
| 🛒 Cart | http://localhost:8081/cart |
| 👤 Profile | http://localhost:8081/profile |
| 📦 Orders | http://localhost:8081/orders |
| 🛠️ Admin Panel | http://localhost:8081/admin/dashboard |
| 🗄️ H2 Console | http://localhost:8081/h2-console (JDBC: `jdbc:h2:file:./data/shop`) |

### Production Deployment (Supabase)

To deploy with Supabase PostgreSQL:

1. Create a Supabase project and run `supabase-schema.sql` in the SQL Editor
2. Run `supabase-seed.sql` for sample data
3. Uncomment the PostgreSQL config in `application.properties`
4. Comment out the H2 config
5. Update the Supabase credentials
6. Rebuild and deploy

```bash
# Build the JAR
.\mvnw clean package -DskipTests

# Run with production config
java -jar target/My_projectDEMO-0.0.1-SNAPSHOT.jar
```

---

## 🌐 API Endpoints

### Public Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/` | Homepage with product listing |
| GET | `/products/{id}` | Product detail page |
| GET | `/quanao` | Fashion category page |
| GET | `/tuixach` | Bags category page |
| GET | `/about` | About us page |
| GET | `/lienhe` | Contact form |
| POST | `/lienhe` | Submit contact form |
| GET | `/login` | Login page |
| POST | `/login` | Login action |
| GET | `/register` | Registration page |
| POST | `/register` | Register action |
| GET | `/forgot-password` | Forgot password |
| GET | `/coupons/available` | Available coupons |

### Authenticated Endpoints (USER role)

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/profile` | View profile |
| POST | `/profile/update` | Update profile info |
| POST | `/profile/change-password` | Change password |
| GET | `/cart` | View cart |
| POST | `/cart/add` | Add item to cart |
| POST | `/cart/update` | Update cart item quantity |
| POST | `/cart/remove` | Remove item from cart |
| GET | `/checkout` | Checkout page |
| POST | `/checkout` | Place order |
| GET | `/orders` | Order history |
| GET | `/orders/{id}` | Order detail |
| POST | `/orders/{id}/cancel` | Cancel order |
| POST | `/reviews/submit` | Submit product review |

### Admin Endpoints (ADMIN/SUPERADMIN roles)

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/admin/dashboard` | Admin dashboard |
| GET | `/admin/products` | Product management |
| GET | `/admin/products/add` | Add product form |
| POST | `/admin/products/save` | Save product |
| GET | `/admin/orders` | Order management |
| GET | `/admin/users` | User management |
| GET | `/admin/contacts` | Contact submissions |
| GET | `/admin/banners` | Banner management |
| GET | `/admin/coupons` | Coupon management |
| GET | `/admin/reports` | Sales reports |

---

## 📸 Screenshots

> *Insert screenshots here to showcase the application*

### Homepage
<!-- ![Homepage](screenshots/homepage.png) -->

### Product Detail
<!-- ![Product Detail](screenshots/product-detail.png) -->

### Shopping Cart
<!-- ![Shopping Cart](screenshots/cart.png) -->

### Checkout
<!-- ![Checkout](screenshots/checkout.png) -->

### Admin Dashboard
<!-- ![Admin Dashboard](screenshots/admin-dashboard.png) -->

### Profile Page
<!-- ![Profile](screenshots/profile.png) -->

---

## ✨ Features

### Customer Features
- ✅ Product browsing with search & filter
- ✅ Product detail with color/size selection
- ✅ Shopping cart management
- ✅ Secure checkout with VNPay payment
- ✅ Order tracking & history
- ✅ User profile management
- ✅ Password change
- ✅ Product reviews & ratings
- ✅ Email notifications
- ✅ Coupon/discount codes
- ✅ Contact form
- ✅ Forgot password / reset password

### Admin Features
- ✅ Dashboard with statistics & charts
- ✅ Product CRUD (with images, colors, sizes)
- ✅ Order management (status updates)
- ✅ User management (roles & permissions)
- ✅ Coupon management (with rules engine)
- ✅ Banner management
- ✅ Contact form management
- ✅ Sales reports & analytics
- ✅ Activity audit log
- ✅ Excel import/export
- ✅ PDF invoice generation
- ✅ QR code payment

### Security Features
- ✅ Role-based access control (USER, ADMIN, SUPERADMIN)
- ✅ BCrypt password hashing
- ✅ Session management (concurrent session control)
- ✅ Google OAuth2 ready
- ✅ Custom authentication provider
- ✅ Admin login isolation

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 🙏 Acknowledgements

- [Spring Boot](https://spring.io/projects/spring-boot)
- [Thymeleaf](https://www.thymeleaf.org/)
- [Bootstrap](https://getbootstrap.com/)
- [Font Awesome](https://fontawesome.com/)
- [Supabase](https://supabase.com/)
- [VNPay](https://vnpay.vn/)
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
