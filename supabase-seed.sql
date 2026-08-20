-- ============================================================
-- SEED DATA - Shop Fashion E-commerce
-- Sample data file for Supabase
-- Run after executing supabase-schema.sql
-- ============================================================

-- ============================================================
-- 1. COLORS
-- ============================================================
INSERT INTO
    color (id_color, color_name)
VALUES ('C01', 'Black'),
    ('C02', 'White'),
    ('C03', 'Navy Blue'),
    ('C04', 'Gray'),
    ('C05', 'Beige'),
    ('C06', 'Red'),
    ('C07', 'Denim Blue'),
    ('C08', 'Pink'),
    ('C09', 'Green'),
    ('C10', 'Yellow');

-- ============================================================
-- 2. SIZES
-- ============================================================
INSERT INTO
    size (id_size, size_name)
VALUES ('S', 'Small'),
    ('M', 'Medium'),
    ('L', 'Large'),
    ('XL', 'Extra Large'),
    ('XXL', 'Double XL');

-- ============================================================
-- 3. USERS (BCrypt hashed passwords)
-- ============================================================
INSERT INTO
    users (
        full_name,
        email,
        password,
        password_hash,
        phone,
        address,
        role,
        status,
        email_verified,
        created_at,
        updated_at
    )
VALUES (
        'Administrator',
        'admin@shopfashion.com',
        '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36PQm4sEPhMNPfFhpYN76u',
        '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36PQm4sEPhMNPfFhpYN76u',
        '0123456789',
        'Hanoi, Vietnam',
        'ADMIN',
        'ACTIVE',
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Super Administrator',
        'superadmin@shopfashion.com',
        '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36PQm4sEPhMNPfFhpYN76u',
        '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36PQm4sEPhMNPfFhpYN76u',
        '0987654321',
        'Ho Chi Minh City, Vietnam',
        'SUPERADMIN',
        'ACTIVE',
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Nguyen Van User',
        'user@shopfashion.com',
        '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36PQm4sEPhMNPfFhpYN76u',
        '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36PQm4sEPhMNPfFhpYN76u',
        '0555666777',
        'Da Nang, Vietnam',
        'USER',
        'ACTIVE',
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Tran Thi Binh',
        'tranthib@yahoo.com',
        '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36PQm4sEPhMNPfFhpYN76u',
        '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36PQm4sEPhMNPfFhpYN76u',
        '0912345678',
        'Ho Chi Minh City, Vietnam',
        'USER',
        'ACTIVE',
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Le Hoang Cuong',
        'lehoangcuong@outlook.com',
        '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36PQm4sEPhMNPfFhpYN76u',
        '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36PQm4sEPhMNPfFhpYN76u',
        '0978123456',
        'Hanoi, Vietnam',
        'USER',
        'ACTIVE',
        FALSE,
        NOW(),
        NOW()
    );

-- ============================================================
-- 4. PRODUCTS (46 fashion products)
-- ============================================================
INSERT INTO
    products (
        name,
        slug,
        description,
        brand_id,
        category_id,
        discount,
        price,
        quantity,
        default_image,
        featured,
        view_count,
        status,
        created_at,
        updated_at
    )
