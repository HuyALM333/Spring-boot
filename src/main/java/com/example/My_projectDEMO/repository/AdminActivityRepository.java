package com.example.My_projectDEMO.repository;

import com.example.My_projectDEMO.model.AdminActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AdminActivityRepository extends JpaRepository<AdminActivity, Long> {

    // Lấy hoạt động gần nhất
    List<AdminActivity> findTop20ByOrderByCreatedAtDesc();

    // Lấy hoạt động theo admin
    List<AdminActivity> findByAdminIdOrderByCreatedAtDesc(Long adminId);

    // Lấy hoạt động theo loại entity
    List<AdminActivity> findByEntityTypeOrderByCreatedAtDesc(String entityType);

    // Lấy hoạt động theo khoảng thời gian
    List<AdminActivity> findByCreatedAtBetweenOrderByCreatedAtDesc(
            LocalDateTime startDate,
            LocalDateTime endDate);

    // Đếm hoạt động hôm nay
    @Query("SELECT COUNT(a) FROM AdminActivity a WHERE a.createdAt >= CURRENT_DATE AND a.createdAt < CURRENT_DATE + 1 DAY")
    long countTodayActivities();

    // Đếm hoạt động theo action
    long countByAction(String action);
}
