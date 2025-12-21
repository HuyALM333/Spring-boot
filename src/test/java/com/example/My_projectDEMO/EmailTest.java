package com.example.My_projectDEMO;

import com.example.My_projectDEMO.service.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailTest {

    @Autowired
    private EmailService emailService;

    @Test
    public void testSendEmail() {
        try {
            // THAY ĐỔI email này thành email của bạn để test
            String testEmail = "your-test-email@gmail.com";

            emailService.sendPasswordResetCode(testEmail, "123456");

            System.out.println("✅ Gửi email thành công đến: " + testEmail);
            System.out.println("📧 Kiểm tra hộp thư inbox của bạn!");
        } catch (Exception e) {
            System.err.println("❌ Lỗi gửi email: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
