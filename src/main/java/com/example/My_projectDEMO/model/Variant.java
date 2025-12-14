package com.example.My_projectDEMO.model;

import jakarta.persistence.*;

@Entity
@Table(name = "variants")
public class Variant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String variantName;
    private Double price;
    private Integer stock;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
    
    // Soft delete: true = active, false = disabled/deleted
    @Column(name = "active", columnDefinition = "BOOLEAN DEFAULT true")
    private Boolean active = true;

    public Variant() {
    }

    public Variant(String variantName, Double price, Integer stock, Product product) {
        this.variantName = variantName;
        this.price = price;
        this.stock = stock;
        this.product = product;
        this.active = true;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVariantName() {
        return variantName;
    }

    public void setVariantName(String variantName) {
        this.variantName = variantName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
    
    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    // Business logic methods
    
    /**
     * Kiểm tra variant có đang active không
     */
    public boolean isActive() {
        return this.active != null && this.active;
    }
    
    /**
     * Soft delete - khóa variant thay vì xóa
     */
    public void deactivate() {
        this.active = false;
    }
    
    /**
     * Kích hoạt lại variant
     */
    public void activate() {
        this.active = true;
    }
    
    /**
     * Kiểm tra có đủ tồn kho không
     */
    public boolean hasEnoughStock(int requestedQuantity) {
        return this.stock != null && this.stock >= requestedQuantity;
    }

    /**
     * Giảm tồn kho (sử dụng khi đặt hàng)
     */
    public void decreaseStock(int quantity) {
        if (!hasEnoughStock(quantity)) {
            throw new RuntimeException("Không đủ tồn kho cho variant: " + this.variantName + 
                                     ". Hiện có: " + this.stock + ", yêu cầu: " + quantity);
        }
        this.stock -= quantity;
    }

    /**
     * Tăng tồn kho (sử dụng khi hủy/hoàn hàng)
     */
    public void increaseStock(int quantity) {
        if (this.stock == null) {
            this.stock = 0;
        }
        this.stock += quantity;
    }
}
