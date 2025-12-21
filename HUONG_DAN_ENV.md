# HƯỚNG DẪN SỬ DỤNG BIẾN MÔI TRƯỜNG

## 📋 Tổng quan
Tất cả thông tin nhạy cảm (email password, database credentials, banking info) đã được chuyển sang biến môi trường để bảo mật khi push lên Git.

## 🔧 Cách sử dụng

### 1. **Chạy local (Development)**

File `.env` đã được tạo với credentials thực của bạn. File này **ĐÃ ĐƯỢC** thêm vào `.gitignore` nên sẽ KHÔNG bị push lên Git.

#### Với IntelliJ IDEA:
1. Mở `Run > Edit Configurations`
2. Chọn Spring Boot Application
3. Trong tab `Environment variables`, click icon folder
4. Load from file: chọn file `.env`
5. Hoặc nhập từng biến thủ công

#### Với VS Code:
1. Cài extension: `DotENV` hoặc `EnvFile`
2. File `.env` sẽ tự động được load

#### Với Command Line (Maven):
```bash
# Windows PowerShell
$env:MAIL_USERNAME="ldang2563@gmail.com"
$env:MAIL_PASSWORD="oblhfvrglpjjiblu"
./mvnw spring-boot:run

# Windows CMD
set MAIL_USERNAME=ldang2563@gmail.com
set MAIL_PASSWORD=oblhfvrglpjjiblu
mvnw.cmd spring-boot:run

# Linux/Mac
export MAIL_USERNAME=ldang2563@gmail.com
export MAIL_PASSWORD=oblhfvrglpjjiblu
./mvnw spring-boot:run
```

### 2. **Deploy lên server (Production)**

Khi deploy, cấu hình biến môi trường trên server/hosting:

#### Heroku:
```bash
heroku config:set MAIL_USERNAME=ldang2563@gmail.com
heroku config:set MAIL_PASSWORD=oblhfvrglpjjiblu
```

#### GitHub Actions (CI/CD):
Thêm vào Repository Secrets:
- Settings > Secrets and variables > Actions > New repository secret

#### Docker:
```bash
docker run -e MAIL_USERNAME=ldang2563@gmail.com \
           -e MAIL_PASSWORD=oblhfvrglpjjiblu \
           your-image
```

## 📝 Danh sách biến môi trường

| Biến | Mô tả | Giá trị mặc định |
|------|-------|------------------|
| `GOOGLE_CLIENT_ID` | Google OAuth Client ID | (empty) |
| `GOOGLE_CLIENT_SECRET` | Google OAuth Secret | (empty) |
| `DATABASE_URL` | Database connection URL | jdbc:mysql://localhost:3306/shopfashion... |
| `DATABASE_USERNAME` | Database username | root |
| `DATABASE_PASSWORD` | Database password | (empty) |
| `MAIL_USERNAME` | Email for sending | ldang2563@gmail.com |
| `MAIL_PASSWORD` | Gmail App Password | (empty - cần cấu hình) |
| `BANKING_ACCOUNT_NUMBER` | Số tài khoản NH | 0388485275 |
| `BANKING_ACCOUNT_NAME` | Tên chủ TK | DANG MINH HUY |
| `BANKING_BANK_NAME` | Tên ngân hàng | VietinBank |
| `BANKING_BANK_CODE` | Mã NH | ICB |

## ⚠️ Lưu ý quan trọng

1. **KHÔNG BAO GIỜ** commit file `.env` lên Git
2. File `.env` đã được thêm vào `.gitignore`
3. Chỉ commit file `.env.example` (file mẫu không chứa thông tin thật)
4. Khi làm việc nhóm, mỗi người tạo file `.env` riêng từ `.env.example`

## 🚀 Trước khi push lên Git

```bash
# 1. Kiểm tra .gitignore đã có .env chưa
cat .gitignore | grep .env

# 2. Kiểm tra file nào sẽ được commit
git status

# 3. Đảm bảo .env KHÔNG có trong danh sách
# Nếu có, xóa khỏi staging:
git rm --cached .env

# 4. Push an toàn
git add .
git commit -m "Chuyển credentials sang environment variables"
git push
```

## ✅ Kiểm tra application.properties

Các giá trị trong `application.properties` giờ sử dụng cú pháp:
```properties
spring.mail.password=${MAIL_PASSWORD:}
```

Trong đó:
- `${MAIL_PASSWORD}` - đọc từ biến môi trường
- `:` - giá trị mặc định nếu biến không tồn tại (empty trong trường hợp này)

## 🔐 Bảo mật thêm

Để tăng cường bảo mật, nên:
1. Đổi Gmail App Password định kỳ
2. Không chia sẻ file `.env` qua email/chat
3. Sử dụng secrets manager khi deploy production (AWS Secrets Manager, Azure Key Vault, v.v.)
