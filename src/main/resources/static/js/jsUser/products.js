// // =============== PRODUCT MODULE ===============
// const ProductModule = {
//     allProducts: [],

//     // Load tất cả sản phẩm
//     async loadAll() {
//         this.showLoading(true);
//         try {
//             const res = await fetch('/api/products');
//             if (!res.ok) throw new Error('Load failed');

//             this.allProducts = await res.json();
//             this.render(this.allProducts, false);
//             console.log('✅ Loaded', this.allProducts.length, 'products');

//         } catch (error) {
//             console.error('❌ Load error:', error);
//             alert('Không thể tải sản phẩm');
//         } finally {
//             this.showLoading(false);
//         }
//     },

//     // Render sản phẩm
//     render(products, isSearch = false, keyword = '') {
//         const grid = document.getElementById('productsGrid');
//         const noProducts = document.getElementById('noProducts');
//         const noProductsText = document.getElementById('noProductsText');

//         if (!grid) return;

//         grid.innerHTML = '';

//         // Update UI
//         this.updateUI(isSearch, keyword, products.length);

//         // Không có sản phẩm
//         if (products.length === 0) {
//             if (noProducts) noProducts.style.display = 'block';
//             if (noProductsText) {
//                 noProductsText.textContent = keyword
//                     ? `Không tìm thấy "${keyword}"`
//                     : 'Chưa có sản phẩm';
//             }
//             return;
//         }

//         if (noProducts) noProducts.style.display = 'none';

//         // Render từng sản phẩm
//         products.forEach(p => {
//             const hasDiscount = p.discount > 0;
//             const finalPrice = hasDiscount ? p.price * (1 - p.discount / 100) : p.price;

//             const col = document.createElement('div');
//             col.className = 'col-md-4 col-sm-6 mb-4';
//             col.innerHTML = `
//                 <a href="/api/products/view/${p.id}" style="text-decoration: none; color: inherit;">
//                     <div class="card product-card" style="cursor: pointer;">
//                         <div style="position: relative;">
//                             <img src="${p.defaultImage}" alt="${p.name}" class="product-image"
//                                  onerror="this.src='https://i.postimg.cc/nV12wqGR/images.jpg'">
//                             ${hasDiscount ? `<span class="discount-badge">-${p.discount}%</span>` : ''}
//                         </div>
//                         <div class="card-body">
//                             <h5 class="card-title">${this.highlightKeyword(p.name, keyword)}</h5>
//                             <p class="card-text text-muted" style="height: 60px; overflow: hidden;">${p.description}</p>
                            
//                             ${hasDiscount ? `
//                                 <div>
//                                     <span class="original-price">${this.formatPrice(p.price)}</span><br>
//                                     <span class="final-price">${this.formatPrice(finalPrice)}</span>
//                                 </div>
//                             ` : `
//                                 <span class="no-discount-price">${this.formatPrice(p.price)}</span>
//                             `}
                            
//                             <small class="text-muted d-block mt-2">
//                                 <i class="fas fa-box"></i> Còn: ${p.quantity}
//                             </small>
                            
//                             <div class="btn btn-primary btn-block mt-3">
//                                 <i class="fas fa-eye"></i> Xem chi tiết
//                             </div>
//                         </div>
//                     </div>
//                 </a>
//             `;
//             grid.appendChild(col);
//         });
//     },

//     // Update UI
//     updateUI(isSearch, keyword, count) {
//         const total = document.getElementById('totalProducts');
//         const searchInfo = document.getElementById('searchInfo');
//         const searchText = document.getElementById('searchText');

//         if (total) {
//             total.textContent = isSearch ? count : this.allProducts.length;
//         }

//         if (isSearch && searchInfo && searchText) {
//             searchText.innerHTML = `<i class="fas fa-search"></i> Tìm kiếm: <strong>${keyword}</strong> (${count} sản phẩm)`;
//             searchInfo.style.display = 'block';
//         } else if (searchInfo) {
//             searchInfo.style.display = 'none';
//         }
//     },

//     // Utilities
//     showLoading(show) {
//         const loading = document.getElementById('loading');
//         if (loading) loading.style.display = show ? 'block' : 'none';
//     },

//     formatPrice(price) {
//         return new Intl.NumberFormat('vi-VN', {
//             style: 'currency',
//             currency: 'VND'
//         }).format(price);
//     },

//     highlightKeyword(text, keyword) {
//         if (!keyword) return text;
//         const regex = new RegExp(`(${this.escapeRegex(keyword)})`, 'gi');
//         return text.replace(regex, '<mark>$1</mark>');
//     },

//     escapeHtml(text) {
//         const map = { '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#039;' };
//         return text.replace(/[&<>"']/g, m => map[m]);
//     },

//     escapeRegex(text) {
//         return text.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
//     },

//     // addToCart(id, name) {
//     //     console.log('🛒 Add to cart:', id, name);
//     //     alert(`Đã thêm "${name}" vào giỏ hàng!`);
//     // }
// };

// // Export to window
// window.ProductModule = ProductModule;

// // Init
// document.addEventListener('DOMContentLoaded', () => {
//     console.log('✅ products.js loaded');
//     ProductModule.loadAll();
// });
