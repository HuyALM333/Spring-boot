// Header Script - ShopFashion (Simplified Version)
document.addEventListener('DOMContentLoaded', function () {

    // Đợi jQuery load xong
    function initHeader() {
        // Kiểm tra jQuery đã load chưa
        if (typeof $ === 'undefined') {
            setTimeout(initHeader, 100);
            return;
        }

        // Tooltip Bootstrap (nếu cần)
        try {
            if (typeof $.fn.tooltip !== 'undefined') {
                $('[data-toggle="tooltip"]').tooltip({
                    trigger: 'hover',
                    delay: { show: 0, hide: 50 },
                    placement: 'bottom',
                    animation: true
                });
            }
        } catch (e) {
            console.warn('Tooltip init failed:', e);
        }

        // Header scroll effect
        window.addEventListener('scroll', function () {
            const header = document.querySelector('.modern-header');
            if (header) {
                header.classList.toggle('scrolled', window.scrollY > 50);
            }
        });

        // Logo hover spin
        const logo = document.querySelector('.navbar-brand');
        if (logo) {
            logo.addEventListener('mouseenter', () => {
                const icon = logo.querySelector('i');
                if (icon) icon.classList.add('fa-spin');
            });
            logo.addEventListener('mouseleave', () => {
                const icon = logo.querySelector('i');
                if (icon) icon.classList.remove('fa-spin');
            });
        }

        // Cart icon animation
        const cartIcon = document.querySelector('.cart-icon');
        if (cartIcon) {
            cartIcon.addEventListener('click', function () {
                this.classList.add('clicked');
                setTimeout(() => this.classList.remove('clicked'), 50);
            });
        }

        // Search enter key
        const searchInput = document.querySelector('.search-input');
        if (searchInput) {
            searchInput.addEventListener('keypress', function (e) {
                if (e.key === 'Enter') {
                    const form = this.closest('form');
                    if (form) form.submit();
                }
            });
        }
    }

    // Bắt đầu init
    initHeader();
});

// Update cart count
function updateCartCount(count) {
    if (typeof $ !== 'undefined') {
        $('.cart-badge').text(count).toggleClass('has-items', count > 0);
    } else {
        const badge = document.querySelector('.cart-badge');
        if (badge) {
            badge.textContent = count;
            badge.classList.toggle('has-items', count > 0);
        }
    }
}

// Notification
function showNotification(message, type = 'info') {
    const notification = document.createElement('div');
    notification.className = `custom-notification ${type}`;
    notification.innerHTML = `<i class="fas fa-info-circle"></i><span>${message}</span>`;
    document.body.appendChild(notification);

    setTimeout(() => notification.classList.add('show'), 50);
    setTimeout(() => {
        notification.classList.remove('show');
        setTimeout(() => notification.remove(), 300);
    }, 3000);
}