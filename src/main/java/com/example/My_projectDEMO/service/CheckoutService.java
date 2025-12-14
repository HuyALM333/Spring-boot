package com.example.My_projectDEMO.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.My_projectDEMO.repository.ProductRepository;
import com.example.My_projectDEMO.repository.UserRepository;
import com.example.My_projectDEMO.repository.CouponRepository;
import com.example.My_projectDEMO.repository.CouponRuleRepository;
import com.example.My_projectDEMO.repository.CouponUsageLogRepository;

import jakarta.servlet.http.HttpSession;

import com.example.My_projectDEMO.repository.OrderRepository;
import com.example.My_projectDEMO.model.*;

@Service
public class CheckoutService {

    @Autowired
    private OrderRepository orderRepo;
    @Autowired
    private ProductRepository productRepo;
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private CartService cartService;
    @Autowired
    private com.example.My_projectDEMO.repository.VariantRepository variantRepository;

    @Transactional
    public Long processOrder(HttpSession session, Long userId, List<CartItem> items,
            String customerName, String email, String phone, String address,
            PaymentMethod paymentMethod, Long couponId, Double discountAmount) {

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Giỏ hàng rỗng");
        }

        // Tạo Order PENDING - chưa confirm, chờ thanh toán thành công
        Order order = new Order();

        if (userId != null) {
            userRepo.findById(userId).ifPresent(order::setUser);
        }

        // Order ban đầu ở trạng thái PENDING - chờ thanh toán
        order.setOrderStatus(Order.OrderStatus.PENDING);
        order.setPaymentMethod(Order.PaymentMethod.convertFromOld(paymentMethod));
        order.setShippingAddress(address);
        order.setShippingFee(30000.0);

