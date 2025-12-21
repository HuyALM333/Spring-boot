# 🚀 HƯỚNG DẪN DEPLOY NHANH CHO SINH VIÊN

## 📋 MỤC LỤC
1. [Railway - Khuyên dùng nhất (100% FREE)](#1-railway---free--dễ-nhất)
2. [Render - Alternative miễn phí](#2-render---alternative-miễn-phí)
3. [Deploy local + Ngrok (Demo nhanh)](#3-deploy-local--ngrok-demo-nhanh)
4. [Google Cloud Platform (Có $300 credit)](#4-google-cloud-platform)

---

## 1. RAILWAY - FREE & Dễ NHẤT ⭐⭐⭐⭐⭐

### ✅ Ưu điểm:
- **Hoàn toàn miễn phí** cho sinh viên
- Deploy trong **5 phút**
- Hỗ trợ MySQL tích hợp
- Tự động deploy khi push Git
- Domain miễn phí
- Không cần credit card

### 📝 Các bước thực hiện:

#### Bước 1: Chuẩn bị project
```bash
# Đảm bảo project đã push lên GitHub
git add .
git commit -m "Prepare for deployment"
git push origin main
```

#### Bước 2: Tạo file cấu hình Railway
Tạo file `railway.json` trong root project:
```json
{
  "$schema": "https://railway.app/railway.schema.json",
  "build": {
    "builder": "NIXPACKS",
    "buildCommand": "mvn clean package -DskipTests"
  },
  "deploy": {
    "startCommand": "java -jar target/My_projectDEMO-0.0.1-SNAPSHOT.jar",
    "restartPolicyType": "ON_FAILURE",
    "restartPolicyMaxRetries": 10
  }
}
```

#### Bước 3: Chỉnh application.properties
Thêm vào `src/main/resources/application.properties`:
```properties
# Railway MySQL Configuration
spring.datasource.url=${DATABASE_URL:jdbc:mysql://localhost:3306/shopfashion?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true}
spring.datasource.username=${DATABASE_USER:root}
spring.datasource.password=${DATABASE_PASSWORD:}

# Port configuration
server.port=${PORT:8081}

# JPA settings
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
```

#### Bước 4: Deploy lên Railway

1. **Truy cập:** https://railway.app/
2. **Login với GitHub** (Sign up with GitHub)
3. **Click "New Project"**
4. **Chọn "Deploy from GitHub repo"**
5. **Chọn repository `Spring-boot`**
6. **Railway sẽ tự động detect Spring Boot và build**

#### Bước 5: Thêm MySQL Database

1. Click **"+ New"** → **"Database"** → **"Add MySQL"**
2. Railway sẽ tự tạo database và environment variables
3. Variables tự động:
   - `DATABASE_URL`
   - `DATABASE_USER`
   - `DATABASE_PASSWORD`

#### Bước 6: Chạy migrations (import data)

1. Vào tab **"Data"** của MySQL service
2. Click **"Connect"** để lấy connection string
3. Dùng MySQL Workbench hoặc phpMyAdmin import file `data.sql`

Hoặc dùng Railway CLI:
```bash
# Install Railway CLI
npm install -g @railway/cli

# Login
railway login

# Link project
railway link

# Run SQL
railway run mysql -u root -p < data.sql
```

#### Bước 7: Lấy domain public

1. Vào tab **"Settings"** của service
2. Section **"Networking"**
3. Click **"Generate Domain"**
4. Copy URL: `https://your-app.up.railway.app`

### 🎯 Hoàn tất!
Ứng dụng của bạn đã LIVE tại: `https://your-app.up.railway.app`

---

## 2. RENDER - ALTERNATIVE MIỄN PHÍ

### ✅ Ưu điểm:
- Miễn phí cho sinh viên
- Deploy tự động từ GitHub
- Hỗ trợ MySQL (PlanetScale)
- SSL certificate miễn phí

### ⚠️ Nhược điểm:
- App sleep sau 15 phút không dùng
- Khởi động lại chậm (30s-1min)

### 📝 Các bước:

#### Bước 1: Chuẩn bị
Tạo file `render.yaml`:
```yaml
services:
  - type: web
    name: shopfashion
    env: java
    buildCommand: mvn clean package -DskipTests
    startCommand: java -jar target/My_projectDEMO-0.0.1-SNAPSHOT.jar
    envVars:
      - key: JAVA_OPTS
        value: -Xmx512m
      - key: PORT
        value: 8081
```

#### Bước 2: Deploy

1. **Truy cập:** https://render.com/
2. **Sign up with GitHub**
3. **New → Web Service**
4. **Connect repository**
5. Render tự động detect và deploy

#### Bước 3: Thêm Database

1. **Dashboard → New → PostgreSQL** (hoặc dùng PlanetScale cho MySQL)
2. Copy `DATABASE_URL`
3. Thêm vào Environment Variables

---

## 3. DEPLOY LOCAL + NGROK (DEMO NHANH) ⚡

### 💡 Dùng khi nào?
- Demo cho giáo viên trong buổi báo cáo
- Không muốn deploy lên cloud
- Chỉ cần share link trong vài giờ

### 📝 Các bước:

#### Bước 1: Build project
```bash
mvn clean package -DskipTests
```

#### Bước 2: Chạy application
```bash
java -jar target/My_projectDEMO-0.0.1-SNAPSHOT.jar
```
App chạy tại: `http://localhost:8081`

#### Bước 3: Cài đặt Ngrok

**Windows:**
1. Download: https://ngrok.com/download
2. Giải nén `ngrok.exe`
3. Đăng ký tài khoản miễn phí
4. Copy authtoken từ dashboard

```bash
# Authenticate
ngrok config add-authtoken YOUR_TOKEN

# Chạy tunnel
ngrok http 8081
```

#### Bước 4: Lấy public URL

Ngrok sẽ tạo URL dạng: `https://abc123.ngrok-free.app`

Copy URL này để chia sẻ!

### ⚠️ Lưu ý:
- URL thay đổi mỗi lần restart ngrok
- Gói free có giới hạn 40 connections/phút
- Session timeout sau 2 giờ (restart lại)

---

## 4. GOOGLE CLOUD PLATFORM (Có $300 credit)

### ✅ Ưu điểm:
- $300 credit miễn phí 90 ngày
- Performance tốt
- Dùng cho production

### 📝 Các bước:

#### Bước 1: Enable Cloud Run & Cloud SQL

```bash
# Install gcloud CLI
# Download: https://cloud.google.com/sdk/docs/install

# Login
gcloud auth login

# Create project
gcloud projects create shopfashion-demo

# Set project
gcloud config set project shopfashion-demo
```

#### Bước 2: Build Docker image

Tạo `Dockerfile`:
```dockerfile
FROM eclipse-temurin:17-jdk-alpine
VOLUME /tmp
COPY target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
EXPOSE 8081
```

Build và push:
```bash
# Build JAR
mvn clean package -DskipTests

# Build Docker image
docker build -t gcr.io/shopfashion-demo/app .

# Push to GCR
docker push gcr.io/shopfashion-demo/app
```

#### Bước 3: Deploy Cloud Run

```bash
gcloud run deploy shopfashion \
  --image gcr.io/shopfashion-demo/app \
  --platform managed \
  --region asia-southeast1 \
  --allow-unauthenticated \
  --memory 1Gi \
  --port 8081
```

#### Bước 4: Tạo Cloud SQL MySQL

```bash
gcloud sql instances create shopfashion-db \
  --database-version=MYSQL_8_0 \
  --tier=db-f1-micro \
  --region=asia-southeast1

gcloud sql databases create shopfashion \
  --instance=shopfashion-db
```

---

## 🎓 KHUYẾN NGHỊ CHO SINH VIÊN

### 🥇 Top 1: Railway
- **Dùng khi:** Cần deploy chính thức, làm đồ án tốt nghiệp
- **Thời gian:** 5-10 phút
- **Chi phí:** $0 (hoàn toàn free)
- **Phù hợp:** 99% sinh viên

### 🥈 Top 2: Ngrok (Local)
- **Dùng khi:** Demo nhanh, báo cáo trực tiếp
- **Thời gian:** 2 phút
- **Chi phí:** $0
- **Phù hợp:** Presentation, họp nhóm

### 🥉 Top 3: Render
- **Dùng khi:** Railway đầy, cần alternative
- **Thời gian:** 10 phút
- **Chi phí:** $0
- **Lưu ý:** App sleep, khởi động chậm

---

## 📊 SO SÁNH NHANH

| Tiêu chí | Railway | Render | Ngrok | GCP |
|----------|---------|--------|-------|-----|
| **Miễn phí** | ✅ Vĩnh viễn | ✅ Có giới hạn | ✅ Có giới hạn | ⚠️ 90 ngày |
| **Tốc độ deploy** | ⚡ 5 phút | ⏱️ 10 phút | 🚀 2 phút | 🐌 30 phút |
| **Database** | ✅ MySQL | ⚠️ PostgreSQL | ❌ Dùng local | ✅ Cloud SQL |
| **Domain** | ✅ Auto | ✅ Auto | ⚠️ Random | ✅ Custom |
| **Uptime** | ✅ 24/7 | ⚠️ Sleep | ⚠️ Khi mở máy | ✅ 24/7 |
| **Học tập** | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐ | ⭐⭐⭐ | ⭐⭐⭐⭐ |

---

## 🔧 CHECKLIST TRƯỚC KHI DEPLOY

### ✅ Code:
- [ ] Đã commit và push lên GitHub
- [ ] File `.env` KHÔNG push (thêm vào `.gitignore`)
- [ ] `application.properties` dùng environment variables
- [ ] Test local OK (`mvn spring-boot:run`)

### ✅ Database:
- [ ] Có file `data.sql` để import
- [ ] Schema đã test
- [ ] Relationships đúng

### ✅ Security:
- [ ] Đổi mật khẩu database production
- [ ] API keys trong environment variables
- [ ] CORS configuration đúng

---

## 🆘 TROUBLESHOOTING

### Lỗi: "Application failed to start"
**Nguyên nhân:** 
- Port conflict
- Database connection failed

**Giải pháp:**
```properties
# Dùng PORT từ environment
server.port=${PORT:8081}

# Database URL có dạng:
spring.datasource.url=${DATABASE_URL}
```

### Lỗi: "Out of memory"
**Giải pháp:**
```bash
# Thêm JVM options
java -Xmx512m -Xms256m -jar app.jar
```

### Lỗi: "Connection refused"
**Kiểm tra:**
1. Database service đã start chưa
2. Connection string đúng chưa
3. Firewall có block không

---

## 📚 TÀI LIỆU THAM KHẢO

- Railway Docs: https://docs.railway.app/
- Render Spring Boot: https://render.com/docs/deploy-spring-boot
- Ngrok Docs: https://ngrok.com/docs
- GCP Cloud Run: https://cloud.google.com/run/docs

---

## 💡 MẸO HAY

### 1. Xem logs real-time (Railway):
```bash
railway logs --tail
```

### 2. Test API sau deploy:
```bash
curl https://your-app.railway.app/api/products
```

### 3. Tạo script deploy tự động:
```bash
# deploy.sh
#!/bin/bash
git add .
git commit -m "Auto deploy"
git push origin main
echo "✅ Deployed to Railway!"
```

### 4. Monitor uptime:
- Dùng UptimeRobot: https://uptimerobot.com/
- Ping mỗi 5 phút để app không sleep

---

## 🎬 KẾT LUẬN

**Cho sinh viên, khuyên dùng Railway vì:**
✅ Setup nhanh nhất (5 phút)
✅ Hoàn toàn miễn phí
✅ MySQL tích hợp sẵn
✅ Tự động deploy từ Git
✅ Domain đẹp, không giới hạn
✅ Phù hợp cho đồ án/luận văn

**Bắt đầu ngay:** https://railway.app/ 🚀
