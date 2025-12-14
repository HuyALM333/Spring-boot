-- Insert sample contacts
INSERT INTO
    contacts (name, email, message)
VALUES (
        'Nguyễn Văn An',
        'nguyenvanan@gmail.com',
        'Tôi muốn hỏi về sản phẩm áo thun cotton nam. Sản phẩm này có màu nào khác không?'
    ),
    (
        'Trần Thị Bình',
        'tranthib@yahoo.com',
        'Xin chào, tôi muốn biết thời gian giao hàng và chính sách đổi trả hàng như thế nào?'
    ),
    (
        'Lê Hoàng Cường',
        'lehoangcuong@outlook.com',
        'Mình đặt hàng từ 3 ngày trước nhưng chưa nhận được thông tin vận chuyển. Hãy kiểm tra hộ mình.'
    ),
    (
        'Phạm Thị Dung',
        'phamthidung@gmail.com',
        'Có chương trình khuyến mãi nào cho khách hàng thân thiết không ạ?'
    ),
    (
        'Hoàng Minh Đức',
        'hoangminhduc@hotmail.com',
        'Tôi muốn làm đại lý phân phối sản phẩm của shop. Liên hệ ai để được tư vấn?'
    );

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
        'Áo Thun Cotton Nam Basic',
        'ao-thun-cotton-nam-basic',
        'Áo thun nam 100% cotton thoáng mát, form regular fit phù hợp mọi dáng người',
        1,
        1,
        10,
        79000,
        100,
        'https://i.postimg.cc/nV12wqGR/images.jpg',
        true,
        250,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Thun Nữ Form Rộng Oversize',
        'ao-thun-nu-form-rong-oversize',
        'Áo thun nữ form rộng phong cách Hàn Quốc, chất liệu mềm mại',
        2,
        1,
        15,
        89000,
        85,
        'https://i.postimg.cc/RhPcCQPv/images-1.jpg',
        true,
        320,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Polo Nam Cổ Bẻ',
        'ao-polo-nam-co-be',
        'Áo polo nam cổ bẻ thanh lịch, chất liệu pique cotton',
        1,
        1,
        8,
        119000,
        70,
        'https://i.postimg.cc/prdFS5P4/tai-xuong-1.jpg',
        true,
        180,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Thun Graphic Unisex',
        'ao-thun-graphic-unisex',
        'Áo thun in hình độc đáo, phong cách streetwear',
        3,
        1,
        12,
        95000,
        90,
        'https://i.postimg.cc/sXjQBGGx/tai-xuong-2.jpg',
        true,
        420,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Thun Trơn Basic Nữ',
        'ao-thun-tron-basic-nu',
        'Áo thun trơn nữ basic nhiều màu sắc lựa chọn',
        2,
        1,
        5,
        69000,
        120,
        'https://i.postimg.cc/W1cnH7dm/Anh5.jpg',
        false,
        210,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Thun Cổ Tròn Nam',
        'ao-thun-co-tron-nam',
        'Áo thun cổ tròn nam kiểu dáng đơn giản',
        1,
        1,
        10,
        75000,
        95,
        'https://i.postimg.cc/52W3RmXS/Anh6.jpg',
        true,
        290,
        true,
        NOW(),
        NOW()
    ),
    (
        'Quần Short Kaki Nam',
        'quan-short-kaki-nam',
        'Quần short kaki nam thoáng mát mùa hè',
        1,
        7,
        0,
        129000,
        75,
        'https://i.postimg.cc/0yGfRJSD/Anh14.jpg',
        false,
        160,
        true,
        NOW(),
        NOW()
    ),
    (
        'Quần Short Jean Nữ',
        'quan-short-jean-nu',
        'Quần short jean nữ rách lai cá tính',
        2,
        7,
        10,
        139000,
        60,
        'https://i.postimg.cc/y8hP4SR0/Anh16.jpg',
        true,
        280,
        true,
        NOW(),
        NOW()
    ),
    (
        'Quần Short Thể Thao',
        'quan-short-the-thao',
        'Quần short thể thao thoáng khí',
        5,
        7,
        15,
        89000,
        110,
        'https://i.postimg.cc/P5b4s8Dz/Anh17.jpg',
        true,
        340,
        true,
        NOW(),
        NOW()
    ),
    (
        'Quần Short Vải Đũi',
        'quan-short-vai-dui',
        'Quần short vải đũi mát mẻ thanh lịch',
        2,
        7,
        12,
        99000,
        80,
        'https://i.postimg.cc/G2XBv3vQ/tai-xuong-3.jpg',
        false,
        190,
        true,
        NOW(),
        NOW()
    ),
    (
        'Quần Jean Nam Straight',
        'quan-jean-nam-straight',
        'Quần jean nam straight fit co giãn',
        1,
        2,
        10,
        179000,
        65,
        'https://i.postimg.cc/1XTfYWCV/tai-xuong-4.jpg',
        true,
        200,
        true,
        NOW(),
        NOW()
    ),
    (
        'Quần Jean Nữ Skinny',
        'quan-jean-nu-skinny',
        'Quần jean nữ skinny ôm dáng tôn form',
        2,
        2,
        15,
        169000,
        70,
        'https://i.postimg.cc/SQt2ssSQ/tai-xuong-5.jpg',
        true,
        310,
        true,
        NOW(),
        NOW()
    ),
    (
        'Quần Jogger Nam',
        'quan-jogger-nam',
        'Quần jogger nam thể thao bo gấu',
        5,
        10,
        8,
        149000,
        85,
        'https://i.postimg.cc/x1GRDbm4/Anh25.jpg',
        true,
        270,
        true,
        NOW(),
        NOW()
    ),
    (
        'Quần Legging Tập Gym',
        'quan-legging-tap-gym',
        'Quần legging nữ co giãn 4 chiều',
        5,
        10,
        12,
        119000,
        95,
        'https://i.postimg.cc/kgNc3tSZ/Anh26.jpg',
        true,
        380,
        true,
        NOW(),
        NOW()
    ),
    (
        'Quần Kaki Công Sở',
        'quan-kaki-cong-so',
        'Quần kaki nam công sở slim fit',
        4,
        2,
        5,
        189000,
        60,
        'https://i.postimg.cc/VkFV9hKv/Anh19.jpg',
        false,
        220,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Sơ Mi Trắng Oxford',
        'ao-so-mi-trang-oxford',
        'Áo sơ mi trắng nam Oxford cao cấp',
        4,
        3,
        5,
        179000,
        50,
        'https://i.postimg.cc/15k8GjVL/tai-xuong-7.jpg',
        true,
        240,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Sơ Mi Kẻ Sọc',
        'ao-so-mi-ke-soc',
        'Áo sơ mi kẻ sọc nam lịch lãm',
        4,
        3,
        10,
        169000,
        55,
        'https://i.postimg.cc/g0DrPctW/tai-xuong-8.jpg',
        false,
        180,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Sơ Mi Nữ Công Sở',
        'ao-so-mi-nu-cong-so',
        'Áo sơ mi nữ công sở thanh lịch',
        2,
        3,
        12,
        159000,
        65,
        'https://i.postimg.cc/tg2RMS7R/tai-xuong-10.jpg',
        true,
        260,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Sơ Mi Cuba Họa Tiết',
        'ao-so-mi-cuba-hoa-tiet',
        'Áo sơ mi Cuba phong cách resort',
        4,
        3,
        8,
        189000,
        45,
        'https://i.postimg.cc/6phmVPMG/Anh23.jpg',
        true,
        200,
        true,
        NOW(),
        NOW()
    ),
    (
        'Váy Midi Xòe',
        'vay-midi-xoe',
        'Váy midi xòe kiểu công chúa',
        2,
        4,
        15,
        159000,
        40,
        'https://i.postimg.cc/FzJ91hp1/tai-xuong-12.jpg',
        true,
        300,
        true,
        NOW(),
        NOW()
    ),
    (
        'Váy Maxi Hoa Nhí',
        'vay-maxi-hoa-nhi',
        'Váy maxi hoa nhí dáng dài',
        2,
        4,
        20,
        169000,
        35,
        'https://i.postimg.cc/V6vsQqbq/tai-xuong-11.jpg',
        true,
        350,
        true,
        NOW(),
        NOW()
    ),
    (
        'Đầm Công Sở Đen',
        'dam-cong-so-den',
        'Đầm công sở đen sang trọng',
        2,
        4,
        10,
        179000,
        30,
        'https://i.postimg.cc/fW3XYXgS/tai-xuong-13.jpg',
        true,
        280,
        true,
        NOW(),
        NOW()
    ),
    (
        'Chân Váy Xòe Ngắn',
        'chan-vay-xoe-ngan',
        'Chân váy xòe ngắn trẻ trung',
        2,
        8,
        15,
        119000,
        70,
        'https://i.postimg.cc/CxCNTf8N/Anh18.jpg',
        true,
        310,
        true,
        NOW(),
        NOW()
    ),
    (
        'Chân Váy Bút Chì',
        'chan-vay-but-chi',
        'Chân váy bút chì công sở',
        2,
        8,
        10,
        139000,
        60,
        'https://i.postimg.cc/jSYXFhDN/Anh2.jpg',
        false,
        230,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Khoác Jean Nam',
        'ao-khoac-jean-nam',
        'Áo khoác jean nam cá tính',
        1,
        5,
        10,
        199000,
        40,
        'https://i.postimg.cc/BnC1JCtk/tai-xuong-15.jpg',
        true,
        270,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Khoác Dù Chống Nắng',
        'ao-khoac-du-chong-nang',
        'Áo khoác dù nhẹ chống nắng',
        5,
        5,
        8,
        129000,
        80,
        'https://i.postimg.cc/K8hNH51n/About.jpg',
        false,
        190,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Hoodie Zip',
        'ao-hoodie-zip',
        'Áo hoodie có khóa kéo ấm áp',
        3,
        5,
        12,
        189000,
        50,
        'https://i.postimg.cc/s2L4WNNQ/tai-xuong.jpg',
        true,
        320,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Khoác Kaki',
        'ao-khoac-kaki',
        'Áo khoác kaki thanh lịch',
        1,
        5,
        10,
        179000,
        45,
        'https://i.postimg.cc/YCxsNPdW/Anh27.jpg',
        true,
        250,
        true,
        NOW(),
        NOW()
    ),
    (
        'Set Đồ Thể Thao Nữ',
        'set-do-the-thao-nu',
        'Set đồ thể thao nữ năng động',
        5,
        6,
        10,
        169000,
        55,
        'https://i.postimg.cc/cLGmbcvf/Anh1.jpg',
        true,
        280,
        true,
        NOW(),
        NOW()
    ),
    (
        'Set Đồ Mặc Nhà',
        'set-do-mac-nha',
        'Set đồ mặc nhà cotton thoải mái',
        6,
        6,
        12,
        139000,
        70,
        'https://i.postimg.cc/qvcLVCKK/Anh12.jpg',
        false,
        200,
        true,
        NOW(),
        NOW()
    ),
    (
        'Bộ Đồ Bơi Nữ',
        'bo-do-boi-nu',
        'Bộ đồ bơi nữ hai mảnh',
        6,
        6,
        15,
        159000,
        45,
        'https://i.postimg.cc/4x1Sv0Wm/Anh3.jpg',
        true,
        290,
        true,
        NOW(),
        NOW()
    ),
    (
        'Set Áo Quần Công Sở',
        'set-ao-quan-cong-so',
        'Set công sở nữ sang trọng',
        2,
        6,
        15,
        199000,
        35,
        'https://i.postimg.cc/t4G5Mzsz/Anh11.jpg',
        true,
        250,
        true,
        NOW(),
        NOW()
    ),
    (
        'Bộ Pyjama Lụa',
        'bo-pyjama-lua',
        'Bộ pyjama lụa mềm mại',
        6,
        11,
        12,
        149000,
        60,
        'https://i.postimg.cc/kgNc3tSk/Anh29.jpg',
        true,
        240,
        true,
        NOW(),
        NOW()
    ),
    (
        'Đồ Ngủ Cotton',
        'do-ngu-cotton',
        'Đồ ngủ cotton thoải mái',
        6,
        11,
        10,
        119000,
        75,
        'https://i.postimg.cc/SxLrFz9B/Anh30.jpg',
        false,
        210,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Ngủ Sexy',
        'ao-ngu-sexy',
        'Áo ngủ nữ gợi cảm',
        6,
        11,
        15,
        139000,
        50,
        'https://i.postimg.cc/sgCcNJMY/Anh4.jpg',
        true,
        270,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Len Cổ Tròn',
        'ao-len-co-tron',
        'Áo len cổ tròn ấm áp',
        4,
        9,
        12,
        169000,
        50,
        'https://i.postimg.cc/K87NSgTQ/Anh21.jpg',
        true,
        230,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Cardigan Dài',
        'ao-cardigan-dai',
        'Áo cardigan dài thanh lịch',
        2,
        9,
        10,
        179000,
        45,
        'https://i.postimg.cc/jS6X0JfZ/Anh22.jpg',
        true,
        250,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Len Cổ Lọ',
        'ao-len-co-lo',
        'Áo len cổ lọ ấm áp',
        4,
        9,
        15,
        159000,
        55,
        'https://i.postimg.cc/7Z1V8TzQ/Anh24.jpg',
        false,
        195,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Thun In Hình',
        'ao-thun-in-hinh',
        'Áo thun in hình anime',
        3,
        12,
        8,
        99000,
        100,
        'https://i.postimg.cc/DwcMQNxZ/Anh10.jpg',
        false,
        320,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Polo Thể Thao',
        'ao-polo-the-thao',
        'Áo polo thể thao thoáng khí',
        5,
        1,
        10,
        109000,
        85,
        'https://i.postimg.cc/9QBnPkLz/Anh15.jpg',
        true,
        260,
        true,
        NOW(),
        NOW()
    ),
    (
        'Chân Váy Jean Xẻ',
        'chan-vay-jean-xe',
        'Chân váy jean xẻ tà',
        3,
        8,
        8,
        129000,
        55,
        'https://i.postimg.cc/fR7Kn0dC/Anh20.jpg',
        true,
        240,
        true,
        NOW(),
        NOW()
    ),
    (
        'Quần Track Pants',
        'quan-track-pants',
        'Quần track pants thể thao',
        5,
        10,
        8,
        139000,
        70,
        'https://i.postimg.cc/nhKkbQmN/Anh28.jpg',
        false,
        220,
        true,
        NOW(),
        NOW()
    ),
    (
        'Váy Denim Ngắn',
        'vay-denim-ngan',
        'Váy denim ngắn năng động',
        3,
        4,
        8,
        149000,
        50,
        'https://i.postimg.cc/2jPWG6Pc/tai-xuong-14.jpg',
        false,
        200,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Khoác Bomber',
        'ao-khoac-bomber',
        'Áo khoác bomber streetwear',
        3,
        5,
        15,
        199000,
        40,
        'https://i.postimg.cc/258LyBZ6/tai-xuong-16.jpg',
        true,
        290,
        true,
        NOW(),
        NOW()
    ),
    (
        'Quần Jean Rách Gối',
        'quan-jean-rach-goi',
        'Quần jean rách gối cá tính',
        1,
        2,
        12,
        179000,
        55,
        'https://i.postimg.cc/28bqBDyQ/tai-xuong-6.jpg',
        true,
        270,
        true,
        NOW(),
        NOW()
    ),
    (
        'Áo Sơ Mi Linen',
        'ao-so-mi-linen',
        'Áo sơ mi linen mùa hè',
        4,
        3,
        8,
        189000,
        50,
        'https://i.postimg.cc/j5S2qVBJ/tai-xuong-9.jpg',
        true,
        210,
        true,
        NOW(),
        NOW()
    );