VALUES (
        'Men Basic Cotton T-Shirt',
        'men-basic-cotton-tshirt',
        '100% cotton men t-shirt, breathable, regular fit for all body types',
        1,
        1,
        10,
        79000,
        100,
        'https://i.postimg.cc/nV12wqGR/images.jpg',
        TRUE,
        250,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Women Oversized T-Shirt',
        'women-oversized-tshirt',
        'Korean style oversized t-shirt for women, soft fabric',
        2,
        1,
        15,
        89000,
        85,
        'https://i.postimg.cc/RhPcCQPv/images-1.jpg',
        TRUE,
        320,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Men Polo Neck Shirt',
        'men-polo-neck-shirt',
        'Elegant men polo collar shirt, pique cotton material',
        1,
        1,
        8,
        119000,
        70,
        'https://i.postimg.cc/prdFS5P4/tai-xuong-1.jpg',
        TRUE,
        180,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Unisex Graphic T-Shirt',
        'unisex-graphic-tshirt',
        'Unique graphic print t-shirt, streetwear style',
        3,
        1,
        12,
        95000,
        90,
        'https://i.postimg.cc/sXjQBGGx/tai-xuong-2.jpg',
        TRUE,
        420,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Women Basic Plain T-Shirt',
        'women-basic-plain-tshirt',
        'Basic plain t-shirt for women, multiple colors available',
        2,
        1,
        5,
        69000,
        120,
        'https://i.postimg.cc/W1cnH7dm/Anh5.jpg',
        FALSE,
        210,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Men Round Neck T-Shirt',
        'men-round-neck-tshirt',
        'Simple design men round neck t-shirt',
        1,
        1,
        10,
        75000,
        95,
        'https://i.postimg.cc/52W3RmXS/Anh6.jpg',
        TRUE,
        290,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Men Khaki Shorts',
        'men-khaki-shorts',
        'Breathable men khaki shorts for summer',
        1,
        7,
        0,
        129000,
        75,
        'https://i.postimg.cc/0yGfRJSD/Anh14.jpg',
        FALSE,
        160,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Women Denim Shorts',
        'women-denim-shorts',
        'Ripped hem women denim shorts, stylish',
        2,
        7,
        10,
        139000,
        60,
        'https://i.postimg.cc/y8hP4SR0/Anh16.jpg',
        TRUE,
        280,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Sports Shorts',
        'sports-shorts',
        'Breathable sports shorts',
        5,
        7,
        15,
        89000,
        110,
        'https://i.postimg.cc/P5b4s8Dz/Anh17.jpg',
        TRUE,
        340,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Linen Blend Shorts',
        'linen-blend-shorts',
        'Cool and elegant linen blend shorts',
        2,
        7,
        12,
        99000,
        80,
        'https://i.postimg.cc/G2XBv3vQ/tai-xuong-3.jpg',
        FALSE,
        190,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Men Straight Jean',
        'men-straight-jean',
        'Stretch straight fit men jeans',
        1,
        2,
        10,
        179000,
        65,
        'https://i.postimg.cc/1XTfYWCV/tai-xuong-4.jpg',
        TRUE,
        200,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Women Skinny Jeans',
        'women-skinny-jeans',
        'Body-hugging women skinny jeans',
        2,
        2,
        15,
        169000,
        70,
        'https://i.postimg.cc/SQt2ssSQ/tai-xuong-5.jpg',
        TRUE,
        310,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Men Jogger Pants',
        'men-jogger-pants',
        'Sports men jogger pants with cuffed hem',
        5,
        10,
        8,
        149000,
        85,
        'https://i.postimg.cc/x1GRDbm4/Anh25.jpg',
        TRUE,
        270,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Gym Leggings',
        'gym-leggings',
        '4-way stretch women gym leggings',
        5,
        10,
        12,
        119000,
        95,
        'https://i.postimg.cc/kgNc3tSZ/Anh26.jpg',
        TRUE,
        380,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Office Khaki Pants',
        'office-khaki-pants',
        'Slim fit men office khaki pants',
        4,
        2,
        5,
        189000,
        60,
        'https://i.postimg.cc/VkFV9hKv/Anh19.jpg',
        FALSE,
        220,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'White Oxford Shirt',
        'white-oxford-shirt',
        'Premium men white Oxford shirt',
        4,
        3,
        5,
        179000,
        50,
        'https://i.postimg.cc/15k8GjVL/tai-xuong-7.jpg',
        TRUE,
        240,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Striped Dress Shirt',
        'striped-dress-shirt',
        'Elegant men striped dress shirt',
        4,
        3,
        10,
        169000,
        55,
        'https://i.postimg.cc/g0DrPctW/tai-xuong-8.jpg',
        FALSE,
        180,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Women Office Blouse',
        'women-office-blouse',
        'Elegant women office blouse',
        2,
        3,
        12,
        159000,
        65,
        'https://i.postimg.cc/tg2RMS7R/tai-xuong-10.jpg',
        TRUE,
        260,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Cuban Print Shirt',
        'cuban-print-shirt',
        'Resort style Cuban print shirt',
        4,
        3,
        8,
        189000,
        45,
        'https://i.postimg.cc/6phmVPMG/Anh23.jpg',
        TRUE,
        200,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Midi Flared Skirt',
        'midi-flared-skirt',
        'Princess style midi flared skirt',
        2,
        4,
        15,
        159000,
        40,
        'https://i.postimg.cc/FzJ91hp1/tai-xuong-12.jpg',
        TRUE,
        300,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Floral Maxi Dress',
        'floral-maxi-dress',
        'Long floral print maxi dress',
        2,
        4,
        20,
        169000,
        35,
        'https://i.postimg.cc/V6vsQqbq/tai-xuong-11.jpg',
        TRUE,
        350,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Black Office Dress',
        'black-office-dress',
        'Elegant black office dress',
        2,
        4,
        10,
        179000,
        30,
        'https://i.postimg.cc/fW3XYXgS/tai-xuong-13.jpg',
        TRUE,
        280,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Short Flared Skirt',
        'short-flared-skirt',
        'Youthful short flared skirt',
        2,
        8,
        15,
        119000,
        70,
        'https://i.postimg.cc/CxCNTf8N/Anh18.jpg',
        TRUE,
        310,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Pencil Skirt',
        'pencil-skirt',
        'Office pencil skirt',
        2,
        8,
        10,
        139000,
        60,
        'https://i.postimg.cc/jSYXFhDN/Anh2.jpg',
        FALSE,
        230,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Men Denim Jacket',
        'men-denim-jacket',
        'Stylish men denim jacket',
        1,
        5,
        10,
        199000,
        40,
        'https://i.postimg.cc/BnC1JCtk/tai-xuong-15.jpg',
        TRUE,
        270,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Lightweight Rain Jacket',
        'lightweight-rain-jacket',
        'Lightweight UV protection rain jacket',
        5,
        5,
        8,
        129000,
        80,
        'https://i.postimg.cc/K8hNH51n/About.jpg',
        FALSE,
        190,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Zip Hoodie',
        'zip-hoodie',
        'Warm zip-up hoodie',
        3,
        5,
        12,
        189000,
        50,
        'https://i.postimg.cc/s2L4WNNQ/tai-xuong.jpg',
        TRUE,
        320,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Khaki Jacket',
        'khaki-jacket',
        'Elegant khaki jacket',
        1,
        5,
        10,
        179000,
        45,
        'https://i.postimg.cc/YCxsNPdW/Anh27.jpg',
        TRUE,
        250,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Women Sports Set',
        'women-sports-set',
        'Active women sports set',
        5,
        6,
        10,
        169000,
        55,
        'https://i.postimg.cc/cLGmbcvf/Anh1.jpg',
        TRUE,
        280,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Loungewear Set',
        'loungewear-set',
        'Comfortable cotton loungewear set',
        6,
        6,
        12,
        139000,
        70,
        'https://i.postimg.cc/qvcLVCKK/Anh12.jpg',
        FALSE,
        200,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Women Bikini Set',
        'women-bikini-set',
        'Two-piece women bikini set',
        6,
        6,
        15,
        159000,
        45,
        'https://i.postimg.cc/4x1Sv0Wm/Anh3.jpg',
        TRUE,
        290,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Office Suit Set',
        'office-suit-set',
        'Elegant women office suit set',
        2,
        6,
        15,
        199000,
        35,
        'https://i.postimg.cc/t4G5Mzsz/Anh11.jpg',
        TRUE,
        250,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Silk Pajama Set',
        'silk-pajama-set',
        'Soft silk pajama set',
        6,
        11,
        12,
        149000,
        60,
        'https://i.postimg.cc/kgNc3tSk/Anh29.jpg',
        TRUE,
        240,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Cotton Sleepwear',
        'cotton-sleepwear',
        'Comfortable cotton sleepwear',
        6,
        11,
        10,
        119000,
        75,
        'https://i.postimg.cc/SxLrFz9B/Anh30.jpg',
        FALSE,
        210,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Sexy Nightwear',
        'sexy-nightwear',
        'Seductive women nightwear',
        6,
        11,
        15,
        139000,
        50,
        'https://i.postimg.cc/sgCcNJMY/Anh4.jpg',
        TRUE,
        270,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Round Neck Sweater',
        'round-neck-sweater',
        'Warm round neck sweater',
        4,
        9,
        12,
        169000,
        50,
        'https://i.postimg.cc/K87NSgTQ/Anh21.jpg',
        TRUE,
        230,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Long Cardigan',
        'long-cardigan',
        'Elegant long cardigan',
        2,
        9,
        10,
        179000,
        45,
        'https://i.postimg.cc/jS6X0JfZ/Anh22.jpg',
        TRUE,
        250,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Turtleneck Sweater',
        'turtleneck-sweater',
        'Warm turtleneck sweater',
        4,
        9,
        15,
        159000,
        55,
        'https://i.postimg.cc/7Z1V8TzQ/Anh24.jpg',
        FALSE,
        195,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Anime Print T-Shirt',
        'anime-print-tshirt',
        'Anime printed t-shirt',
        3,
        12,
        8,
        99000,
        100,
        'https://i.postimg.cc/DwcMQNxZ/Anh10.jpg',
        FALSE,
        320,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Sports Polo Shirt',
        'sports-polo-shirt',
        'Breathable sports polo shirt',
        5,
        1,
        10,
        109000,
        85,
        'https://i.postimg.cc/9QBnPkLz/Anh15.jpg',
        TRUE,
        260,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Slit Denim Skirt',
        'slit-denim-skirt',
        'Slit denim skirt',
        3,
        8,
        8,
        129000,
        55,
        'https://i.postimg.cc/fR7Kn0dC/Anh20.jpg',
        TRUE,
        240,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Track Pants',
        'track-pants',
        'Sports track pants',
        5,
        10,
        8,
        139000,
        70,
        'https://i.postimg.cc/nhKkbQmN/Anh28.jpg',
        FALSE,
        220,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Short Denim Dress',
        'short-denim-dress',
        'Active short denim dress',
        3,
        4,
        8,
        149000,
        50,
        'https://i.postimg.cc/2jPWG6Pc/tai-xuong-14.jpg',
        FALSE,
        200,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Bomber Jacket',
        'bomber-jacket',
        'Streetwear bomber jacket',
        3,
        5,
        15,
        199000,
        40,
        'https://i.postimg.cc/258LyBZ6/tai-xuong-16.jpg',
        TRUE,
        290,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Ripped Knee Jeans',
        'ripped-knee-jeans',
        'Stylish ripped knee jeans',
        1,
        2,
        12,
        179000,
        55,
        'https://i.postimg.cc/28bqBDyQ/tai-xuong-6.jpg',
        TRUE,
        270,
        TRUE,
        NOW(),
        NOW()
    ),
    (
        'Linen Shirt',
        'linen-shirt',
        'Summer linen shirt',
        4,
        3,
        8,
        189000,
        50,
        'https://i.postimg.cc/j5S2qVBJ/tai-xuong-9.jpg',
        TRUE,
        210,
        TRUE,
        NOW(),
        NOW()
    );

