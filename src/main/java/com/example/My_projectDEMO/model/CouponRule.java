package com.example.My_projectDEMO.model;

import jakarta.persistence.*;


@Entity
@Table(name = "coupon_rules")
public class CouponRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "coupon_id", nullable = false)
    private Coupon coupon;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RuleType ruleType;

    // Giá trị số cho các rule cần số (MIN_ORDER, USAGE_LIMIT_PER_USER,
    // TOTAL_USAGE_LIMIT)
    @Column(name = "numeric_value")
    private Double numericValue;

    // ID của category cho rule CATEGORY_ONLY
    @Column(name = "category_id")
    private Integer categoryId;

    // ID của product cho rule PRODUCT_ONLY
    @Column(name = "product_id")
    private Integer productId;

    // Boolean value cho các rule true/false
    @Column(name = "boolean_value")
    private Boolean booleanValue;

    // Timestamp cho Flash Sale
    @Column(name = "start_time")
    private java.time.LocalDateTime startTime;

    @Column(name = "end_time")
    private java.time.LocalDateTime endTime;

    public enum RuleType {
        MIN_ORDER("Áp dụng đơn từ tối thiểu X"),
        CATEGORY_ONLY("Áp dụng cho danh mục Y"),
        PRODUCT_ONLY("Áp dụng cho sản phẩm Z"),
        ONE_TIME_PER_USER("Chỉ dùng 1 lần / user"),
        TOTAL_USAGE_LIMIT("Chỉ dùng tổng X lần"),
        NEW_CUSTOMER_ONLY("Chỉ cho khách mới"),
        VIP_ONLY("Chỉ cho tài khoản VIP"),
        FLASH_SALE_TIME("Chỉ áp dụng trong thời gian Flash Sale");

        private final String description;

        RuleType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // Constructors
    public CouponRule() {
    }

    public CouponRule(Coupon coupon, RuleType ruleType) {
        this.coupon = coupon;
        this.ruleType = ruleType;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Coupon getCoupon() {
        return coupon;
    }

    public void setCoupon(Coupon coupon) {
        this.coupon = coupon;
    }

    public RuleType getRuleType() {
        return ruleType;
    }

    public void setRuleType(RuleType ruleType) {
        this.ruleType = ruleType;
    }

    public Double getNumericValue() {
        return numericValue;
    }

    public void setNumericValue(Double numericValue) {
        this.numericValue = numericValue;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public Boolean getBooleanValue() {
        return booleanValue;
    }

    public void setBooleanValue(Boolean booleanValue) {
        this.booleanValue = booleanValue;
    }

    public java.time.LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(java.time.LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public java.time.LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(java.time.LocalDateTime endTime) {
        this.endTime = endTime;
    }
}
