// =============== SEARCH MODULE ===============
const SearchModule = {
    keyword: '',

    // Tìm kiếm sản phẩm
    async search(keyword) {
        console.log('🔍 Searching:', keyword);

        if (!keyword || !keyword.trim()) {
            this.keyword = '';
            if (typeof window.ProductModule !== 'undefined') {
                await window.ProductModule.loadAll();
            }
            return;
        }

        this.keyword = keyword.trim();

        try {
            const res = await fetch(`/api/search?keyword=${encodeURIComponent(this.keyword)}`);
            if (!res.ok) throw new Error('Search failed');

            const products = await res.json();
            console.log('✅ Found:', products.length);

            if (typeof window.ProductModule !== 'undefined') {
                window.ProductModule.render(products, true, this.keyword);
            }

        } catch (error) {
            console.error('❌ Search error:', error);
            alert('Lỗi tìm kiếm. Vui lòng thử lại!');
        }
    },

    // Xóa tìm kiếm
    clear() {
        this.keyword = '';
        const input = document.getElementById('searchInput');
        if (input) input.value = '';

        if (typeof window.ProductModule !== 'undefined') {
            window.ProductModule.loadAll();
        }
    },

    // Xử lý submit form
    handleSubmit(event) {
        event.preventDefault();
        const input = document.getElementById('searchInput');
        if (input) {
            this.search(input.value);
        }
        return false;
    }
};

// Export to window
window.SearchModule = SearchModule;
window.searchProducts = () => {
    const input = document.getElementById('searchInput');
    if (input) SearchModule.search(input.value);
};
window.clearSearch = () => SearchModule.clear();
window.handleSearchSubmit = (e) => SearchModule.handleSubmit(e);

console.log('✅ search.js loaded');
