package com.example.My_projectDEMO.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Model để lưu trữ các hoạt động của Admin
 */
@Entity
@Table(name = "admin_activities")
public class AdminActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "admin_id", nullable = false)
    private User admin; // Admin thực hiện hành động

    @Column(nullable = false, length = 50)
    private String action; // ADD, EDIT, DELETE, VIEW, APPROVE, REJECT

    @Column(nullable = false, length = 100)
    private String entityType; // PRODUCT, USER, ORDER, REVIEW, BANNER, etc.

    @Column(nullable = true)
    private Long entityId; // ID của đối tượng bị tác động

    @Column(length = 500)
    private String description; // Mô tả chi tiết hoạt động

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(length = 50)
    private String ipAddress; // IP của admin

    @Column(length = 20)
    private String status; // SUCCESS, FAILED

    // Constructors
    public AdminActivity() {
        this.createdAt = LocalDateTime.now();
        this.status = "SUCCESS";
    }

    public AdminActivity(User admin, String action, String entityType, Long entityId, String description) {
        this();
        this.admin = admin;
        this.action = action;
        this.entityType = entityType;
        this.entityId = entityId;
        this.description = description;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getAdmin() {
        return admin;
    }

    public void setAdmin(User admin) {
        this.admin = admin;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Helper methods để hiển thị
    public String getActionIcon() {
        return switch (action) {
            case "ADD" -> "fa-plus-circle text-success";
            case "EDIT" -> "fa-edit text-primary";
            case "DELETE" -> "fa-trash text-danger";
            case "APPROVE" -> "fa-check-circle text-success";
            case "REJECT" -> "fa-times-circle text-danger";
            case "VIEW" -> "fa-eye text-info";
            default -> "fa-circle text-secondary";
        };
    }

    public String getActionLabel() {
        return switch (action) {
            case "ADD" -> "Thêm mới";
            case "EDIT" -> "Chỉnh sửa";
            case "DELETE" -> "Xóa";
            case "APPROVE" -> "Phê duyệt";
            case "REJECT" -> "Từ chối";
            case "VIEW" -> "Xem";
            default -> action;
        };
    }
}