-- ============================================================
-- 5. PRODUCT DETAILS (Color-Size-Stock)
-- ============================================================
-- Product 1: Men Basic Cotton T-Shirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (1, 'C01', 'M', 25, 0),
    (1, 'C01', 'L', 20, 10000),
    (1, 'C01', 'XL', 15, 20000),
    (1, 'C02', 'M', 30, 0),
    (1, 'C02', 'L', 25, 10000),
    (1, 'C02', 'XL', 20, 20000);

-- Product 2: Women Oversized T-Shirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (2, 'C08', 'S', 15, 0),
    (2, 'C08', 'M', 20, 5000),
    (2, 'C08', 'L', 25, 15000),
    (2, 'C02', 'S', 15, 0),
    (2, 'C02', 'M', 20, 5000),
    (2, 'C02', 'L', 20, 15000);

-- Product 3: Men Polo Neck Shirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (3, 'C03', 'M', 15, 0),
    (3, 'C03', 'L', 20, 10000),
    (3, 'C03', 'XL', 15, 20000),
    (3, 'C01', 'M', 15, 0),
    (3, 'C01', 'L', 18, 10000),
    (3, 'C01', 'XL', 12, 20000);

-- Product 4: Unisex Graphic T-Shirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (4, 'C01', 'M', 30, 0),
    (4, 'C01', 'L', 30, 5000),
    (4, 'C01', 'XL', 25, 15000),
    (4, 'C02', 'M', 30, 0),
    (4, 'C02', 'L', 25, 5000),
    (4, 'C02', 'XL', 20, 15000);

