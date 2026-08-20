-- ============================================================
-- SUPABASE SCHEMA - Shop Fashion E-commerce
-- Tối ưu cho PostgreSQL / Supabase
-- ============================================================

-- ENUMS
CREATE TYPE user_role AS ENUM ('ADMIN', 'USER', 'SUPERADMIN', 'VIP');

CREATE TYPE user_status AS ENUM ('ACTIVE', 'LOCKED');

CREATE TYPE coupon_type AS ENUM ('PERCENT', 'FIXED', 'FREE_SHIPPING');

CREATE TYPE coupon_active AS ENUM ('ON', 'OFF');

CREATE TYPE coupon_rule_type AS ENUM (
    'MIN_ORDER', 'CATEGORY_ONLY', 'PRODUCT_ONLY',
    'ONE_TIME_PER_USER', 'TOTAL_USAGE_LIMIT',
    'NEW_CUSTOMER_ONLY', 'VIP_ONLY', 'FLASH_SALE_TIME'
);

CREATE TYPE payment_provider AS ENUM ('COD', 'BANKING', 'VNPAY');

CREATE TYPE payment_status AS ENUM ('WAITING', 'PENDING', 'SUCCESS', 'FAILED', 'EXPIRED', 'CANCELLED');

CREATE TYPE order_status AS ENUM ('PENDING', 'CONFIRMED', 'PROCESSING', 'SHIPPING', 'DELIVERED', 'CANCELLED', 'REFUNDED');

CREATE TYPE review_status AS ENUM ('PENDING', 'APPROVED', 'REJECTED');

-- ============================================================
-- 1. USERS
-- ============================================================
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255),
    password_hash VARCHAR(255),
    phone VARCHAR(20),
    address TEXT,
    role user_role NOT NULL DEFAULT 'USER',
    status user_status NOT NULL DEFAULT 'ACTIVE',
    email_verified BOOLEAN DEFAULT FALSE,
    failed_login_attempts INT DEFAULT 0,
    last_login_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW()
);

CREATE INDEX idx_users_email ON users (email);

CREATE INDEX idx_users_role ON users (role);

CREATE INDEX idx_users_status ON users (status);

-- ============================================================
-- 2. COLORS
-- ============================================================
CREATE TABLE color (
    id_color VARCHAR(10) PRIMARY KEY,
    color_name VARCHAR(50) NOT NULL
);

-- ============================================================
-- 3. SIZES
-- ============================================================
CREATE TABLE size (
    id_size VARCHAR(10) PRIMARY KEY,
    size_name VARCHAR(50) NOT NULL
);

-- ============================================================
-- 4. PRODUCTS
-- ============================================================
CREATE TABLE products (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    slug VARCHAR(255) UNIQUE,
    description TEXT,
    brand_id INT DEFAULT 0,
    category_id INT DEFAULT 0,
    discount DOUBLE PRECISION DEFAULT 0,
    price DOUBLE PRECISION NOT NULL DEFAULT 0,
    quantity INT DEFAULT 0,
    default_image TEXT,
    featured BOOLEAN DEFAULT FALSE,
    view_count INT DEFAULT 0,
    seo_meta_title VARCHAR(255),
    seo_meta_desc TEXT,
    status BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW()
);

CREATE INDEX idx_products_slug ON products (slug);

CREATE INDEX idx_products_category ON products (category_id);

CREATE INDEX idx_products_brand ON products (brand_id);

CREATE INDEX idx_products_featured ON products (featured)
WHERE
    featured = TRUE;

CREATE INDEX idx_products_status ON products (status)
WHERE
    status = TRUE;

CREATE INDEX idx_products_created_at ON products (created_at DESC);

