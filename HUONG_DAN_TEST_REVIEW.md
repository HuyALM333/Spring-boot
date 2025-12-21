# HƯỚNG DẪN KIỂM TRA TÍNH NĂNG ĐÁNH GIÁ (REVIEW) GIỮA USER VÀ ADMIN

## 📋 FLOW HOẠT ĐỘNG

```
User gửi đánh giá → Lưu với status PENDING → Admin xem và duyệt/từ chối → Hiển thị trên trang sản phẩm
```

## 🔍 BƯỚC 1: CHUẨN BỊ DỮ LIỆU

### 1.1. Chạy script kiểm tra database
```sql
-- Mở phpMyAdmin, chọn database 'shopfashion', vào SQL tab
-- Copy nội dung từ file test_review_flow.sql và chạy
```

### 1.2. Kiểm tra điều kiện cần thiết
✅ Phải có User với role='USER'
✅ Phải có Product 
✅ User đó phải có ít nhất 1 đơn hàng status='DELIVERED' với sản phẩm đó

## 🧪 BƯỚC 2: TEST PHÍA USER

### 2.1. Login với tài khoản User
1. Truy cập: http://localhost:8081/login
2. Đăng nhập với email/password của user (role='USER')

### 2.2. Vào trang chi tiết sản phẩm
1. Vào trang sản phẩm mà user đã mua và đã nhận hàng (DELIVERED)
2. URL: http://localhost:8081/products/{productId}

### 2.3. Gửi đánh giá
1. Click nút "Viết đánh giá" hoặc "Đánh giá"
2. Chọn số sao (1-5)
3. Nhập nhận xét
4. Click "Gửi đánh giá"

### 2.4. Kiểm tra kết quả
✅ Phải thấy message: **"Cảm ơn bạn đã đánh giá! Đánh giá của bạn đang chờ được duyệt."**
✅ Modal review phải đóng lại
✅ Trang reload về chi tiết sản phẩm

### 2.5. Kiểm tra trong database
```sql
-- Vào phpMyAdmin
SELECT * FROM reviews 
WHERE status = 'PENDING' 
ORDER BY created_at DESC 
LIMIT 1;
```
✅ Phải thấy review vừa tạo với status='PENDING'

## 👨‍💼 BƯỚC 3: TEST PHÍA ADMIN

### 3.1. Login Admin
1. Logout tài khoản user (nếu đang đăng nhập)
2. Truy cập: http://localhost:8081/admin/login
3. Đăng nhập với tài khoản admin (role='ADMIN' hoặc 'SUPERADMIN')

### 3.2. Vào trang quản lý đánh giá
1. URL: http://localhost:8081/admin/reviews
2. Hoặc click menu "Reviews" / "Đánh giá" trong admin panel

### 3.3. Kiểm tra danh sách
✅ Phải thấy review của user vừa gửi
✅ Status: PENDING (màu vàng/cam)
✅ Hiển thị đầy đủ: User, Product, Rating, Comment, Thời gian

### 3.4. Lọc theo trạng thái
1. Click tab "Chờ duyệt" (PENDING) - phải thấy badge số lượng > 0
2. Click tab "Đã duyệt" (APPROVED) - xem các review đã duyệt
3. Click tab "Từ chối" (REJECTED) - xem các review bị từ chối

### 3.5. Phê duyệt review
1. Tìm review vừa test
2. Click nút "Approve" / "Phê duyệt" (màu xanh)
3. Kiểm tra message: **"Đã phê duyệt đánh giá!"**

### 3.6. Kiểm tra trong database
```sql
SELECT * FROM reviews 
WHERE id = {review_id};
```
✅ status phải đổi thành 'APPROVED'
✅ updated_at phải cập nhật

## 🔄 BƯỚC 4: XÁC NHẬN HIỂN THỊ Ở USER

### 4.1. Quay lại trang User
1. Logout admin
2. Login lại user (hoặc mở incognito)
3. Vào lại trang chi tiết sản phẩm: http://localhost:8081/products/{productId}