-- Product 5: Women Basic Plain T-Shirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (5, 'C08', 'S', 25, 0),
    (5, 'C08', 'M', 30, 5000),
    (5, 'C08', 'L', 25, 10000),
    (5, 'C10', 'S', 25, 0),
    (5, 'C10', 'M', 40, 5000),
    (5, 'C10', 'L', 30, 10000);

-- Product 6: Men Round Neck T-Shirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (6, 'C04', 'M', 25, 0),
    (6, 'C04', 'L', 25, 10000),
    (6, 'C04', 'XL', 20, 20000),
    (6, 'C01', 'M', 25, 0),
    (6, 'C01', 'L', 20, 10000),
    (6, 'C01', 'XL', 15, 20000);

-- Product 7: Men Khaki Shorts
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (7, 'C05', 'M', 25, 0),
    (7, 'C05', 'L', 25, 10000),
    (7, 'C05', 'XL', 20, 20000),
    (7, 'C04', 'M', 25, 0),
    (7, 'C04', 'L', 20, 10000),
    (7, 'C04', 'XL', 15, 20000);

-- Product 8: Women Denim Shorts
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (8, 'C07', 'S', 20, 0),
    (8, 'C07', 'M', 20, 10000),
    (8, 'C07', 'L', 20, 20000),
    (8, 'C07', 'XL', 15, 30000);

-- Product 9: Sports Shorts
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (9, 'C01', 'M', 30, 0),
    (9, 'C01', 'L', 30, 10000),
    (9, 'C01', 'XL', 25, 20000),
    (9, 'C03', 'M', 25, 0),
    (9, 'C03', 'L', 25, 10000),
    (9, 'C03', 'XL', 20, 20000);

-- Product 10: Linen Blend Shorts
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (10, 'C05', 'M', 25, 0),
    (10, 'C05', 'L', 25, 10000),
    (10, 'C05', 'XL', 20, 20000),
    (10, 'C02', 'M', 15, 0),
    (10, 'C02', 'L', 15, 10000),
    (10, 'C02', 'XL', 10, 20000);

-- Product 11: Men Straight Jean
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (11, 'C07', 'M', 20, 0),
    (11, 'C07', 'L', 25, 10000),
    (11, 'C07', 'XL', 15, 20000),
    (11, 'C01', 'M', 20, 0),
    (11, 'C01', 'L', 15, 10000),
    (11, 'C01', 'XL', 10, 20000);

-- Product 12: Women Skinny Jeans
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (12, 'C07', 'S', 20, 0),
    (12, 'C07', 'M', 25, 10000),
    (12, 'C07', 'L', 20, 20000),
    (12, 'C01', 'S', 15, 0),
    (12, 'C01', 'M', 10, 10000),
    (12, 'C01', 'L', 10, 20000);

-- Product 13: Men Jogger Pants
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (13, 'C01', 'M', 25, 0),
    (13, 'C01', 'L', 30, 10000),
    (13, 'C01', 'XL', 20, 20000),
    (13, 'C04', 'M', 15, 0),
    (13, 'C04', 'L', 15, 10000),
    (13, 'C04', 'XL', 10, 20000);