-- Insert Color data
INSERT INTO
    color (id_color, color_name)
VALUES ('C01', 'Đen'),
    ('C02', 'Trắng'),
    ('C03', 'Xanh Navy'),
    ('C04', 'Xám'),
    ('C05', 'Be'),
    ('C06', 'Đỏ'),
    ('C07', 'Xanh Denim'),
    ('C08', 'Hồng'),
    ('C09', 'Xanh Lá'),
    ('C10', 'Vàng');

-- Insert Size data
INSERT INTO
    size (id_size, size_name)
VALUES ('S', 'Small'),
    ('M', 'Medium'),
    ('L', 'Large'),
    ('XL', 'Extra Large'),
    ('XXL', 'Double XL');

-- Insert ProductDetail data (Product ID 1-47 với các màu và size khác nhau)
-- price_detail là giá chênh lệch (5k-50k), giá thực tế = price (products table) + price_detail

-- Product 1: Áo Thun Cotton Nam Basic (base: 79000)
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

-- Product 2: Áo Thun Nữ Form Rộng Oversize (base: 89000)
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

-- Product 3: Áo Polo Nam Cổ Bẻ (base: 119000)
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

-- Product 4: Áo Thun Graphic Unisex (base: 95000)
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

-- Product 5: Áo Thun Trơn Basic Nữ (base: 69000)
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