### 4.2. Kiểm tra hiển thị
✅ Review đã được duyệt phải hiển thị trong phần "Đánh giá khách hàng"
✅ Hiển thị đúng: tên user, số sao, nhận xét, thời gian
✅ Có badge "Đã mua hàng" / "Verified Purchase" (nếu có)

## ❌ TEST CÁC TRƯỜNG HỢP LỖI

### Test 1: User chưa mua hàng
1. Login user chưa mua sản phẩm
2. Thử đánh giá
✅ Phải báo lỗi: "Bạn chỉ có thể đánh giá sản phẩm sau khi đơn hàng đã được giao thành công!"

### Test 2: User đã đánh giá rồi
1. User đã có review cho sản phẩm
2. Thử đánh giá lại
✅ Phải báo lỗi: "Bạn đã đánh giá sản phẩm này rồi!"

### Test 3: Chưa đăng nhập
1. Logout
2. Vào trang sản phẩm, click "Viết đánh giá"
✅ Phải redirect đến trang login
✅ Báo: "Vui lòng đăng nhập để đánh giá!"

### Test 4: Admin từ chối review
1. Admin click nút "Reject" / "Từ chối"
2. Status đổi thành 'REJECTED'
✅ Review không hiển thị ở phía user

## 📊 BẢNG CHECKLIST

| STT | Chức năng | Kỳ vọng | Kết quả |
|-----|-----------|---------|---------|
| 1 | User submit review | Lưu với status=PENDING | ⬜ |
| 2 | Message success hiển thị | "Đang chờ được duyệt" | ⬜ |
| 3 | Admin thấy review | Trong tab PENDING | ⬜ |
| 4 | Admin approve | Status→APPROVED | ⬜ |
| 5 | User thấy review | Hiển thị trên product page | ⬜ |
| 6 | Chặn user chưa mua | Báo lỗi | ⬜ |
| 7 | Chặn review 2 lần | Báo lỗi | ⬜ |
| 8 | Chặn user chưa login | Redirect login | ⬜ |
| 9 | Admin reject | Review không hiển thị | ⬜ |
| 10 | Counter review | Số đếm chính xác | ⬜ |

## 🐛 TROUBLESHOOTING

### Lỗi 1: Không thấy message success/error
**Nguyên nhân:** Template không có phần hiển thị flash message
**Giải pháp:** Đã thêm alert box vào productdetail.html

### Lỗi 2: Submit không có phản hồi
**Nguyên nhân:** 
- Form thiếu field productId
- URL redirect sai
**Giải pháp:** 
- Check form có `<input type="hidden" name="productId">`
- Đã fix redirect từ /product/ → /products/

### Lỗi 3: Admin không thấy review
**Nguyên nhân:** 
- Review không được lưu (lỗi exception)
- SecurityConfig chặn admin route
**Giải pháp:**
- Check console log xem có exception
- Check SecurityConfig cho phép /admin/reviews

### Lỗi 4: 500 Internal Server Error
**Nguyên nhân:** Exception trong controller
**Giải pháp:** 
- Xem log console
- Đã thêm printStackTrace() để debug
- Check database constraint (user_id, product_id phải tồn tại)

## 📝 DATABASE SCHEMA

```sql
CREATE TABLE reviews (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    product_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    rating INT NOT NULL CHECK (rating >= 1 AND rating <= 5),
    comment TEXT,
    is_verified_purchase BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'PENDING',  -- PENDING, APPROVED, REJECTED
    helpful_count INT DEFAULT 0,
    admin_reply TEXT,
    created_at DATETIME,
    updated_at DATETIME,
    FOREIGN KEY (product_id) REFERENCES products(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);
```

## 🎯 KẾT LUẬN

Sau khi test hết các bước trên, bạn có thể kết luận:
- ✅ Tính năng đánh giá hoạt động đúng
- ✅ Flow từ User → Admin → User hoàn chỉnh
- ✅ Các ràng buộc nghiệp vụ đúng
- ✅ Message hiển thị rõ ràng

**Nếu có lỗi:** Cung cấp screenshot và log console để debug tiếp.