-- Product 14: Gym Leggings
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (14, 'C01', 'S', 25, 0),
    (14, 'C01', 'M', 30, 5000),
    (14, 'C01', 'L', 20, 10000),
    (14, 'C08', 'S', 20, 0),
    (14, 'C08', 'M', 20, 5000),
    (14, 'C08', 'L', 15, 10000);

-- Product 15: Office Khaki Pants
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (15, 'C05', 'M', 20, 0),
    (15, 'C05', 'L', 20, 10000),
    (15, 'C05', 'XL', 15, 20000),
    (15, 'C04', 'M', 10, 0),
    (15, 'C04', 'L', 10, 10000),
    (15, 'C04', 'XL', 8, 20000);

-- Product 16: White Oxford Shirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (16, 'C02', 'M', 15, 0),
    (16, 'C02', 'L', 20, 10000),
    (16, 'C02', 'XL', 15, 20000),
    (16, 'C02', 'XXL', 10, 30000);

-- Product 17: Striped Dress Shirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (17, 'C03', 'M', 15, 0),
    (17, 'C03', 'L', 20, 10000),
    (17, 'C03', 'XL', 12, 20000),
    (17, 'C02', 'M', 10, 0),
    (17, 'C02', 'L', 10, 10000),
    (17, 'C02', 'XL', 8, 20000);

-- Product 18: Women Office Blouse
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (18, 'C02', 'S', 20, 0),
    (18, 'C02', 'M', 25, 5000),
    (18, 'C02', 'L', 20, 10000),
    (18, 'C08', 'S', 10, 0),
    (18, 'C08', 'M', 10, 5000),
    (18, 'C08', 'L', 8, 10000);

-- Product 19: Cuban Print Shirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (19, 'C10', 'M', 15, 0),
    (19, 'C10', 'L', 15, 10000),
    (19, 'C10', 'XL', 10, 20000),
    (19, 'C06', 'M', 10, 0),
    (19, 'C06', 'L', 8, 10000),
    (19, 'C06', 'XL', 5, 20000);

-- Product 20: Midi Flared Skirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (20, 'C08', 'S', 15, 0),
    (20, 'C08', 'M', 15, 10000),
    (20, 'C08', 'L', 10, 20000),
    (20, 'C02', 'S', 10, 0),
    (20, 'C02', 'M', 8, 10000),
    (20, 'C02', 'L', 5, 20000);

-- Product 21: Floral Maxi Dress
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (21, 'C08', 'M', 15, 0),
    (21, 'C08', 'L', 10, 10000),
    (21, 'C08', 'XL', 8, 20000),
    (21, 'C10', 'M', 10, 0),
    (21, 'C10', 'L', 8, 10000);

-- Product 22: Black Office Dress
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (22, 'C01', 'S', 10, 0),
    (22, 'C01', 'M', 15, 10000),
    (22, 'C01', 'L', 8, 20000),
    (22, 'C01', 'XL', 5, 30000);

-- Product 23: Short Flared Skirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (23, 'C01', 'S', 20, 0),
    (23, 'C01', 'M', 25, 10000),
    (23, 'C01', 'L', 15, 20000),
    (23, 'C08', 'S', 15, 0),
    (23, 'C08', 'M', 10, 10000),
    (23, 'C08', 'L', 8, 20000);

-- Product 24: Pencil Skirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (24, 'C01', 'S', 20, 0),
    (24, 'C01', 'M', 20, 5000),
    (24, 'C01', 'L', 15, 10000),
    (24, 'C04', 'S', 10, 0),
    (24, 'C04', 'M', 10, 5000),
    (24, 'C04', 'L', 8, 10000);

-- Product 25: Men Denim Jacket
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (25, 'C07', 'M', 15, 0),
    (25, 'C07', 'L', 15, 10000),
    (25, 'C07', 'XL', 10, 20000),
    (25, 'C01', 'M', 10, 0),
    (25, 'C01', 'L', 8, 10000),
    (25, 'C01', 'XL', 5, 20000);

-- Product 26: Lightweight Rain Jacket
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (26, 'C01', 'M', 25, 0),
    (26, 'C01', 'L', 25, 10000),
    (26, 'C01', 'XL', 20, 20000),
    (26, 'C03', 'M', 15, 0),
    (26, 'C03', 'L', 15, 10000),
    (26, 'C03', 'XL', 10, 20000);

-- Product 27: Zip Hoodie
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (27, 'C01', 'M', 15, 0),
    (27, 'C01', 'L', 20, 10000),
    (27, 'C01', 'XL', 15, 20000),
    (27, 'C04', 'M', 10, 0),
    (27, 'C04', 'L', 8, 10000),
    (27, 'C04', 'XL', 5, 20000);

-- Product 28: Khaki Jacket
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (28, 'C05', 'M', 15, 0),
    (28, 'C05', 'L', 15, 10000),
    (28, 'C05', 'XL', 10, 20000),
    (28, 'C04', 'M', 10, 0),
    (28, 'C04', 'L', 8, 10000),
    (28, 'C04', 'XL', 5, 20000);

