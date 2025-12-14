package com.example.My_projectDEMO.repository;

import com.example.My_projectDEMO.model.Payment;
import com.example.My_projectDEMO.model.Payment.PaymentStatus;
import com.example.My_projectDEMO.model.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Tìm payment theo order ID
    Optional<Payment> findByOrderId(Long orderId);

    // Tìm payments theo status
    List<Payment> findByStatus(PaymentStatus status);

    // Tìm payments theo provider
    List<Payment> findByProvider(PaymentMethod provider);

    // Tìm payment theo provider transaction ID
    Optional<Payment> findByProviderTxnId(String providerTxnId);

    // Tìm payments của một user
    @Query("SELECT p FROM Payment p WHERE p.order.user.id = :userId ORDER BY p.createdAt DESC")
    List<Payment> findByUserId(Long userId);

    // Đếm số payment theo status
    long countByStatus(PaymentStatus status);
}