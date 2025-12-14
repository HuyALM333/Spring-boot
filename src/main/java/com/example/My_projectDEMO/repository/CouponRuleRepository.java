package com.example.My_projectDEMO.repository;

import com.example.My_projectDEMO.model.CouponRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CouponRuleRepository extends JpaRepository<CouponRule, Long> {
    List<CouponRule> findByCouponId(Long couponId);
}