-- Product 29: Women Sports Set
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (29, 'C01', 'S', 15, 0),
    (29, 'C01', 'M', 20, 5000),
    (29, 'C01', 'L', 15, 10000),
    (29, 'C08', 'S', 10, 0),
    (29, 'C08', 'M', 10, 5000),
    (29, 'C08', 'L', 8, 10000);

-- Product 30: Loungewear Set
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (30, 'C08', 'M', 25, 0),
    (30, 'C08', 'L', 20, 10000),
    (30, 'C08', 'XL', 15, 20000),
    (30, 'C02', 'M', 15, 0),
    (30, 'C02', 'L', 10, 10000),
    (30, 'C02', 'XL', 8, 20000);

-- Product 31: Women Bikini Set
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (31, 'C01', 'S', 15, 0),
    (31, 'C01', 'M', 15, 10000),
    (31, 'C01', 'L', 10, 20000),
    (31, 'C06', 'S', 10, 0),
    (31, 'C06', 'M', 8, 10000),
    (31, 'C06', 'L', 5, 20000);

-- Product 32: Office Suit Set
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (32, 'C01', 'S', 10, 0),
    (32, 'C01', 'M', 15, 10000),
    (32, 'C01', 'L', 10, 20000),
    (32, 'C04', 'S', 5, 0),
    (32, 'C04', 'M', 5, 10000),
    (32, 'C04', 'L', 3, 20000);

-- Product 33: Silk Pajama Set
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (33, 'C08', 'M', 20, 0),
    (33, 'C08', 'L', 20, 10000),
    (33, 'C08', 'XL', 15, 20000),
    (33, 'C02', 'M', 10, 0),
    (33, 'C02', 'L', 10, 10000),
    (33, 'C02', 'XL', 8, 20000);

-- Product 34: Cotton Sleepwear
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (34, 'C08', 'M', 25, 0),
    (34, 'C08', 'L', 25, 5000),
    (34, 'C08', 'XL', 20, 10000),
    (34, 'C10', 'M', 15, 0),
    (34, 'C10', 'L', 10, 5000),
    (34, 'C10', 'XL', 8, 10000);

-- Product 35: Sexy Nightwear
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (35, 'C01', 'S', 15, 0),
    (35, 'C01', 'M', 20, 10000),
    (35, 'C01', 'L', 15, 20000),
    (35, 'C06', 'S', 10, 0),
    (35, 'C06', 'M', 8, 10000),
    (35, 'C06', 'L', 5, 20000);

-- Product 36: Round Neck Sweater
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (36, 'C01', 'M', 15, 0),
    (36, 'C01', 'L', 20, 10000),
    (36, 'C01', 'XL', 15, 20000),
    (36, 'C04', 'M', 10, 0),
    (36, 'C04', 'L', 8, 10000),
    (36, 'C04', 'XL', 5, 20000);

-- Product 37: Long Cardigan
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (37, 'C05', 'M', 15, 0),
    (37, 'C05', 'L', 15, 10000),
    (37, 'C05', 'XL', 10, 20000),
    (37, 'C04', 'M', 10, 0),
    (37, 'C04', 'L', 8, 10000),
    (37, 'C04', 'XL', 5, 20000);

-- Product 38: Turtleneck Sweater
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (38, 'C01', 'M', 15, 0),
    (38, 'C01', 'L', 20, 10000),
    (38, 'C01', 'XL', 15, 20000),
    (38, 'C03', 'M', 10, 0),
    (38, 'C03', 'L', 10, 10000),
    (38, 'C03', 'XL', 8, 20000);

-- Product 39: Anime Print T-Shirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (39, 'C01', 'M', 30, 0),
    (39, 'C01', 'L', 30, 5000),
    (39, 'C01', 'XL', 25, 10000),
    (39, 'C02', 'M', 20, 0),
    (39, 'C02', 'L', 20, 5000),
    (39, 'C02', 'XL', 15, 10000);

-- Product 40: Sports Polo Shirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (40, 'C03', 'M', 25, 0),
    (40, 'C03', 'L', 30, 10000),
    (40, 'C03', 'XL', 20, 20000),
    (40, 'C01', 'M', 15, 0),
    (40, 'C01', 'L', 15, 10000),
    (40, 'C01', 'XL', 10, 20000);

-- Product 41: Slit Denim Skirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (41, 'C07', 'S', 15, 0),
    (41, 'C07', 'M', 20, 10000),
    (41, 'C07', 'L', 20, 20000);

-- Product 42: Track Pants
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (42, 'C01', 'M', 20, 0),
    (42, 'C01', 'L', 25, 10000),
    (42, 'C01', 'XL', 20, 20000),
    (42, 'C04', 'M', 15, 0),
    (42, 'C04', 'L', 10, 10000),
    (42, 'C04', 'XL', 8, 20000);

-- Product 43: Short Denim Dress
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (43, 'C07', 'S', 15, 0),
    (43, 'C07', 'M', 20, 10000),
    (43, 'C07', 'L', 15, 20000);

