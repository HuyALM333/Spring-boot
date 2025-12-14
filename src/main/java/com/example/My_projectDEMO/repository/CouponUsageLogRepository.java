package com.example.My_projectDEMO.repository;

import com.example.My_projectDEMO.model.CouponUsageLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CouponUsageLogRepository extends JpaRepository<CouponUsageLog, Long> {
    List<CouponUsageLog> findByCouponIdAndUserId(Long couponId, Long userId);

    Long countByCouponId(Long couponId);

    Long countByCouponIdAndUserId(Long couponId, Long userId);
}