-- ============================================================
-- 5. PRODUCT DETAILS (Color-Size-Stock)
-- ============================================================
CREATE TABLE productdetail (
    product_id INT NOT NULL REFERENCES products (id) ON DELETE CASCADE,
    id_color VARCHAR(10) NOT NULL REFERENCES color (id_color),
    id_size VARCHAR(10) NOT NULL REFERENCES size (id_size),
    id_stock INT NOT NULL DEFAULT 0,
    price_detail DOUBLE PRECISION DEFAULT 0,
    PRIMARY KEY (product_id, id_color, id_size)
);

CREATE INDEX idx_productdetail_product ON productdetail (product_id);

CREATE INDEX idx_productdetail_color ON productdetail (id_color);

CREATE INDEX idx_productdetail_size ON productdetail (id_size);

-- ============================================================
-- 6. VARIANTS
-- ============================================================
CREATE TABLE variants (
    id BIGSERIAL PRIMARY KEY,
    product_id INT NOT NULL REFERENCES products (id) ON DELETE CASCADE,
    variant_name VARCHAR(255),
    price DOUBLE PRECISION,
    stock INT,
    active BOOLEAN DEFAULT TRUE
);

CREATE INDEX idx_variants_product ON variants (product_id);

-- ============================================================
-- 7. CARTS
-- ============================================================
CREATE TABLE carts (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT REFERENCES users (id) ON DELETE SET NULL,
    session_id VARCHAR(255),
    created_at DATE DEFAULT CURRENT_DATE
);

CREATE INDEX idx_carts_user ON carts (user_id);

CREATE INDEX idx_carts_session ON carts (session_id);

-- ============================================================
-- 8. CART ITEMS
-- ============================================================
CREATE TABLE cart_items (
    id BIGSERIAL PRIMARY KEY,
    cart_id BIGINT NOT NULL REFERENCES carts (id) ON DELETE CASCADE,
    product_id INT NOT NULL REFERENCES products (id) ON DELETE CASCADE,
    variant_id BIGINT REFERENCES variants (id) ON DELETE SET NULL,
    variant_color VARCHAR(10),
    variant_size VARCHAR(10),
    color_name VARCHAR(50),
    size_name VARCHAR(50),
    quantity INT NOT NULL DEFAULT 1,
    price_at_add DOUBLE PRECISION NOT NULL
);

CREATE INDEX idx_cart_items_cart ON cart_items (cart_id);

CREATE INDEX idx_cart_items_product ON cart_items (product_id);

-- ============================================================
-- 9. COUPONS
-- ============================================================
CREATE TABLE coupons (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(255) UNIQUE NOT NULL,
    type coupon_type,
    value DOUBLE PRECISION,
    min_order_amount DOUBLE PRECISION,
    usage_limit INT DEFAULT 0,
    used_count INT DEFAULT 0,
    starts_at TIMESTAMPTZ,
    ends_at TIMESTAMPTZ,
    active coupon_active DEFAULT 'ON',
    description TEXT
);

CREATE INDEX idx_coupons_code ON coupons (code);

CREATE INDEX idx_coupons_active ON coupons (active)
WHERE
    active = 'ON';

-- ============================================================
-- 10. COUPON RULES
-- ============================================================
CREATE TABLE coupon_rules (
    id BIGSERIAL PRIMARY KEY,
    coupon_id BIGINT NOT NULL REFERENCES coupons (id) ON DELETE CASCADE,
    rule_type coupon_rule_type NOT NULL,
    numeric_value DOUBLE PRECISION,
    category_id INT,
    product_id INT,
    boolean_value BOOLEAN,
    start_time TIMESTAMPTZ,
    end_time TIMESTAMPTZ
);

CREATE INDEX idx_coupon_rules_coupon ON coupon_rules (coupon_id);

-- ============================================================
-- 11. ORDERS
-- ============================================================
CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    order_number VARCHAR(50) UNIQUE,
    user_id BIGINT REFERENCES users (id) ON DELETE SET NULL,
    payment_session_id BIGINT,
    customer_name VARCHAR(100),
    customer_email VARCHAR(100),
    customer_phone VARCHAR(20),
    total_amount DOUBLE PRECISION,
    shipping_fee DOUBLE PRECISION DEFAULT 0,
    discount_amount DOUBLE PRECISION DEFAULT 0,
    payment_method payment_provider,
    order_status order_status NOT NULL DEFAULT 'PENDING',
    shipping_address TEXT,
    coupon_id BIGINT REFERENCES coupons (id) ON DELETE SET NULL,
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW()
);