-- Product 44: Bomber Jacket
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (44, 'C01', 'M', 15, 0),
    (44, 'C01', 'L', 15, 20000),
    (44, 'C01', 'XL', 10, 40000),
    (44, 'C04', 'M', 10, 0),
    (44, 'C04', 'L', 8, 20000),
    (44, 'C04', 'XL', 5, 40000);

-- Product 45: Ripped Knee Jeans
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (45, 'C07', 'M', 20, 0),
    (45, 'C07', 'L', 20, 10000),
    (45, 'C07', 'XL', 15, 20000),
    (45, 'C01', 'M', 15, 0),
    (45, 'C01', 'L', 12, 10000),
    (45, 'C01', 'XL', 8, 20000);

-- Product 46: Linen Shirt
INSERT INTO
    productdetail (
        product_id,
        id_color,
        id_size,
        id_stock,
        price_detail
    )
VALUES (46, 'C02', 'M', 15, 0),
    (46, 'C02', 'L', 20, 10000),
    (46, 'C02', 'XL', 15, 20000),
    (46, 'C05', 'M', 10, 0),
    (46, 'C05', 'L', 8, 10000),
    (46, 'C05', 'XL', 5, 20000);

-- ============================================================
-- 6. COUPONS
-- ============================================================
INSERT INTO
    coupons (
        code,
        type,
        value,
        min_order_amount,
        usage_limit,
        used_count,
        starts_at,
        ends_at,
        active,
        description
    )
VALUES (
        'WELCOME10',
        'PERCENT',
        10,
        100000,
        100,
        0,
        NOW(),
        NOW() + INTERVAL '30 days',
        'ON',
        '10% off for first order over 100k'
    ),
    (
        'FREESHIP',
        'FREE_SHIPPING',
        0,
        200000,
        50,
        0,
        NOW(),
        NOW() + INTERVAL '14 days',
        'ON',
        'Free shipping for orders over 200k'
    ),
    (
        'SALE50K',
        'FIXED',
        50000,
        300000,
        30,
        0,
        NOW(),
        NOW() + INTERVAL '7 days',
        'ON',
        '50k off for orders over 300k'
    ),
    (
        'SUMMER15',
        'PERCENT',
        15,
        0,
        200,
        0,
        NOW(),
        NOW() + INTERVAL '60 days',
        'ON',
        '15% off summer sale, no minimum order'
    ),
    (
        'VIP20',
        'PERCENT',
        20,
        500000,
        10,
        0,
        NOW(),
        NOW() + INTERVAL '90 days',
        'ON',
        '20% off for VIP members - orders over 500k'
    );

-- ============================================================
-- 7. BANNERS
-- ============================================================
INSERT INTO
    banner (title, subtitle, image_url)
VALUES (
        '🔥 BEST SEASON SALE',
        'Up to 75% off on all fall fashion items',
        '/images/banner1.png'
    ),
    (
        '💥 WEEKEND SALE',
        'Special promotion - Buy 2 get 1 free on t-shirts and skirts',
        '/images/Banner2.png'
    ),
    (
        '🌟 NEW COLLECTION',
        'Elegant office wear with premium materials',
        '/images/Banner3.png'
    ),
    (
        '🎯 FLASH SALE 24H',
        '50% off flash sale in 24 hours - Hurry up!',
        '/images/Banner4.png'
    ),
    (
        '👗 WOMEN FASHION',
        'Luxury party dress collection for the festive season',
        '/images/Banner5.png'
    ),
    (
        '🎁 SPECIAL OFFER',
        'Spend 500k - Get 100k voucher for next purchase',
        '/images/Banner7.png'
    ),
    (
        '🏷️ TRENDY FASHION',
        '2025 fashion trends - Young and modern style',
        '/images/images.jpg'
    ),
    (
        '💎 PREMIUM COLLECTION',
        'Premium collection with silk and organic cotton',
        '/images/images (1).jpg'
    );

-- ============================================================
-- 8. CONTACTS
-- ============================================================
INSERT INTO
    contacts (name, email, message)
VALUES (
        'Nguyen Van An',
        'nguyenvanan@gmail.com',
        'I would like to ask about the men cotton t-shirt. Does this product come in other colors?'
    ),
    (
        'Tran Thi Binh',
        'tranthib@yahoo.com',
        'Hello, I would like to know the delivery time and return policy.'
    ),
    (
        'Le Hoang Cuong',
        'lehoangcuong@outlook.com',
        'I ordered 3 days ago but have not received any shipping information. Please check for me.'
    ),
    (
        'Pham Thi Dung',
        'phamthidung@gmail.com',
        'Are there any promotions for loyal customers?'
    ),
    (
        'Hoang Minh Duc',
        'hoangminhduc@hotmail.com',
        'I want to become a distributor of your products. Who should I contact for consultation?'
    );

-- ============================================================
-- 9. REVIEWS
-- ============================================================
INSERT INTO
    reviews (
        product_id,
        user_id,
        rating,
        comment,
        is_verified_purchase,
        status,
        created_at,
        updated_at,
        helpful_count
    )
