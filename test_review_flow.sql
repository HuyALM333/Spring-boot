-- Script test flow đánh giá từ User đến Admin
-- Chạy trong phpMyAdmin hoặc MySQL client

USE shopfashion;

-- 1. Kiểm tra xem có user và product nào không
SELECT 'Danh sách Users:' as Info;

SELECT id, email, role FROM users LIMIT 5;

SELECT 'Danh sách Products:' as Info;

SELECT id, name, price FROM products LIMIT 5;

-- 2. Kiểm tra xem có orders DELIVERED nào không
SELECT 'Đơn hàng đã giao:' as Info;

SELECT o.id, o.user_id, od.product_id, o.status, o.created_at
FROM orders o
    JOIN order_details od ON o.id = od.order_id
WHERE
    o.status = 'DELIVERED'
LIMIT 5;

-- 3. Xem các review hiện có
SELECT 'Reviews hiện tại:' as Info;

SELECT r.id, r.user_id, r.product_id, r.rating, r.status, r.created_at, r.comment
FROM reviews r
ORDER BY r.created_at DESC
LIMIT 10;

-- 4. Đếm số review theo status
SELECT 'Thống kê reviews:' as Info;

SELECT status, COUNT(*) as count FROM reviews GROUP BY status;

-- 5. Insert một review test (nếu cần)
-- Thay USER_ID và PRODUCT_ID phù hợp
-- INSERT INTO reviews (product_id, user_id, rating, comment, is_verified_purchase, status, created_at, updated_at)
-- VALUES (1, 1, 5, 'Test review từ user - chờ admin duyệt', 1, 'PENDING', NOW(), NOW());

-- 6. Xem reviews PENDING (cần admin duyệt)
SELECT 'Reviews chờ duyệt (PENDING):' as Info;

SELECT r.id, u.email, p.name as product_name, r.rating, r.comment, r.created_at
FROM
    reviews r
    JOIN users u ON r.user_id = u.id
    JOIN products p ON r.product_id = p.id
WHERE
    r.status = 'PENDING'
ORDER BY r.created_at DESC;