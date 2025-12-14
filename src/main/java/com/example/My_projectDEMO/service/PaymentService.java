package com.example.My_projectDEMO.service;

import com.example.My_projectDEMO.model.Payment;
import com.example.My_projectDEMO.model.Payment.PaymentStatus;
import com.example.My_projectDEMO.model.Order;
import com.example.My_projectDEMO.model.PaymentMethod;
import com.example.My_projectDEMO.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    // Tạo payment mới
    public Payment createPayment(Order order, PaymentMethod method, Double amount) {
        Payment payment = new Payment(order, method, amount);
        return paymentRepository.save(payment);
    }

    // Lấy payment theo order ID
    public Optional<Payment> getPaymentByOrderId(Long orderId) {
        return paymentRepository.findByOrderId(orderId);
    }

    // Cập nhật status payment - Gộp 2 methods thành 1
    public Payment updatePaymentStatus(Long orderId, PaymentStatus status, String txnId) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment không tìm thấy cho Order ID: " + orderId));

        payment.setStatus(status);
        if (txnId != null) {
            payment.setProviderTxnId(txnId);
        }
        return paymentRepository.save(payment);
    }

    // Mock thanh toán thành công
    public Payment mockPaymentSuccess(Long orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment không tìm thấy"));

        payment.setStatus(PaymentStatus.SUCCESS);
        payment.setProviderTxnId("MOCK_SUCCESS_" + System.currentTimeMillis());
        payment.setMetadata("{\"type\":\"mock\",\"result\":\"success\"}");
        return paymentRepository.save(payment);
    }

    // Mock thanh toán thất bại
    public Payment mockPaymentFailed(Long orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment không tìm thấy"));

        payment.setStatus(PaymentStatus.FAILED);
        payment.setProviderTxnId("MOCK_FAILED_" + System.currentTimeMillis());
        payment.setMetadata("{\"type\":\"mock\",\"result\":\"failed\",\"reason\":\"User cancelled\"}");
        return paymentRepository.save(payment);
    }
}