VALUES (
        1,
        2,
        5,
        'Great quality shirt! Breathable fabric, perfect fit. Very satisfied with this product.',
        TRUE,
        'APPROVED',
        NOW(),
        NOW(),
        5
    ),
    (
        1,
        3,
        4,
        'Soft fabric, nice fit but runs slightly small. Consider sizing up.',
        TRUE,
        'APPROVED',
        NOW(),
        NOW(),
        3
    ),
    (
        2,
        4,
        5,
        'Beautiful oversized fit! Soft fabric, very comfortable. Will buy again!',
        TRUE,
        'PENDING',
        NOW(),
        NOW(),
        0
    ),
    (
        3,
        2,
        3,
        'Decent polo shirt but nothing special. A bit overpriced for the quality.',
        TRUE,
        'APPROVED',
        NOW(),
        NOW(),
        2
    ),
    (
        4,
        5,
        5,
        'Unique graphic design! Thick fabric, print does not fade. Excellent!',
        FALSE,
        'PENDING',
        NOW(),
        NOW(),
        0
    ),
    (
        27,
        3,
        4,
        'Warm hoodie, comfortable oversized fit. Good value for the price.',
        TRUE,
        'APPROVED',
        NOW(),
        NOW(),
        7
    ),
    (
        6,
        4,
        5,
        'Nice round neck shirt, good quality. Perfect for summer!',
        TRUE,
        'APPROVED',
        NOW(),
        NOW(),
        4
    ),
    (
        10,
        5,
        2,
        'Fabric not as expected, a bit rough. Color also differs from the picture.',
        TRUE,
        'REJECTED',
        NOW(),
        NOW(),
        1
    );

-- ============================================================
-- 10. ORDERS (sample)
-- ============================================================
INSERT INTO
    orders (
        order_number,
        user_id,
        customer_name,
        customer_email,
        customer_phone,
        total_amount,
        shipping_fee,
        discount_amount,
        payment_method,
        order_status,
        shipping_address,
        created_at,
        updated_at
    )
VALUES (
        'ORD-20250101-001',
        3,
        'Nguyen Van User',
        'user@shopfashion.com',
        '0555666777',
        179000,
        30000,
        0,
        'COD',
        'DELIVERED',
        'Da Nang, Vietnam',
        NOW() - INTERVAL '10 days',
        NOW() - INTERVAL '8 days'
    ),
    (
        'ORD-20250105-002',
        3,
        'Nguyen Van User',
        'user@shopfashion.com',
        '0555666777',
        264000,
        0,
        26000,
        'VNPAY',
        'SHIPPING',
        'Da Nang, Vietnam',
        NOW() - INTERVAL '5 days',
        NOW() - INTERVAL '3 days'
    ),
    (
        'ORD-20250110-003',
        4,
        'Tran Thi Binh',
        'tranthib@yahoo.com',
        '0912345678',
        89000,
        30000,
        0,
        'COD',
        'PROCESSING',
        'Ho Chi Minh City, Vietnam',
        NOW() - INTERVAL '2 days',
        NOW() - INTERVAL '1 days'
    );

-- ============================================================
-- 11. ORDER ITEMS
-- ============================================================
INSERT INTO
    order_items (
        order_id,
        product_id,
        variant_color,
        variant_size,
        quantity,
        unit_price,
        subtotal
    )
VALUES (
        1,
        1,
        'Black',
        'L',
        2,
        79000,
        158000
    ),
    (
        1,
        3,
        'Navy Blue',
        'M',
        1,
        119000,
        119000
    ),
    (
        2,
        5,
        'Pink',
        'M',
        1,
        69000,
        69000
    ),
    (
        2,
        8,
        'Denim Blue',
        'S',
        1,
        139000,
        139000
    ),
    (
        2,
        9,
        'Black',
        'M',
        1,
        89000,
        89000
    ),
    (
        3,
        2,
        'Pink',
        'M',
        1,
        89000,
        89000
    );

-- ============================================================
-- 12. PAYMENTS (sample)
-- ============================================================
INSERT INTO
    payments (
        session_id,
        order_id,
        provider,
        status,
        amount,
        customer_name,
        customer_email,
        customer_phone,
        shipping_address,
        created_at,
        updated_at
    )
VALUES (
        'PAY-SESSION-001',
        1,
        'COD',
        'SUCCESS',
        179000,
        'Nguyen Van User',
        'user@shopfashion.com',
        '0555666777',
        'Da Nang, Vietnam',
        NOW() - INTERVAL '10 days',
        NOW() - INTERVAL '8 days'
    ),
    (
        'PAY-SESSION-002',
        2,
        'VNPAY',
        'SUCCESS',
        264000,
        'Nguyen Van User',
        'user@shopfashion.com',
        '0555666777',
        'Da Nang, Vietnam',
        NOW() - INTERVAL '5 days',
        NOW() - INTERVAL '3 days'
    ),
    (
        'PAY-SESSION-003',
        3,
        'COD',
        'WAITING',
        89000,
        'Tran Thi Binh',
        'tranthib@yahoo.com',
        '0912345678',
        'Ho Chi Minh City, Vietnam',
        NOW() - INTERVAL '2 days',
        NOW()
    );