-- Product 6: Áo Thun Cổ Tròn Nam (base: 75000)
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

-- Product 7: Quần Short Kaki Nam (base: 129000)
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

-- Product 8: Quần Short Jean Nữ (base: 139000)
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

-- Product 9: Quần Short Thể Thao (base: 89000)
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

-- Product 10: Quần Short Vải Đũi (base: 99000)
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

-- Product 11: Quần Jean Nam Straight (base: 179000)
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

-- Product 12: Quần Jean Nữ Skinny (base: 169000)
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

-- Product 13: Quần Jogger Nam (base: 149000)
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

-- Product 14: Quần Legging Tập Gym (base: 119000)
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

-- Product 15: Quần Kaki Công Sở (base: 189000)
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
-- Product 16: Áo Sơ Mi Trắng Oxford (base: 179000)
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

-- Product 17: Áo Sơ Mi Kẻ Sọc (base: 169000)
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

-- Product 18: Áo Sơ Mi Nữ Công Sở (base: 159000)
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

-- Product 19: Áo Sơ Mi Cuba Họa Tiết (base: 189000)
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

-- Product 20: Váy Midi Xòe (base: 159000)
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

-- Product 21: Váy Maxi Hoa Nhí (base: 169000)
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

-- Product 22: Đầm Công Sở Đen (base: 179000)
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

