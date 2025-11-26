package com.example.My_projectDEMO.model;

import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class ProductDetailID implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    private int productId;
    private String idColor;
    private String idSize;

    // Hàm không đối số
    public ProductDetailID() {
    }

    // Hàm có đối số
    public ProductDetailID(int productId, String idColor, String idSize) {
        this.productId = productId;
        this.idColor = idColor;
        this.idSize = idSize;
    }

    // Getters and Setters
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getIdColor() {
        return idColor;
    }

    public void setIdColor(String idColor) {
        this.idColor = idColor;
    }

    public String getIdSize() {
        return idSize;
    }

    public void setIdSize(String idSize) {
        this.idSize = idSize;
    }

    // Override Equals

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        ProductDetailID that = (ProductDetailID) obj;
        return productId == that.productId &&
                idColor.equals(that.idColor) &&
                idSize.equals(that.idSize);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, idColor, idSize);
    }
}
