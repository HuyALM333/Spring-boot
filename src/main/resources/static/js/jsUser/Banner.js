let slides = [], indicators = [], currentSlide = 0, slideTimer;

// === Load banner từ API ===
document.addEventListener('DOMContentLoaded', async () => {
    const container = document.getElementById('bannerContainer');
    if (!container) return;

    try {
        const res = await fetch('/api/banners');
        const banners = (res.ok) ? await res.json() : [];
        renderBanners(container, banners);
    } catch {
        renderDefaultBanner(container);
    }
});

// === Render banner động hoặc fallback ===
function renderBanners(container, banners) {
    if (!banners?.length) return renderDefaultBanner(container);

    container.innerHTML = `
        <div class="banner-container">
            ${banners.map((b, i) => `
                <div class="banner-slide ${i === 0 ? 'active' : ''}">
                    <img src="${b.imageUrl}" alt="${b.title}" 
                         onerror="if(!this.dataset.fallback){this.dataset.fallback='1';this.src='/images/banner1.png'}else{this.style.display='none'}">
                    <div class="banner-overlay">
                        <h1>${b.title}</h1>
                        <p>${b.subtitle || ''}</p>
                    </div>
                </div>
            `).join('')}
            ${banners.length > 1 ? `
                <div class="banner-indicators">
                    ${banners.map((_, i) => `
                        <span class="indicator ${i === 0 ? 'active' : ''}" 
                              onclick="goToSlide(${i})"></span>
                    `).join('')}
                </div>` : ''}
        </div>
    `;

    slides = [...container.querySelectorAll('.banner-slide')];
    indicators = [...container.querySelectorAll('.indicator')];

    if (banners.length > 1) startSlideShow(container);
}

// === Banner mặc định khi API lỗi ===
function renderDefaultBanner(container) {
    container.innerHTML = `
        <div class="default-banner text-center p-5">
            <h1>🌟 Chào mừng đến ShopFashion!</h1>
            <p>Khám phá bộ sưu tập thời trang mới nhất</p>
        </div>
    `;
}

// === Slide logic ===
function showSlide(i) {
    slides.forEach((s, idx) => s.classList.toggle('active', i === idx));
    indicators.forEach((dot, idx) => dot.classList.toggle('active', i === idx));
    currentSlide = i;
}

function nextSlide() {
    showSlide((currentSlide + 1) % slides.length);
}

function goToSlide(i) {
    showSlide(i);
    restartSlideShow();
}

// === Auto slide & hover pause ===
function startSlideShow(container) {
    restartSlideShow();

    container.addEventListener('mouseenter', () => clearInterval(slideTimer));
    container.addEventListener('mouseleave', restartSlideShow);
}

function restartSlideShow() {
    clearInterval(slideTimer);
    slideTimer = setInterval(nextSlide, 4000);
}
