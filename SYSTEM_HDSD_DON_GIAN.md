# Mô tả hoạt động hệ thống bán hàng online (dễ hiểu)

## 1. Đặt hàng
- Người dùng chọn sản phẩm, chọn màu, chọn kích thước và thêm vào giỏ.
- Khi đã chọn đủ, người dùng vào giỏ để kiểm tra lại các món đã chọn.
- Người dùng bấm nút thanh toán, điền thông tin nhận hàng và xác nhận đặt hàng.

## 2. Xử lý đơn hàng
- Hệ thống ghi lại thông tin đơn hàng và các món đã chọn.
- Nếu có mã giảm giá, hệ thống sẽ tính số tiền giảm và trừ vào tổng tiền.
- Hệ thống tạo một đơn chờ thanh toán cho người dùng.

## 3. Thanh toán chuyển khoản
- Hệ thống hiển thị trang hướng dẫn chuyển khoản, có mã QR để quét và chuyển tiền.
- Người dùng chuyển tiền theo hướng dẫn, ghi đúng nội dung chuyển khoản.
- Hệ thống sẽ kiểm tra giao dịch chuyển khoản (tự động hoặc thủ công).
- Nếu nhận được tiền đúng, hệ thống xác nhận đơn đã thanh toán thành công.
- Nếu hết thời gian chờ mà chưa nhận được tiền, đơn sẽ bị hủy.

## 4. Sau khi thanh toán thành công
- Hệ thống thông báo cho người dùng biết đã thanh toán thành công.
- Đơn hàng được chuyển sang trạng thái chờ giao hàng.
- Hệ thống sẽ trừ số lượng hàng trong kho tương ứng với các món đã mua.
- Nếu có sử dụng mã giảm giá, hệ thống sẽ ghi nhận mã đã dùng.

## 5. Xem lại đơn hàng
- Người dùng có thể vào mục "Đơn hàng của tôi" để xem lại các đơn đã đặt, trạng thái từng đơn.
- Nếu đơn bị hủy hoặc thanh toán thất bại, người dùng có thể đặt lại hoặc thanh toán lại.

## 6. Thống kê, báo cáo
- Quản trị viên có thể xem báo cáo số lượng đơn, doanh thu, các phương thức thanh toán, sản phẩm bán chạy.
- Hệ thống hỗ trợ lọc, xem chi tiết từng đơn, từng khách hàng.

## 7. Xử lý lỗi
- Nếu có lỗi (ví dụ: không tìm thấy đơn hàng, thanh toán thất bại), hệ thống sẽ hiển thị trang báo lỗi rõ ràng, hướng dẫn người dùng quay lại hoặc thử lại.

---

Hệ thống hoạt động tự động, giúp người mua và người bán dễ dàng quản lý, theo dõi và xử lý đơn hàng, thanh toán, báo cáo mà không cần thao tác phức tạp.