-- Product 23: Chân Váy Xòe Ngắn (base: 119000)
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

-- Product 24: Chân Váy Bút Chì (base: 139000)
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

-- Product 25: Áo Khoác Jean Nam (base: 199000)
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

-- Product 26: Áo Khoác Dù Chống Nắng (base: 129000)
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

-- Product 27: Áo Hoodie Zip (base: 189000)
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

-- Product 28: Áo Khoác Kaki (base: 179000)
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

-- Product 29: Set Đồ Thể Thao Nữ (base: 169000)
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

-- Product 30: Set Đồ Mặc Nhà (base: 139000)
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

-- Product 31: Bộ Đồ Bơi Nữ (base: 159000)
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

-- Product 32: Set Áo Quần Công Sở (base: 199000)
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

-- Product 33: Bộ Pyjama Lụa (base: 149000)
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

-- Product 34: Đồ Ngủ Cotton (base: 119000)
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

-- Product 35: Áo Ngủ Sexy (base: 139000)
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

-- Product 36: Áo Len Cổ Tròn (base: 169000)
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

-- Product 37: Áo Cardigan Dài (base: 179000)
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

-- Product 38: Áo Len Cổ Lọ (base: 159000)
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

-- Product 39: Áo Thun In Hình (base: 99000)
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

