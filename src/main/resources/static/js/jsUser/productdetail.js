
// Biến lưu trạng thái lựa chọn
let selectedColor = null;
let selectedSize = null;

// Hàm chọn màu
function selectColor(button) {
    // Bỏ class selected khỏi tất cả color buttons
    document.querySelectorAll('.color-item').forEach(btn => {
        btn.classList.remove('selected');
    });

    // Thêm class selected cho button được chọn
    button.classList.add('selected');

    // Lưu màu được chọn
    selectedColor = {
        id: button.getAttribute('data-color-id'),
        name: button.textContent.trim()
    };

    // Ẩn thông báo lỗi
    document.getElementById('colorError').style.display = 'none';

    console.log('Selected color:', selectedColor);
}

// Hàm chọn size
function selectSize(button) {
    // Bỏ class selected khỏi tất cả size buttons
    document.querySelectorAll('.size-item').forEach(btn => {
        btn.classList.remove('selected');
    });

    // Thêm class selected cho button được chọn
    button.classList.add('selected');

    // Lưu size được chọn
    selectedSize = {
        name: button.getAttribute('data-size'),
        value: button.textContent.trim()
    };

    // Ẩn thông báo lỗi
    document.getElementById('sizeError').style.display = 'none';

    console.log('Selected size:', selectedSize);
}

// Hàm validate và thêm vào giỏ hàng
function addToCart(event) {
    let isValid = true;

    // Kiểm tra màu sắc
    if (!selectedColor) {
        document.getElementById('colorError').style.display = 'block';
        isValid = false;
    }

    // Kiểm tra size
    if (!selectedSize) {
        document.getElementById('sizeError').style.display = 'block';
        isValid = false;
    }

    if (!isValid) {
        event.preventDefault(); // Ngăn form submit
        return false;
    }

    // Cập nhật hidden inputs với thông tin variant
    const quantity = document.getElementById('quantity').value;
    document.getElementById('quantityInput').value = quantity;
    document.getElementById('variantColorInput').value = selectedColor.id;
    document.getElementById('variantSizeInput').value = selectedSize.name;
    document.getElementById('colorNameInput').value = selectedColor.name;
    document.getElementById('sizeNameInput').value = selectedSize.value;

    // Cho phép form submit
    return true;
}

// Gắn sự kiện cho nút thêm vào giỏ hàng
document.addEventListener('DOMContentLoaded', function () {
    const addToCartForm = document.getElementById('addToCartForm');
    if (addToCartForm) {
        addToCartForm.addEventListener('submit', addToCart);
    }

    // Đồng bộ quantity input với hidden field
    const quantityInput = document.getElementById('quantity');
    const quantityHidden = document.getElementById('quantityInput');

    if (quantityInput && quantityHidden) {
        quantityInput.addEventListener('input', function () {
            quantityHidden.value = this.value;
        });
    }

    // Xử lý nút tăng/giảm số lượng
    const decreaseBtn = document.getElementById('decreaseQuantity');
    const increaseBtn = document.getElementById('increaseQuantity');

    if (decreaseBtn) {
        decreaseBtn.addEventListener('click', function () {
            let currentValue = parseInt(quantityInput.value) || 1;
            if (currentValue > 1) {
                currentValue--;
                quantityInput.value = currentValue;
                quantityHidden.value = currentValue;
            }
        });
    }

    if (increaseBtn) {
        increaseBtn.addEventListener('click', function () {
            let currentValue = parseInt(quantityInput.value) || 1;
            let maxValue = parseInt(quantityInput.getAttribute('max')) || 999;
            if (currentValue < maxValue) {
                currentValue++;
                quantityInput.value = currentValue;
                quantityHidden.value = currentValue;
            }
        });
    }
});
