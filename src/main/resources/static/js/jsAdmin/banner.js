const API_BASE = '/api/banners';

document.addEventListener('DOMContentLoaded', () => {
    loadBanners();

    const imageUrlInput = document.getElementById('imageUrl');
    imageUrlInput.addEventListener('input', () => {
        const url = imageUrlInput.value.trim();
        document.getElementById('imagePreview').style.display = isValidImageUrl(url) ? 'block' : 'none';
        if (isValidImageUrl(url)) showImagePreview(url);
    });
});

async function handleImageUpload(event) {
    const file = event.target.files[0];
    if (!file || !file.type.startsWith('image/') || file.size > 5 * 1024 * 1024) return alert('Vui lòng chọn ảnh hợp lệ (≤5MB)');

    const progress = document.getElementById('uploadProgress');
    const bar = document.getElementById('uploadProgressBar');
    const status = document.getElementById('uploadStatus');
    progress.style.display = 'block'; bar.style.width = '0%'; status.textContent = 'Đang upload...';

    const formData = new FormData();
    formData.append('image', file);

    try {
        const apiKey = '1a7e3e9dd13b8d7f5b3e9c4a5d6e7f8g';
        bar.style.width = '30%';
        const res = await fetch(`https://api.imgbb.com/1/upload?key=${apiKey}`, { method: 'POST', body: formData });
        bar.style.width = '80%';

        const data = await res.json();
        if (data.success) {
            const url = data.data.url;
            document.getElementById('imageUrl').value = url;
            showImagePreview(url);
            bar.style.width = '100%';
            status.textContent = 'Upload thành công!';
        } else throw new Error();
    } catch {
        status.textContent = 'Upload thất bại! Vui lòng thử lại hoặc dùng URL.';
    }

    setTimeout(() => progress.style.display = 'none', 2000);
    event.target.value = '';
}

function showImagePreview(url) {
    document.getElementById('previewImg').src = url;
    document.getElementById('imagePreview').style.display = 'block';
}

function clearImagePreview() {
    document.getElementById('imageUrl').value = '';
    document.getElementById('imagePreview').style.display = 'none';
}

function isValidImageUrl(url) {
    try {
        const u = new URL(url);
        return ['http:', 'https:'].includes(u.protocol);
    } catch { return false; }
}

document.getElementById('bannerForm').addEventListener('submit', async (e) => {
    e.preventDefault();

    const id = bannerId.value;
    const banner = {
        title: title.value,
        subtitle: subtitle.value,
        imageUrl: imageUrl.value,
        linkUrl: linkUrl.value,
        displayOrder: parseInt(displayOrder.value),
        isActive: isActive.value === 'true'
    };

    const method = id ? 'PUT' : 'POST';
    const url = id ? `${API_BASE}/${id}` : API_BASE;

    const res = await fetch(url, {
        method, headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(banner)
    });

    const data = await res.json();
    showResponse('formResponse', 'formResponseText', data, res.ok);

    if (res.ok) {
        alert(id ? 'Banner updated!' : 'Banner created!');
        resetForm(); loadBanners();
    }
});

async function loadBanners() {
    const container = document.getElementById('bannersContainer');
    const loading = document.getElementById('loadingBanners');
    const noBanners = document.getElementById('noBanners');
    container.innerHTML = ''; loading.style.display = 'block'; noBanners.style.display = 'none';

    const res = await fetch(API_BASE);
    const banners = await res.json();
    loading.style.display = 'none';

    if (!banners.length) return noBanners.style.display = 'block';
    banners.forEach(b => container.appendChild(createBannerCard(b)));
}

function createBannerCard(b) {
    const div = document.createElement('div');
    div.className = 'banner-card';
    div.innerHTML = `
        <div class="row">
            <div class="col-md-4">
                <div class="banner-preview">
                    <img src="${b.imageUrl}" alt="${b.title}" onerror="this.src='https://via.placeholder.com/400x200?text=No+Image'">
                    <div class="banner-overlay">
                        <strong>${b.title}</strong>${b.subtitle ? `<br><small>${b.subtitle}</small>` : ''}
                    </div>
                </div>
            </div>
            <div class="col-md-5">
                <h6><strong>ID:</strong> ${b.id}</h6>
                <p><strong>Title:</strong> ${b.title}</p>
                <p><strong>Subtitle:</strong> ${b.subtitle || 'N/A'}</p>
                <p><strong>Link:</strong> ${b.linkUrl || 'N/A'}</p>
                <p><strong>Order:</strong> ${b.displayOrder}</p>
                <span class="status-badge ${b.active ? 'status-active' : 'status-inactive'}">
                    ${b.active ? 'Active' : 'Inactive'}
                </span>
            </div>
            <div class="col-md-3 text-right">
                <button class="btn btn-sm btn-warning btn-block" onclick="editBanner(${b.id})"><i class="fas fa-edit"></i> Edit</button>
                <button class="btn btn-sm btn-danger btn-block" onclick="deleteBanner(${b.id})"><i class="fas fa-trash"></i> Delete</button>
                <button class="btn btn-sm btn-info btn-block" onclick="viewBannerJson(${b.id})"><i class="fas fa-code"></i> JSON</button>
            </div>
        </div>`;
    return div;
}

async function editBanner(id) {
    const res = await fetch(`${API_BASE}/${id}`);
    const b = await res.json();
    bannerId.value = b.id; title.value = b.title; subtitle.value = b.subtitle || '';
    imageUrl.value = b.imageUrl; linkUrl.value = b.linkUrl || '';
    displayOrder.value = b.displayOrder; isActive.value = b.active ? 'true' : 'false';
    submitBtnText.textContent = 'Update Banner';
    if (b.imageUrl) showImagePreview(b.imageUrl);
    window.scrollTo({ top: 0, behavior: 'smooth' });
}

async function deleteBanner(id) {
    if (!confirm('Delete banner?')) return;
    const res = await fetch(`${API_BASE}/${id}`, { method: 'DELETE' });
    if (res.ok) { alert('Deleted!'); loadBanners(); }
}

async function viewBannerJson(id) {
    const res = await fetch(`${API_BASE}/${id}`);
    alert(JSON.stringify(await res.json(), null, 2));
}

function resetForm() {
    bannerForm.reset();
    bannerId.value = '';
    submitBtnText.textContent = 'Create Banner';
    document.getElementById('formResponse').style.display = 'none';
    clearImagePreview();
}

function showResponse(containerId, textId, data, success) {
    const container = document.getElementById(containerId);
    const text = document.getElementById(textId);
    container.style.display = 'block';
    container.style.borderColor = success ? '#28a745' : '#dc3545';
    text.textContent = JSON.stringify(data, null, 2);
}
