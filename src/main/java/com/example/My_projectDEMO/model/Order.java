package com.example.My_projectDEMO.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Order number duy nhất cho tracking
    @Column(name = "order_number", unique = true, length = 50)
    private String orderNumber;

    // Liên kết với User (nullable cho guest orders)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    // Reference tới Payment session đã thành công
    @Column(name = "payment_session_id")
    private Long paymentSessionId;

    // Customer info (snapshot từ payment session)
    @Column(name = "customer_name", length = 100)
    private String customerName;

    @Column(name = "customer_email", length = 100)
    private String customerEmail;

    @Column(name = "customer_phone", length = 20)
    private String customerPhone;

    private Double totalAmount;
    private Double shippingFee;
    private Double discountAmount;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    // Enhanced OrderStatus cho e-commerce
    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    private String shippingAddress; // lưu trực tiếp địa chỉ

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "coupon_id")
    private Coupon coupon;

    // Soft delete - không xóa đơn hàng mà chỉ ẩn đi để phục vụ báo cáo
    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false;

    // Enum definitions cho e-commerce business rules
    public enum OrderStatus {
        PENDING("Chờ thanh toán"), // Order mới tạo chờ payment
        CONFIRMED("Đã xác nhận"), // Order được tạo sau payment success
        PROCESSING("Đang xử lý"), // Shop đang chuẩn bị hàng
        SHIPPING("Đang giao hàng"), // Đơn hàng đang vận chuyển
        DELIVERED("Đã giao hàng"), // Giao hàng thành công
        CANCELLED("Đã hủy"), // Hủy đơn hàng
        REFUNDED("Đã hoàn tiền"); // Đã hoàn tiền

        private final String description;

        OrderStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }

        // Business logic methods
        public boolean canBeCancelled() {
            return this == PENDING || this == CONFIRMED || this == PROCESSING;
        }

        public boolean canBeShipped() {
            return this == PROCESSING;
        }

        public boolean isCompleted() {
            return this == DELIVERED || this == CANCELLED || this == REFUNDED;
        }
    }

    public enum PaymentMethod {
        CREDIT_CARD("Thẻ tín dụng"),
        DEBIT_CARD("Thẻ ghi nợ"),
        BANK_TRANSFER("Chuyển khoản ngân hàng"),
        E_WALLET("Ví điện tử"),
        COD("Thanh toán khi nhận hàng"),
        INSTALLMENT("Trả góp");

        private final String description;

        PaymentMethod(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }

        // Business logic methods
        public boolean requiresOnlinePayment() {
            return this != COD;
        }

        public boolean supportsRefund() {
            return this != COD; // COD không hỗ trợ hoàn tiền trực tuyến
        }

        // Convert từ PaymentMethod cũ sang PaymentMethod mới
        public static PaymentMethod convertFromOld(com.example.My_projectDEMO.model.PaymentMethod oldMethod) {
            switch (oldMethod) {
                case COD:
                    return COD;
                case BANKING:
                    return BANK_TRANSFER;
                case VNPAY:
                    return E_WALLET;
                default:
                    return BANK_TRANSFER;
            }
        }
    }

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items = new ArrayList<>();

    // Constructors
    public Order() {
    }

    // Constructor để tạo Order từ Payment session thành công
    public Order(Payment paymentSession, User user) {
        this.user = user;
        this.paymentSessionId = paymentSession.getId();
        this.customerName = paymentSession.getCustomerName();
        this.customerEmail = paymentSession.getCustomerEmail();
        this.customerPhone = paymentSession.getCustomerPhone();
        this.shippingAddress = paymentSession.getShippingAddress(); // Sử dụng shippingAddress thay vì customerAddress
        this.totalAmount = paymentSession.getAmount();
        this.paymentMethod = convertFromPaymentProvider(paymentSession.getProvider()); // Sử dụng provider thay vì
                                                                                       // paymentMethod
        this.orderStatus = OrderStatus.PENDING;
        this.shippingFee = 0.0;
        this.discountAmount = 0.0;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.orderNumber = generateOrderNumber();
    }

    // Business methods cho e-commerce flow
    private String generateOrderNumber() {
        return "ORD" + System.currentTimeMillis();
    }

    // Convert từ PaymentMethod của Payment sang PaymentMethod của Order
    private PaymentMethod convertFromPaymentProvider(com.example.My_projectDEMO.model.PaymentMethod paymentProvider) {
        switch (paymentProvider) {
            case COD:
                return PaymentMethod.COD;
            case BANKING:
                return PaymentMethod.BANK_TRANSFER;
            case VNPAY:
                return PaymentMethod.E_WALLET;
            default:
                return PaymentMethod.BANK_TRANSFER;
        }
    }

    public void addItem(OrderItem item) {
        if (items == null) {
            items = new ArrayList<>();
        }
        items.add(item);
        item.setOrder(this);
    }

    public void removeItem(OrderItem item) {
        if (items != null) {
            items.remove(item);
            item.setOrder(null);
        }
    }

    public Double calculateSubtotal() {
        return items.stream()
                .mapToDouble(item -> item.getUnitPrice() * item.getQuantity())
                .sum();
    }

    public Double calculateGrandTotal() {
        Double subtotal = calculateSubtotal();
        Double shipping = shippingFee != null ? shippingFee : 0.0;
        Double discount = discountAmount != null ? discountAmount : 0.0;
        return subtotal + shipping - discount;
    }

    public boolean canBeCancelled() {
        return orderStatus != null && orderStatus.canBeCancelled();
    }

    public boolean canBeShipped() {
        return orderStatus != null && orderStatus.canBeShipped();
    }

    public boolean isCompleted() {
        return orderStatus != null && orderStatus.isCompleted();
    }

    public void markAsProcessing() {
        if (orderStatus == OrderStatus.CONFIRMED) {
            this.orderStatus = OrderStatus.PROCESSING;
            this.updatedAt = LocalDateTime.now();
        }
    }

    public void markAsShipping() {
        if (canBeShipped()) {
            this.orderStatus = OrderStatus.SHIPPING;
            this.updatedAt = LocalDateTime.now();
        }
    }

    public void markAsDelivered() {
        if (orderStatus == OrderStatus.SHIPPING) {
            this.orderStatus = OrderStatus.DELIVERED;
            this.updatedAt = LocalDateTime.now();
        }
    }

    public void cancel() {
        if (canBeCancelled()) {
            this.orderStatus = OrderStatus.CANCELLED;
            this.updatedAt = LocalDateTime.now();
        }
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (orderNumber == null) {
            orderNumber = generateOrderNumber();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Long getPaymentSessionId() {
        return paymentSessionId;
    }

    public void setPaymentSessionId(Long paymentSessionId) {
        this.paymentSessionId = paymentSessionId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getShippingFee() {
        return shippingFee;
    }

    public void setShippingFee(Double shippingFee) {
        this.shippingFee = shippingFee;
    }

    public Double getDiscountAmount() {
        return discountAmount;
    }

    public Coupon getCoupon() {
        return coupon;
    }

    public void setCoupon(Coupon coupon) {
        this.coupon = coupon;
    }

    public void setDiscountAmount(Double discountAmount) {
        this.discountAmount = discountAmount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    // Alias method for backward compatibility
    public List<OrderItem> getOrderItems() {
        return items;
    }

}
