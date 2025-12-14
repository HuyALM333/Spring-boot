package com.example.My_projectDEMO.repository;

import org.springframework.stereotype.Repository;
import com.example.My_projectDEMO.model.Coupon;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CouponRepository extends JpaRepository<Coupon, Long> {
    Optional<Coupon> findByCode(String code);
}