-- Product 40: Áo Polo Thể Thao (base: 109000)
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

-- Product 41: Chân Váy Jean Xẻ (base: 129000)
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

-- Product 42: Quần Track Pants (base: 139000)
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

-- Product 43: Váy Denim Ngắn (base: 149000)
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

-- Product 44: Áo Khoác Bomber (base: 199000)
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

-- Product 45: Quần Jean Rách Gối (base: 179000)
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

-- Product 46: Áo Sơ Mi Linen (base: 189000)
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

-- Product 46 is the last product (Áo Sơ Mi Linen)
-- No product 47 exists in products table

-- Insert sample reviews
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
        'Áo rất đẹp và chất lượng! Mặc thoáng mát, form chuẩn. Rất hài lòng với sản phẩm này.',
        true,
        'APPROVED',
        NOW(),
        NOW(),
        5
    ),
    (
        1,
        3,
        4,
        'Chất vải mềm mịn, form đẹp nhưng hơi nhỏ so với size thường mặc. Nên lên 1 size.',
        true,
        'APPROVED',
        NOW(),
        NOW(),
        3
    ),
    (
        2,
        4,
        5,
        'Form oversize rất đẹp! Chất vải mềm mại, mặc rất thoải mái. Sẽ ủng hộ thêm!',
        true,
        'PENDING',
        NOW(),
        NOW(),
        0
    ),
    (
        3,
        2,
        3,
        'Áo polo ổn nhưng không có gì đặc biệt. Giá hơi cao so với chất lượng.',
        true,
        'APPROVED',
        NOW(),
        NOW(),
        2
    ),
    (
        4,
        5,
        5,
        'Thiết kế graphic rất độc đáo! Chất áo dày dặn, in không bị phai. Tuyệt vời!',
        false,
        'PENDING',
        NOW(),
        NOW(),
        0
    ),
    (
        5,
        3,
        4,
        'Áo hoodie ấm áp, form rộng thoải mái. Giá cả hợp lý cho chất lượng.',
        true,
        'APPROVED',
        NOW(),
        NOW(),
        7
    ),
    (
        6,
        4,
        5,
        'Áo croptop xinh xắn, chất liệu tốt. Phù hợp cho mùa hè!',
        true,
        'APPROVED',
        NOW(),
        NOW(),
        4
    ),
    (
        10,
        5,
        2,
        'Chất vải không như mong đợi, hơi thô. Màu sắc cũng khác với hình ảnh.',
        true,
        'REJECTED',
        NOW(),
        NOW(),
        1
    );