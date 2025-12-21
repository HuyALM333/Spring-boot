# 🚀 QUICK START - DEPLOY TRONG 5 PHÚT

## ⚡ Deploy nhanh với Railway (Khuyên dùng nhất)

### Bước 1: Truy cập Railway
👉 https://railway.app/

### Bước 2: Login
- Click **"Login"**
- Chọn **"Sign in with GitHub"**

### Bước 3: Deploy
1. Click **"New Project"**
2. Chọn **"Deploy from GitHub repo"**
3. Chọn repository: **`Spring-boot`**
4. Railway tự động build và deploy

### Bước 4: Thêm Database
1. Click **"+ New"** trong project
2. Chọn **"Database"** → **"Add MySQL"**
3. Railway tự động tạo và connect

### Bước 5: Import dữ liệu
1. Click vào **MySQL service**
2. Tab **"Connect"** → Copy connection details
3. Dùng MySQL Workbench import file `data.sql`

### Bước 6: Lấy URL
1. Click vào **app service**
2. Tab **"Settings"** → **"Networking"**
3. Click **"Generate Domain"**
4. ✅ Xong! Copy URL: `https://your-app.up.railway.app`

---

## 🎯 Deploy tự động (sau lần đầu)

Mỗi khi code mới, chỉ cần:

```bash
# Windows PowerShell
.\deploy.ps1 "Mô tả thay đổi"

# hoặc Linux/Mac
./deploy.sh "Mô tả thay đổi"
```

Railway sẽ tự động deploy khi bạn push code!

---

## 📖 Xem hướng dẫn chi tiết

👉 [HUONG_DAN_DEPLOY.md](HUONG_DAN_DEPLOY.md)

Có 4 phương pháp deploy khác nhau:
1. ⭐ Railway (Free, dễ nhất)
2. Render (Free, alternative)
3. Ngrok (Local + public URL)
4. Google Cloud (Có $300 credit)

---

## ❓ Cần trợ giúp?

- ❌ **Lỗi build?** → Check logs trong Railway dashboard
- 🔗 **Database không connect?** → Kiểm tra DATABASE_URL trong Variables
- 🐌 **App chậm?** → Tăng RAM trong Settings (gói free: 512MB)

**Support:** Xem troubleshooting trong [HUONG_DAN_DEPLOY.md](HUONG_DAN_DEPLOY.md)