CREATE INDEX idx_orders_user ON orders (user_id);

CREATE INDEX idx_orders_status ON orders (order_status);

CREATE INDEX idx_orders_number ON orders (order_number);

CREATE INDEX idx_orders_created ON orders (created_at DESC);

CREATE INDEX idx_orders_not_deleted ON orders (is_deleted)
WHERE
    is_deleted = FALSE;

-- ============================================================
-- 12. ORDER ITEMS
-- ============================================================
CREATE TABLE order_items (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT NOT NULL REFERENCES orders (id) ON DELETE CASCADE,
    product_id INT NOT NULL REFERENCES products (id) ON DELETE CASCADE,
    variant_id BIGINT REFERENCES variants (id) ON DELETE SET NULL,
    variant_color VARCHAR(50),
    variant_size VARCHAR(50),
    quantity INT NOT NULL,
    unit_price DOUBLE PRECISION NOT NULL,
    subtotal DOUBLE PRECISION NOT NULL
);

CREATE INDEX idx_order_items_order ON order_items (order_id);

CREATE INDEX idx_order_items_product ON order_items (product_id);

-- ============================================================
-- 13. PAYMENTS
-- ============================================================
CREATE TABLE payments (
    id BIGSERIAL PRIMARY KEY,
    session_id VARCHAR(100) UNIQUE,
    order_id BIGINT REFERENCES orders (id) ON DELETE SET NULL,
    provider payment_provider NOT NULL,
    status payment_status NOT NULL DEFAULT 'WAITING',
    amount DOUBLE PRECISION NOT NULL,
    provider_txn_id VARCHAR(255),
    customer_name VARCHAR(100),
    customer_email VARCHAR(100),
    customer_phone VARCHAR(20),
    shipping_address TEXT,
    user_id BIGINT REFERENCES users (id) ON DELETE SET NULL,
    expired_at TIMESTAMPTZ,
    metadata TEXT,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW()
);

CREATE INDEX idx_payments_session ON payments (session_id);

CREATE INDEX idx_payments_order ON payments (order_id);

CREATE INDEX idx_payments_status ON payments (status);

CREATE INDEX idx_payments_provider_txn ON payments (provider_txn_id);

-- ============================================================
-- 14. REVIEWS
-- ============================================================
CREATE TABLE reviews (
    id BIGSERIAL PRIMARY KEY,
    product_id INT NOT NULL REFERENCES products (id) ON DELETE CASCADE,
    user_id BIGINT NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    order_id BIGINT REFERENCES orders (id) ON DELETE SET NULL,
    rating INT NOT NULL CHECK (
        rating >= 1
        AND rating <= 5
    ),
    comment TEXT,
    review_images TEXT,
    is_verified_purchase BOOLEAN DEFAULT FALSE,
    status review_status NOT NULL DEFAULT 'PENDING',
    admin_reply TEXT,
    helpful_count INT DEFAULT 0,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW()
);

CREATE INDEX idx_reviews_product ON reviews (product_id);

CREATE INDEX idx_reviews_user ON reviews (user_id);

CREATE INDEX idx_reviews_status ON reviews (status);

CREATE INDEX idx_reviews_rating ON reviews (rating);

-- ============================================================
-- 15. CONTACTS
-- ============================================================
CREATE TABLE contacts (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255),
    email VARCHAR(255),
    message TEXT
);

-- ============================================================
-- 16. BANNERS
-- ============================================================
CREATE TABLE banner (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255),
    subtitle VARCHAR(255),
    image_url TEXT
);

