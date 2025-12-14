package com.example.My_projectDEMO.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Session ID để track payment session trước khi tạo Order
    @Column(name = "session_id", unique = true, length = 100)
    private String sessionId;

    // Relationship với Order (nullable vì chỉ set sau khi thanh toán thành công)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    // Provider thanh toán (sử dụng enum PaymentMethod hiện có)
    @Enumerated(EnumType.STRING)
    @Column(name = "provider", nullable = false)
    private PaymentMethod provider;

    // Status thanh toán - ENHANCED cho e-commerce flow
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private PaymentStatus status;

    // Số tiền thanh toán
    @Column(name = "amount", nullable = false)
    private Double amount;

    // ID giao dịch từ provider (bank, momo, etc.)
    @Column(name = "provider_txn_id", length = 255)
    private String providerTxnId;

    // Thông tin khách hàng cho session (trước khi có Order)
    @Column(name = "customer_name", length = 100)
    private String customerName;

    @Column(name = "customer_email", length = 100)
    private String customerEmail;

    @Column(name = "customer_phone", length = 20)
    private String customerPhone;

    @Column(name = "shipping_address", length = 500)
    private String shippingAddress;

    // User reference (có thể null cho guest)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    // Thời gian hết hạn cho payment session
    @Column(name = "expired_at")
    private LocalDateTime expiredAt;

    // Metadata lưu thông tin bổ sung (JSON format) - cart items snapshot
    @Column(name = "metadata", columnDefinition = "TEXT")
    private String metadata;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Enum cho Payment Status - ENHANCED for E-commerce
    public enum PaymentStatus {
        WAITING, // Đang chờ thanh toán (payment session created)
        PENDING, // Đang xử lý thanh toán
        SUCCESS, // Thanh toán thành công (order có thể được tạo)
        FAILED, // Thanh toán thất bại
        EXPIRED, // Hết hạn thanh toán
        CANCELLED // Hủy thanh toán
    }

    // Constructors
    public Payment() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Constructor cho payment session (trước khi có Order)
    public Payment(PaymentMethod provider, Double amount, String customerName,
            String customerEmail, String customerPhone, String shippingAddress) {
        this();
        this.sessionId = java.util.UUID.randomUUID().toString();
        this.provider = provider;
        this.amount = amount;
        this.status = PaymentStatus.WAITING;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
        this.shippingAddress = shippingAddress;
        this.expiredAt = LocalDateTime.now().plusMinutes(15); // 15 phút timeout
    }

    // Constructor cũ (backward compatibility)
    public Payment(Order order, PaymentMethod provider, Double amount) {
        this();
        this.order = order;
        this.provider = provider;
        this.amount = amount;
        this.status = PaymentStatus.PENDING;
    }

    // Business methods
    public boolean isExpired() {
        return expiredAt != null && LocalDateTime.now().isAfter(expiredAt);
    }

    public boolean canBeCompleted() {
        return status == PaymentStatus.WAITING && !isExpired();
    }

    public boolean isSessionPayment() {
        return sessionId != null && order == null;
    }

    public void markSuccess(String providerTxnId) {
        this.status = PaymentStatus.SUCCESS;
        this.providerTxnId = providerTxnId;
        this.updatedAt = LocalDateTime.now();
    }

    public void markFailed(String reason) {
        this.status = PaymentStatus.FAILED;
        this.metadata = reason;
        this.updatedAt = LocalDateTime.now();
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public PaymentMethod getProvider() {
        return provider;
    }

    public void setProvider(PaymentMethod provider) {
        this.provider = provider;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getProviderTxnId() {
        return providerTxnId;
    }

    public void setProviderTxnId(String providerTxnId) {
        this.providerTxnId = providerTxnId;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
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

    // New getters/setters for enhanced payment session
    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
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

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDateTime getExpiredAt() {
        return expiredAt;
    }

    public void setExpiredAt(LocalDateTime expiredAt) {
        this.expiredAt = expiredAt;
    }
}