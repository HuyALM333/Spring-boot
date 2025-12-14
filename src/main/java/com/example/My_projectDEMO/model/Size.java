package com.example.My_projectDEMO.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "size")
public class Size {
    @Id
    @Column(name = "id_size")
    private String idSize;

    @Column(name = "size_name")
    private String sizeName;

    // Getters and Setters
    public String getIdSize() {
        return idSize;
    }

    public void setIdSize(String idSize) {
        this.idSize = idSize;
    }

    // Alias method for compatibility
    public String getId() {
        return idSize;
    }

    public String getSizeName() {
        return sizeName;
    }

    public void setSizeName(String sizeName) {
        this.sizeName = sizeName;
    }

}
