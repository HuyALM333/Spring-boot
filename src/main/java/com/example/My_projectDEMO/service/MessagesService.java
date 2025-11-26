// package com.example.My_projectDEMO.service;

// import com.example.My_projectDEMO.model.Messages;
// import com.example.My_projectDEMO.model.User;
// import com.example.My_projectDEMO.repository.MessagesRepository;
// import com.example.My_projectDEMO.repository.UserRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;
// import java.time.LocalDateTime;
// import java.util.List;

// @Service
// public class MessagesService {

//     @Autowired
//     private MessagesRepository messagesRepository;

//     @Autowired
//     private UserRepository userRepository;

//     // Lấy user theo id
//     public User getUserById(Long id) {
//         return userRepository.findById(id).orElse(null);
//     }

//     // Lưu tin nhắn
//     public Messages saveMessage(User sender, String content) {
//         Messages message = new Messages();
//         message.setSender(sender);
//         message.setContent(content);
//         message.setTimestamp(LocalDateTime.now());
//         return messagesRepository.save(message);
//     }

//     // Lấy tất cả tin nhắn
//     public List<Messages> getAllMessages() {
//         return messagesRepository.findAll();
//     }

//     // Lấy tin nhắn theo người gửi
//     public List<Messages> getMessagesBySender(Long senderId) {
//         return messagesRepository.findBySenderId(senderId);
//     }

//     // Xóa tin nhắn vừa gửi
//     public boolean deleteMessage(Long messageId, Long senderId) {
//         Messages messages = messagesRepository.findById(messageId).orElse(null);
//         if (messages != null && messages.getSender().getId().equals(senderId)) {
//             messagesRepository.delete(messages);
//             return true;
//         }
//         return false;
//     }
// }