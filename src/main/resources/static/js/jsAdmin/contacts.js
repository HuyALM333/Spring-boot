let allContacts = [];

// Load contacts
async function loadContacts() {
    try {
        const response = await fetch('/api/contacts');
        allContacts = await response.json();

        document.getElementById('loadingState').style.display = 'none';
        document.getElementById('totalContacts').textContent = allContacts.length;

        if (allContacts.length === 0) {
            document.getElementById('emptyState').style.display = 'block';
            document.getElementById('contactsList').style.display = 'none';
        } else {
            document.getElementById('emptyState').style.display = 'none';
            document.getElementById('contactsList').style.display = 'block';
            displayContacts(allContacts);
        }
    } catch (error) {
        console.error('Error loading contacts:', error);
        document.getElementById('loadingState').innerHTML = `
            <i class="fas fa-exclamation-triangle" style="color: #f85032;"></i>
            <p style="color: #f85032;">Không thể tải dữ liệu</p>
        `;
    }
}

// Display contacts
function displayContacts(contacts) {
    const container = document.getElementById('contactsList');

    if (contacts.length === 0) {
        container.innerHTML = `
            <div class="empty-state">
                <i class="fas fa-search"></i>
                <h3>Không tìm thấy kết quả</h3>
                <p>Thử tìm kiếm với từ khóa khác</p>
            </div>
        `;
        return;
    }

    container.innerHTML = contacts.map(contact => `
        <div class="contact-card" data-id="${contact.id}">
            <div class="contact-header">
                <div class="contact-info">
                    <h4>${escapeHtml(contact.name)}</h4>
                    <div class="email">
                        <i class="fas fa-envelope"></i>
                        <a href="mailto:${escapeHtml(contact.email)}">${escapeHtml(contact.email)}</a>
                    </div>
                </div>
            </div>
            
            <div class="contact-message">
                <i class="fas fa-comment-dots" style="color: #667eea; margin-right: 8px;"></i>
                ${escapeHtml(contact.message)}
            </div>
            
            <div class="contact-footer">
                <span class="contact-id">
                    <i class="fas fa-hashtag"></i> ID: ${contact.id}
                </span>
                <button class="btn-delete" onclick="deleteContact(${contact.id})">
                    <i class="fas fa-trash-alt"></i> Xóa
                </button>
            </div>
        </div>
    `).join('');
}

// Delete contact
async function deleteContact(id) {
    if (!confirm('Bạn có chắc chắn muốn xóa liên hệ này?')) {
        return;
    }

    try {
        const response = await fetch(`/api/contacts/${id}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            // Remove from array
            allContacts = allContacts.filter(c => c.id !== id);

            // Update UI
            document.getElementById('totalContacts').textContent = allContacts.length;

            // Animate removal
            const card = document.querySelector(`[data-id="${id}"]`);
            card.style.animation = 'slideOut 0.3s ease-out';

            setTimeout(() => {
                if (allContacts.length === 0) {
                    document.getElementById('emptyState').style.display = 'block';
                    document.getElementById('contactsList').style.display = 'none';
                } else {
                    displayContacts(allContacts);
                }
            }, 300);

            // Show success message
            showNotification('Đã xóa liên hệ thành công!', 'success');
        } else {
            showNotification('Không thể xóa liên hệ!', 'error');
        }
    } catch (error) {
        console.error('Error deleting contact:', error);
        showNotification('Đã xảy ra lỗi!', 'error');
    }
}

// Search functionality
function initSearchBox() {
    document.getElementById('searchInput').addEventListener('input', (e) => {
        const searchTerm = e.target.value.toLowerCase();

        const filteredContacts = allContacts.filter(contact =>
            contact.name.toLowerCase().includes(searchTerm) ||
            contact.email.toLowerCase().includes(searchTerm) ||
            contact.message.toLowerCase().includes(searchTerm)
        );

        displayContacts(filteredContacts);
    });
}

// Utility functions
function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}

function showNotification(message, type) {
    const notification = document.createElement('div');
    notification.style.cssText = `
        position: fixed;
        top: 20px;
        right: 20px;
        padding: 15px 25px;
        background: ${type === 'success' ? '#28a745' : '#f85032'};
        color: white;
        border-radius: 8px;
        box-shadow: 0 4px 15px rgba(0,0,0,0.2);
        z-index: 10000;
        animation: slideIn 0.3s ease-out;
    `;
    notification.innerHTML = `
        <i class="fas fa-${type === 'success' ? 'check-circle' : 'exclamation-circle'}"></i>
        ${message}
    `;

    document.body.appendChild(notification);

    setTimeout(() => {
        notification.style.animation = 'slideOut 0.3s ease-out';
        setTimeout(() => notification.remove(), 300);
    }, 3000);
}

// Initialize on page load
document.addEventListener('DOMContentLoaded', function () {
    initSearchBox();
    loadContacts();
});
