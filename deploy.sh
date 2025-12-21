#!/bin/bash

# Script deploy tự động lên Railway
# Sử dụng: ./deploy.sh "Commit message"

echo "🚀 Bắt đầu deploy..."

# Check if commit message provided
if [ -z "$1" ]; then
    MESSAGE="Auto deploy: $(date '+%Y-%m-%d %H:%M:%S')"
else
    MESSAGE="$1"
fi

echo "📝 Commit message: $MESSAGE"

# Add all changes
echo "📦 Adding files..."
git add .

# Commit
echo "💾 Committing..."
git commit -m "$MESSAGE"

# Push to GitHub (Railway auto-deploy from GitHub)
echo "☁️ Pushing to GitHub..."
git push origin main

echo "✅ Deploy hoàn tất!"
echo "🌐 Railway sẽ tự động deploy trong vài phút"
echo "📊 Xem logs tại: https://railway.app/"
