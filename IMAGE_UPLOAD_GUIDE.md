# Hướng dẫn lấy ImgBB API Key (Miễn phí)

## Cách lấy API Key từ ImgBB:

1. Truy cập: https://api.imgbb.com/
2. Nhấn nút **"Get API Key"** 
3. Đăng ký tài khoản miễn phí (hoặc đăng nhập nếu đã có)
4. Copy API Key của bạn
5. Paste vào file `banner.js` dòng 28:
   ```javascript
   const apiKey = 'YOUR_API_KEY_HERE';
   ```

## Giới hạn miễn phí:
- Upload không giới hạn
- Kích thước file tối đa: 32MB
- Không có watermark
- Ảnh lưu trữ vĩnh viễn

## Thay thế khác (nếu không muốn dùng ImgBB):

### Cloudinary (Free tier):
- 25GB storage
- 25GB bandwidth/tháng
- API: https://cloudinary.com/

### PostImage.org:
- Không cần API key
- Upload trực tiếp qua web: https://postimages.org/
- Copy URL sau khi upload

---

**Lưu ý:** File hiện tại đã có sẵn một demo API key, bạn nên thay thế bằng API key của riêng bạn để tránh vượt quá giới hạn.