-- ============================================================
-- 17. MESSAGES (Chat)
-- ============================================================
CREATE TABLE messages (
    id BIGSERIAL PRIMARY KEY,
    sender_id BIGINT REFERENCES users (id) ON DELETE SET NULL,
    content TEXT NOT NULL,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW()
);

CREATE INDEX idx_messages_sender ON messages (sender_id);

CREATE INDEX idx_messages_created ON messages (created_at DESC);

-- ============================================================
-- 18. ADMIN ACTIVITIES
-- ============================================================
CREATE TABLE admin_activities (
    id BIGSERIAL PRIMARY KEY,
    admin_id BIGINT NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    action VARCHAR(50) NOT NULL,
    entity_type VARCHAR(100) NOT NULL,
    entity_id BIGINT,
    description VARCHAR(500),
    ip_address VARCHAR(50),
    status VARCHAR(20) DEFAULT 'SUCCESS',
    created_at TIMESTAMPTZ DEFAULT NOW()
);

CREATE INDEX idx_admin_activities_admin ON admin_activities (admin_id);

CREATE INDEX idx_admin_activities_entity ON admin_activities (entity_type, entity_id);

CREATE INDEX idx_admin_activities_created ON admin_activities (created_at DESC);

-- ============================================================
-- 19. PASSWORD RESET TOKENS
-- ============================================================
CREATE TABLE password_reset_tokens (
    id BIGSERIAL PRIMARY KEY,
    token VARCHAR(255) UNIQUE NOT NULL,
    email VARCHAR(255) NOT NULL,
    expiry_date TIMESTAMPTZ NOT NULL,
    used BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMPTZ DEFAULT NOW()
);

CREATE INDEX idx_reset_tokens_token ON password_reset_tokens (token);

CREATE INDEX idx_reset_tokens_email ON password_reset_tokens (email);

-- ============================================================
-- 20. COUPON USAGE LOG
-- ============================================================
CREATE TABLE coupon_usage_log (
    id BIGSERIAL PRIMARY KEY,
    coupon_id BIGINT NOT NULL REFERENCES coupons (id) ON DELETE CASCADE,
    user_id BIGINT NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    order_id BIGINT NOT NULL REFERENCES orders (id) ON DELETE CASCADE,
    used_at TIMESTAMPTZ DEFAULT NOW(),
    discount_amount DOUBLE PRECISION NOT NULL
);

CREATE INDEX idx_coupon_usage_coupon ON coupon_usage_log (coupon_id);

CREATE INDEX idx_coupon_usage_user ON coupon_usage_log (user_id);

CREATE INDEX idx_coupon_usage_order ON coupon_usage_log (order_id);

-- ============================================================
-- SUPABASE ROW LEVEL SECURITY (RLS)
-- ============================================================

-- Kích hoạt RLS trên tất cả bảng
ALTER TABLE users ENABLE ROW LEVEL SECURITY;

ALTER TABLE products ENABLE ROW LEVEL SECURITY;

ALTER TABLE productdetail ENABLE ROW LEVEL SECURITY;

ALTER TABLE color ENABLE ROW LEVEL SECURITY;

ALTER TABLE size ENABLE ROW LEVEL SECURITY;

ALTER TABLE variants ENABLE ROW LEVEL SECURITY;

ALTER TABLE carts ENABLE ROW LEVEL SECURITY;

ALTER TABLE cart_items ENABLE ROW LEVEL SECURITY;

ALTER TABLE orders ENABLE ROW LEVEL SECURITY;

ALTER TABLE order_items ENABLE ROW LEVEL SECURITY;

ALTER TABLE payments ENABLE ROW LEVEL SECURITY;

ALTER TABLE reviews ENABLE ROW LEVEL SECURITY;

ALTER TABLE contacts ENABLE ROW LEVEL SECURITY;

ALTER TABLE banner ENABLE ROW LEVEL SECURITY;

ALTER TABLE messages ENABLE ROW LEVEL SECURITY;

