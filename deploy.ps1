# Script deploy tự động lên Railway (Windows PowerShell)
# Sử dụng: .\deploy.ps1 "Commit message"

param(
    [string]$Message = "Auto deploy: $(Get-Date -Format 'yyyy-MM-dd HH:mm:ss')"
)

Write-Host "🚀 Bắt đầu deploy..." -ForegroundColor Cyan

Write-Host "📝 Commit message: $Message" -ForegroundColor Yellow

# Add all changes
Write-Host "📦 Adding files..." -ForegroundColor Green
git add .

# Commit
Write-Host "💾 Committing..." -ForegroundColor Green
git commit -m $Message

# Push to GitHub (Railway auto-deploy from GitHub)
Write-Host "☁️ Pushing to GitHub..." -ForegroundColor Green
git push origin main

Write-Host "`n✅ Deploy hoàn tất!" -ForegroundColor Green
Write-Host "🌐 Railway sẽ tự động deploy trong vài phút" -ForegroundColor Cyan
Write-Host "📊 Xem logs tại: https://railway.app/" -ForegroundColor Yellow
Write-Host "`nℹ️ Nếu chưa setup Railway:" -ForegroundColor Magenta
Write-Host "   1. Truy cập https://railway.app/" -ForegroundColor White
Write-Host "   2. Login with GitHub" -ForegroundColor White
Write-Host "   3. New Project → Deploy from GitHub repo" -ForegroundColor White
Write-Host "   4. Chọn repo Spring-boot" -ForegroundColor White
