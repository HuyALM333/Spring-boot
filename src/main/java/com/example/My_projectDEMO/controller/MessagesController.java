// package com.example.My_projectDEMO.controller;

// import com.example.My_projectDEMO.model.Messages;
// import com.example.My_projectDEMO.model.User;
// import com.example.My_projectDEMO.service.MessagesService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.messaging.simp.SimpMessagingTemplate;
// import org.springframework.web.bind.annotation.*;

// import java.security.Principal;
// import java.time.LocalDateTime;
// import java.util.List;
// import java.util.stream.Collectors;

// @RestController
// @RequestMapping("/api/messages")
// @CrossOrigin(origins = "*")
// public class MessagesController {

//     @Autowired
//     private MessagesService messagesService;

//     @Autowired
//     private SimpMessagingTemplate messagingTemplate;

//     // DTO gọn cho frontend
//     public record MessageDTO(Long senderId, String senderName, String content, LocalDateTime timestamp) {}

//     @GetMapping
//     public List<MessageDTO> getAllMessages() {
//         return messagesService.getAllMessages()
//                 .stream()
//                 .map(m -> new MessageDTO(
//                         m.getSender().getId(),
//                         m.getSender().getFullName(),
//                         m.getContent(),
//                         m.getTimestamp()
//                 ))
//                 .collect(Collectors.toList());
//     }

//     @GetMapping("/sender/{senderId}")
//     public List<MessageDTO> getMessagesBySender(@PathVariable Long senderId) {
//         return messagesService.getMessagesBySender(senderId)
//                 .stream()
//                 .map(m -> new MessageDTO(
//                         m.getSender().getId(),
//                         m.getSender().getFullName(),
//                         m.getContent(),
//                         m.getTimestamp()
//                 ))
//                 .collect(Collectors.toList());
//     }

//     @PostMapping
//     public MessageDTO sendMessage(@RequestBody Messages message, Principal principal) {
//         if (message == null || message.getContent() == null || message.getContent().trim().isEmpty()) {
//             throw new IllegalArgumentException("Nội dung tin nhắn không được để trống");
//         }

//         User sender = message.getSender();
//         if (sender == null || sender.getId() == null) {
//             throw new IllegalArgumentException("Thông tin người gửi không hợp lệ");
//         }

//         User realSender = messagesService.getUserById(sender.getId());
//         if (realSender == null) {
//             throw new IllegalArgumentException("Người gửi không tồn tại trong hệ thống");
//         }

//         Messages savedMessage = messagesService.saveMessage(realSender, message.getContent());

//         MessageDTO dto = new MessageDTO(
//                 realSender.getId(),
//                 realSender.getFullName(),
//                 savedMessage.getContent(),
//                 savedMessage.getTimestamp()
//         );

//         // Gửi realtime công khai (cho tất cả client)
//         messagingTemplate.convertAndSend("/topic/messages", dto);

//         if (principal != null) {
//             String username = principal.getName();
//             messagingTemplate.convertAndSendToUser(username, "/queue/messages", dto);
//         }

//         return dto;
//     }

//     @DeleteMapping("/{messageId}/sender/{senderId}")
//     public String deleteMessage(@PathVariable Long messageId, @PathVariable Long senderId) {
//         boolean isDeleted = messagesService.deleteMessage(messageId, senderId);
//         if (isDeleted) {
//             return " Tin nhắn đã được xóa thành công.";
//         } else {
//             return " Không thể xóa tin nhắn. Vui lòng kiểm tra lại.";
//         }
//     }
// }