ALTER TABLE admin_activities ENABLE ROW LEVEL SECURITY;

ALTER TABLE coupons ENABLE ROW LEVEL SECURITY;

ALTER TABLE coupon_rules ENABLE ROW LEVEL SECURITY;

ALTER TABLE coupon_usage_log ENABLE ROW LEVEL SECURITY;

ALTER TABLE password_reset_tokens ENABLE ROW LEVEL SECURITY;

-- Policy: Public read cho sản phẩm đang bán
CREATE POLICY "Products are publicly viewable" ON products FOR
SELECT USING (status = TRUE);

-- Policy: Public read cho color, size, banner, productdetail
CREATE POLICY "Colors are publicly viewable" ON color FOR
SELECT USING (TRUE);

CREATE POLICY "Sizes are publicly viewable" ON size FOR
SELECT USING (TRUE);

CREATE POLICY "Banners are publicly viewable" ON banner FOR
SELECT USING (TRUE);

CREATE POLICY "ProductDetails are publicly viewable" ON productdetail FOR
SELECT USING (TRUE);

CREATE POLICY "Variants are publicly viewable" ON variants FOR
SELECT USING (active = TRUE);

-- Policy: Người dùng chỉ xem được thông tin của chính mình
CREATE POLICY "Users can view own profile" ON users FOR
SELECT USING (auth.uid () = id);

-- Policy: Giỏ hàng - chỉ user sở hữu
CREATE POLICY "Carts are user-specific" ON carts FOR ALL USING (auth.uid () = user_id);

CREATE POLICY "CartItems are user-specific" ON cart_items FOR ALL USING (
    cart_id IN (
        SELECT id
        FROM carts
        WHERE
            user_id = auth.uid ()
    )
);

-- Policy: Orders - chỉ user sở hữu
CREATE POLICY "Orders are user-specific" ON orders FOR
SELECT USING (auth.uid () = user_id);

-- Policy: Reviews - public read, chỉ user viết mới sửa/xóa
CREATE POLICY "Reviews are publicly viewable" ON reviews FOR
SELECT USING (status = 'APPROVED');

-- ============================================================
-- FUNCTIONS & TRIGGERS
-- ============================================================

-- Tự động cập nhật updated_at
CREATE OR REPLACE FUNCTION update_updated_at()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = NOW();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER update_users_updated_at
    BEFORE UPDATE ON users
    FOR EACH ROW EXECUTE FUNCTION update_updated_at();

CREATE TRIGGER update_products_updated_at
    BEFORE UPDATE ON products
    FOR EACH ROW EXECUTE FUNCTION update_updated_at();

CREATE TRIGGER update_orders_updated_at
    BEFORE UPDATE ON orders
    FOR EACH ROW EXECUTE FUNCTION update_updated_at();

CREATE TRIGGER update_reviews_updated_at
    BEFORE UPDATE ON reviews
    FOR EACH ROW EXECUTE FUNCTION update_updated_at();

CREATE TRIGGER update_payments_updated_at
    BEFORE UPDATE ON payments
    FOR EACH ROW EXECUTE FUNCTION update_updated_at();

-- ============================================================
-- COMMENTS
-- ============================================================
COMMENT ON
TABLE products IS 'Bảng sản phẩm chính của shop thời trang';

COMMENT ON
TABLE productdetail IS 'Chi tiết sản phẩm theo màu sắc và kích thước';

COMMENT ON
TABLE orders IS 'Đơn hàng - lưu thông tin khách hàng và trạng thái';

COMMENT ON
TABLE payments IS 'Giao dịch thanh toán - hỗ trợ COD, Banking, VNPay';

COMMENT ON TABLE reviews IS 'Đánh giá sản phẩm từ người mua';

COMMENT ON TABLE coupons IS 'Mã giảm giá / khuyến mãi';

COMMENT ON TABLE admin_activities IS 'Nhật ký hoạt động của admin';