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

The application is designed for **local development** with H2 database (PostgreSQL compatibility mode) and ready for **production deployment** on Supabase (PostgreSQL) or any cloud platform.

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
| H2 Database (PostgreSQL compatibility mode) | Local development |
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
     │                │                │               │               │
     │ GET /admin/    │                │               │               │
     │ products       │                │               │               │
     │───────────────▶│                 │                              │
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
<img width="1849" height="882" alt="image" src="https://github.com/user-attachments/assets/41892faf-4c60-44d7-aa9a-36719c8d63c8" />
<img width="1840" height="884" alt="image" src="https://github.com/user-attachments/assets/d3592a88-931c-4aac-b337-cbea1c896d83" />



### Product Detail
<img width="1849" height="881" alt="image" src="https://github.com/user-attachments/assets/59da648b-aa48-49c2-976d-b08ad09bc17f" />


### Shopping Cart
<img width="1844" height="715" alt="image" src="https://github.com/user-attachments/assets/52ac92a6-5195-40ca-9ddb-eaaad3ffa1ed" />


### Checkout
<img width="1852" height="772" alt="image" src="https://github.com/user-attachments/assets/26c7c57a-761b-40f6-8b7c-7730ae745ed4" />


### Admin Dashboard
<img width="1910" height="879" alt="image" src="https://github.com/user-attachments/assets/ce7351e7-794c-4a7b-aab7-25ab41957995" />


### Profile Page

<img width="1909" height="887" alt="Profile Page" src="https://github.com/user-attachments/assets/d369bac7-41ed-4c9a-b15c-66fc1dee04eb" />

### Banner Management

<img width="1916" height="880" alt="Banner Management" src="https://github.com/user-attachments/assets/d2c25452-d2c1-4694-9857-c207142817da" />

### Product Management

<img width="1916" height="880" alt="Product Management" src="https://github.com/user-attachments/assets/73703098-cb01-4ebe-bdee-6216c5cd102a" />

### User Management

<img width="1920" height="879" alt="User Management" src="https://github.com/user-attachments/assets/1b11e891-9b50-4296-993c-0470e5c736e7" />

### Order Management

<img width="1920" height="874" alt="Order Management" src="https://github.com/user-attachments/assets/f8bbab99-b753-4816-b90f-5a7fc1af9871" />

### Coupon Management

<img width="1918" height="878" alt="Coupon Management" src="https://github.com/user-attachments/assets/b6a3e26a-d3b0-47a4-8bec-91f89fc9ea9a" />

### Review Management

<img width="1920" height="880" alt="Review Management" src="https://github.com/user-attachments/assets/7e3205d4-7525-47bd-a880-0c7f90873e2c" />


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
