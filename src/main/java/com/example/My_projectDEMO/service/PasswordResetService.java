package com.example.My_projectDEMO.service;

import com.example.My_projectDEMO.model.PasswordResetToken;
import com.example.My_projectDEMO.model.User;
import com.example.My_projectDEMO.repository.PasswordResetTokenRepository;
import com.example.My_projectDEMO.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class PasswordResetService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordResetTokenRepository tokenRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Tạo và gửi mã xác thực reset password
     */
    @Transactional
    public void sendResetCode(String email) {
        // Kiểm tra email có tồn tại không
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (!userOpt.isPresent()) {
            throw new IllegalArgumentException("Email không tồn tại trong hệ thống!");
        }

        // Xóa các token cũ của email này
        tokenRepository.deleteByEmail(email);

        // Tạo mã xác thực 6 số
        String code = generateCode();

        // Lưu token (hiệu lực 15 phút)
        PasswordResetToken token = new PasswordResetToken(
                code,
                email,
                LocalDateTime.now().plusMinutes(15));
        tokenRepository.save(token);

        // Gửi mã qua email
        emailService.sendPasswordResetCode(email, code);
    }

    /**
     * Xác thực mã reset password
     */
    public boolean verifyCode(String email, String code) {
        Optional<PasswordResetToken> tokenOpt = tokenRepository.findByToken(code);

        if (!tokenOpt.isPresent()) {
            throw new IllegalArgumentException("Mã xác thực không đúng!");
        }

        PasswordResetToken token = tokenOpt.get();

        // Kiểm tra email có khớp không
        if (!token.getEmail().equals(email)) {
            throw new IllegalArgumentException("Email không khớp!");
        }

        // Kiểm tra mã đã hết hạn chưa
        if (token.isExpired()) {
            throw new IllegalArgumentException("Mã xác thực đã hết hạn! Vui lòng yêu cầu mã mới.");
        }

        // Kiểm tra mã đã được sử dụng chưa
        if (token.isUsed()) {
            throw new IllegalArgumentException("Mã xác thực đã được sử dụng!");
        }

        return true;
    }

    /**
     * Đặt lại mật khẩu mới
     */
    @Transactional
    public void resetPassword(String email, String token, String newPassword, String confirmPassword) {
        // Kiểm tra mật khẩu khớp
        if (!newPassword.equals(confirmPassword)) {
            throw new IllegalArgumentException("Mật khẩu xác nhận không khớp!");
        }

        // Kiểm tra token
        Optional<PasswordResetToken> tokenOpt = tokenRepository.findByToken(token);
        if (!tokenOpt.isPresent() || tokenOpt.get().isExpired() || tokenOpt.get().isUsed()) {
            throw new IllegalArgumentException("Mã xác thực không hợp lệ!");
        }

        // Kiểm tra user
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (!userOpt.isPresent()) {
            throw new IllegalArgumentException("Người dùng không tồn tại!");
        }

        // Cập nhật mật khẩu
        User user = userOpt.get();
        String encodedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(encodedPassword);
        user.setPasswordHash(encodedPassword);
        userRepository.save(user);

        // Đánh dấu token đã sử dụng
        PasswordResetToken resetToken = tokenOpt.get();
        resetToken.setUsed(true);
        tokenRepository.save(resetToken);
    }

    /**
     * Tạo mã xác thực 6 số ngẫu nhiên
     */
    private String generateCode() {
        return String.format("%06d", new Random().nextInt(999999));
    }
}
