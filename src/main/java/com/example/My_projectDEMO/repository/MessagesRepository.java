package com.example.My_projectDEMO.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.My_projectDEMO.model.Messages;
import java.util.List;

@Repository
public interface MessagesRepository extends JpaRepository<Messages, Long> {
    // Tìm tin nhắn theo sender (người gửi)
    List<Messages> findBySenderId(Long senderId);

    // Lấy tất cả tin nhắn, sắp xếp theo thời gian mới nhất
    List<Messages> findAllByOrderByCreatedAtDesc();
}