        // Áp dụng coupon nếu có
        if (couponId != null && discountAmount != null && discountAmount > 0) {
            Optional<Coupon> couponOpt = couponRepository.findById(couponId);
            if (couponOpt.isPresent()) {
                order.setCoupon(couponOpt.get());
                order.setDiscountAmount(discountAmount);
            } else {
                order.setDiscountAmount(0.0);
            }
        } else {
            order.setDiscountAmount(0.0);
        }

        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());

        // Set customer info từ form
        order.setCustomerName(customerName);
        order.setCustomerEmail(email);
        order.setCustomerPhone(phone);

        // Tạo OrderItems và tính tổng tiền
        double totalAmount = 0.0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cartItem : items) {
            Product product = productRepo.findById(cartItem.getProduct().getId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Sản phẩm không tồn tại: " + cartItem.getProduct().getName()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setUnitPrice(cartItem.getPriceAtAdd());
            orderItem.setSubtotal(cartItem.getPriceAtAdd() * cartItem.getQuantity());

            // Lưu thông tin variant (màu sắc, size) từ cart item
            orderItem.setVariantColor(cartItem.getVariantColor());
            orderItem.setVariantSize(cartItem.getVariantSize());

            // Tìm và link Variant entity nếu sản phẩm có variant
            if (cartItem.getVariantColor() != null || cartItem.getVariantSize() != null) {
                Optional<Variant> variantOpt = variantRepository.findByProductAndColorAndSize(
                        product.getId(),
                        cartItem.getVariantColor(),
                        cartItem.getVariantSize());

                if (variantOpt.isPresent()) {
                    Variant variant = variantOpt.get();
                    orderItem.setVariant(variant);

                    // Validate stock tại thời điểm tạo order (chưa trừ, chỉ check)
                    if (!variant.hasEnoughStock(cartItem.getQuantity())) {
                        throw new RuntimeException(
                                String.format("Sản phẩm '%s' variant '%s' không đủ tồn kho. Hiện có: %d, yêu cầu: %d",
                                        product.getName(),
                                        variant.getVariantName(),
                                        variant.getStock(),
                                        cartItem.getQuantity()));
                    }

                    System.out.println("Linked OrderItem to Variant: " + variant.getVariantName() +
                            " (Stock: " + variant.getStock() + ")");
                } else {
                    System.out.println("WARNING: Variant not found for product " + product.getId() +
                            " with color=" + cartItem.getVariantColor() +
                            ", size=" + cartItem.getVariantSize());
                }
            }

            orderItems.add(orderItem);
            totalAmount += orderItem.getSubtotal();
        }

        // Tính tổng tiền cuối cùng (đã trừ discount nếu có)
        double finalTotal = totalAmount + order.getShippingFee() - order.getDiscountAmount();
        order.setTotalAmount(finalTotal);
        order.setItems(orderItems);

        // Lưu Order PENDING - KHÔNG trừ tồn kho, KHÔNG xóa cart
        order = orderRepo.save(order);
        return order.getId();
    }

    /**
     * Xóa các items đã xử lý khỏi cart bằng cách xóa từng item qua CartService
     * Cập nhật để nhận OrderItems thay vì CartItems
     */
    @Transactional
    public void removeProcessedItemsFromCart(HttpSession session, Long userId, List<OrderItem> orderItems) {
        // Xóa từng item đã thanh toán
        for (OrderItem item : orderItems) {
            cartService.remove(Long.valueOf(item.getProduct().getId()), session, userId);
        }
    }

    /**
     * Lấy thông tin đơn hàng theo ID
     */
    public Optional<Order> getOrderById(Long orderId) {
        return orderRepo.findById(orderId);
    }

    /**
     * Tìm đơn hàng theo order number (dùng cho webhook)
     */
    public Order findByOrderNumber(String orderNumber) {
        return orderRepo.findByOrderNumber(orderNumber);
    }

    /**
     * Lấy danh sách đơn hàng của user
     */
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepo.findAll(); // Tạm thời trả về tất cả, TODO: implement filter by user
    }

    /**
     * Lấy tất cả đơn hàng cho admin
     */
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    /**
     * Cập nhật trạng thái đơn hàng
     * TỰ ĐỘNG restore stock nếu order chuyển sang CANCELLED hoặc REFUNDED
     */
    @Transactional
    public void updateOrderStatus(Long orderId, Order.OrderStatus newStatus) {
        Optional<Order> orderOpt = orderRepo.findById(orderId);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            Order.OrderStatus oldStatus = order.getOrderStatus();

            // Cập nhật status
            order.setOrderStatus(newStatus);
            order.setUpdatedAt(LocalDateTime.now());
            orderRepo.save(order);

            // TỰ ĐỘNG restore stock nếu đơn hàng bị hủy/hoàn tiền
            if ((newStatus == Order.OrderStatus.CANCELLED || newStatus == Order.OrderStatus.REFUNDED) &&
                    (oldStatus == Order.OrderStatus.CONFIRMED ||
                            oldStatus == Order.OrderStatus.PROCESSING ||
                            oldStatus == Order.OrderStatus.SHIPPING)) {

                System.out.println("[AUTO RESTORE] Order #" + orderId + " status changed from " +
                        oldStatus + " to " + newStatus + ". Restoring stock...");
                restoreStockAfterCancellation(orderId);
            }
        }
    }

    /**
     * Cập nhật tồn kho sau khi thanh toán thành công
     * CHỈ gọi method này KHI THANH TOÁN THÀNH CÔNG
     * 
     * Logic:
     * - Nếu OrderItem có Variant: trừ stock từ Variant
     * - Nếu không có Variant: trừ stock từ Product
     */
    @Transactional
    public void updateStockAfterPayment(Long orderId) {
        Optional<Order> orderOpt = orderRepo.findById(orderId);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();

            for (OrderItem item : order.getItems()) {
                // Nếu có variant, trừ stock từ variant
                if (item.getVariant() != null) {
                    Variant variant = item.getVariant();

                    // Double-check stock (lock pessimistic nếu cần)
                    variant = variantRepository.findById(variant.getId())
                            .orElseThrow(() -> new RuntimeException("Variant không tồn tại"));

                    // Giảm stock variant
                    variant.decreaseStock(item.getQuantity());
                    variantRepository.save(variant);

                    System.out.println("[STOCK] Decreased variant stock: " + variant.getVariantName() +
                            " | Product: " + item.getProduct().getName() +
                            " | Quantity: -" + item.getQuantity() +
                            " | Remaining: " + variant.getStock());

                } else {
                    // Không có variant, trừ stock từ product (fallback cho sản phẩm không có
                    // variant)
                    Optional<Product> productOpt = productRepo.findById(item.getProduct().getId());
                    if (productOpt.isPresent()) {
                        Product product = productOpt.get();
                        int newQuantity = product.getQuantity() - item.getQuantity();

                        if (newQuantity < 0) {
                            throw new RuntimeException("Không đủ tồn kho cho sản phẩm: " + product.getName());
                        }

                        product.setQuantity(newQuantity);
                        productRepo.save(product);

                        System.out.println("[STOCK] Decreased product stock: " + product.getName() +
                                " | Quantity: -" + item.getQuantity() +
                                " | Remaining: " + newQuantity);
                    }
                }
            }
        }
    }

    /**
     * Hoàn trả tồn kho khi hủy đơn hàng hoặc return
     * Gọi khi order status chuyển sang CANCELLED hoặc REFUNDED
     */
    @Transactional
    public void restoreStockAfterCancellation(Long orderId) {
        Optional<Order> orderOpt = orderRepo.findById(orderId);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();

            // Chỉ restore stock nếu order đã confirmed (tức là đã trừ stock trước đó)
            if (order.getOrderStatus() == Order.OrderStatus.CONFIRMED ||
                    order.getOrderStatus() == Order.OrderStatus.PROCESSING ||
                    order.getOrderStatus() == Order.OrderStatus.SHIPPING) {

                for (OrderItem item : order.getItems()) {
                    // Nếu có variant, hoàn trả stock cho variant
                    if (item.getVariant() != null) {
                        Variant variant = variantRepository.findById(item.getVariant().getId())
                                .orElseThrow(() -> new RuntimeException("Variant không tồn tại"));

                        variant.increaseStock(item.getQuantity());
                        variantRepository.save(variant);

                        System.out.println("[STOCK RESTORE] Increased variant stock: " + variant.getVariantName() +
                                " | Product: " + item.getProduct().getName() +
                                " | Quantity: +" + item.getQuantity() +
                                " | New total: " + variant.getStock());

                    } else {
                        // Không có variant, hoàn trả stock cho product
                        Optional<Product> productOpt = productRepo.findById(item.getProduct().getId());
                        if (productOpt.isPresent()) {
                            Product product = productOpt.get();
                            product.setQuantity(product.getQuantity() + item.getQuantity());
                            productRepo.save(product);

                            System.out.println("[STOCK RESTORE] Increased product stock: " + product.getName() +
                                    " | Quantity: +" + item.getQuantity() +
                                    " | New total: " + product.getQuantity());
                        }
                    }
                }
            }
        }
    }

    /**
     * Xóa cart sau khi thanh toán thành công
     * Sử dụng thông tin order để xóa các item tương ứng khỏi cart
     */
    @Transactional
    public void clearCartAfterSuccessfulPayment(Order order) {
        if (order.getUser() != null) {
            // Xóa cart cho user đã đăng nhập
            Long userId = order.getUser().getId();

            // Lấy tất cả OrderItems để xóa tương ứng khỏi cart
            for (OrderItem orderItem : order.getItems()) {
                try {
                    cartService.remove(Long.valueOf(orderItem.getProduct().getId()), null, userId);
                } catch (Exception e) {
                    System.out.println("Warning: Could not remove product " +
                            orderItem.getProduct().getId() + " from cart: " + e.getMessage());
                }
            }
        }
        // Note: Guest user cart cần được xử lý thông qua session mapping
    }

    // ===================== COUPON FUNCTIONS =====================

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private CouponRuleRepository couponRuleRepository;

    @Autowired
    private CouponRuleEngine ruleEngine;

    @Autowired
    private CouponUsageLogRepository usageLogRepository;

    /**
     * Áp dụng coupon vào order
     */
    @Transactional
    public Order applyCoupon(Order order, User user, String couponCode) {
        // 1. Load Coupon
        Coupon coupon = couponRepository.findByCode(couponCode)
                .orElseThrow(() -> new RuntimeException("Mã giảm giá không tồn tại"));

        // 2. Validate cơ bản
        validateBasicCoupon(coupon);

        // 3. Load tất cả rules của coupon
        List<CouponRule> rules = couponRuleRepository.findByCouponId(coupon.getId());

        // 4. Chạy qua từng rule
        ruleEngine.validateAllRules(order, user, rules);

        // 5. Tính discount
        double discount = calculateDiscount(order, coupon);

        // 6. Áp dụng vào order
        order.setCoupon(coupon);
        order.setDiscountAmount(discount);
        order.setTotalAmount(order.getTotalAmount() - discount);

        // 7. Lưu order
        orderRepo.save(order);

        // 8. Ghi log sử dụng (usedCount sẽ được tính từ CouponUsageLog, không cần tăng
        // thủ công)
        logCouponUsage(coupon, user, order, discount);

        return order;
    }

    /**
     * Validate coupon cơ bản (active, thời gian, limit)
     */
    private void validateBasicCoupon(Coupon coupon) {
        if (coupon.getActive() != Active.ON) {
            throw new RuntimeException("Mã giảm giá không còn hiệu lực");
        }

        LocalDateTime now = LocalDateTime.now();
        if (coupon.getStartsAt() != null && now.isBefore(coupon.getStartsAt())) {
            throw new RuntimeException("Mã giảm giá chưa đến thời gian sử dụng");
        }
        if (coupon.getEndsAt() != null && now.isAfter(coupon.getEndsAt())) {
            throw new RuntimeException("Mã giảm giá đã hết hạn");
        }

        // Đếm số lượt đã dùng từ CouponUsageLog thay vì usedCount
        if (coupon.getUsageLimit() != null && coupon.getUsageLimit() > 0) {
            Long actualUsedCount = usageLogRepository.countByCouponId(coupon.getId());
            if (actualUsedCount >= coupon.getUsageLimit()) {
                throw new RuntimeException("Mã giảm giá đã hết lượt sử dụng");
            }
        }
    }

    /**
     * Tính discount dựa vào type của coupon
     */
    private double calculateDiscount(Order order, Coupon coupon) {
        double discount = 0.0;

        switch (coupon.getType()) {
            case PERCENT:
                discount = order.getTotalAmount() * (coupon.getValue() / 100.0);
                break;

            case FIXED:
                discount = coupon.getValue();
                break;

            case FREE_SHIPPING:
                discount = order.getShippingFee() != null ? order.getShippingFee() : 0.0;
                break;

            default:
                discount = 0.0;
        }

        return Math.min(discount, order.getTotalAmount());
    }

    /**
     * Ghi log sử dụng coupon
     */
    private void logCouponUsage(Coupon coupon, User user, Order order, double discountAmount) {
        CouponUsageLog log = new CouponUsageLog();
        log.setCoupon(coupon);
        log.setUser(user);
        log.setOrder(order);
        log.setDiscountAmount(discountAmount);
        usageLogRepository.save(log);
    }

    /**
     * Kiểm tra xem user có thể dùng coupon này không
     */
    public boolean canUseCoupon(Order order, User user, String couponCode) {
        try {
            Coupon coupon = couponRepository.findByCode(couponCode)
                    .orElseThrow(() -> new RuntimeException("Mã không tồn tại"));

            validateBasicCoupon(coupon);

            List<CouponRule> rules = couponRuleRepository.findByCouponId(coupon.getId());
            ruleEngine.validateAllRules(order, user, rules);

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Xóa guest cart sau khi thanh toán thành công
     */
    @Transactional
    public void clearGuestCartAfterSuccessfulPayment(Order order, HttpSession session) {
        if (order.getUser() == null) {
            // Xóa cart cho guest user
            for (OrderItem orderItem : order.getItems()) {
                try {
                    cartService.remove(Long.valueOf(orderItem.getProduct().getId()), session, null);
                } catch (Exception e) {
                    System.out.println("Warning: Could not remove product " +
                            orderItem.getProduct().getId() + " from guest cart: " + e.getMessage());
                }
            }
        }
    }

    /**
     * Ghi log sử dụng coupon khi thanh toán thành công
     */
    @Transactional
    public void logCouponUsageForOrder(Order order) {
        if (order.getCoupon() != null && order.getDiscountAmount() != null && order.getDiscountAmount() > 0) {
            try {
                CouponUsageLog log = new CouponUsageLog();
                log.setCoupon(order.getCoupon());
                log.setUser(order.getUser());
                log.setOrder(order);
                log.setDiscountAmount(order.getDiscountAmount());
                usageLogRepository.save(log);

                System.out
                        .println("Logged coupon usage: " + order.getCoupon().getCode() + " for order " + order.getId());
            } catch (Exception e) {
                System.err.println("Error logging coupon usage: " + e.getMessage());
            }
        }
    }
}
