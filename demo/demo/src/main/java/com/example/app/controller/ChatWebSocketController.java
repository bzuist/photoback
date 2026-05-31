package com.example.app.controller;

import com.example.app.dto.ChatMessage;
import com.example.app.dto.MessageDto;
import com.example.app.entity.Message;
import com.example.app.entity.User;
import com.example.app.repository.MessageRepository;
import com.example.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class ChatWebSocketController {

    private final SimpMessagingTemplate messagingTemplate;
    private final UserRepository userRepository;
    private final MessageRepository messageRepository;

    @MessageMapping("/chat")
    public void sendMessage(@Payload ChatMessage message,
                            @Header("simpSessionAttributes") Map<String, Object> attrs) {
        String email = (String) attrs.get("email");
        if (email == null) return;

        User sender = userRepository.findByEmail(email).orElseThrow();
        User receiver = userRepository.findById(message.getReceiverId()).orElseThrow();

        Message saved = messageRepository.save(Message.builder()
                .sender(sender)
                .receiver(receiver)
                .content(message.getContent())
                .imageUrl(message.getImageUrl())
                .createdAt(LocalDateTime.now())
                .build());

        MessageDto dto = MessageDto.builder()
                .id(saved.getId())
                .senderId(sender.getId())
                .senderName(sender.getName())
                .receiverId(receiver.getId())
                .content(saved.getContent())
                .imageUrl(saved.getImageUrl())
                .createdAt(saved.getCreatedAt())
                .build();

        messagingTemplate.convertAndSendToUser(receiver.getEmail(), "/queue/messages", dto);
        messagingTemplate.convertAndSendToUser(sender.getEmail(), "/queue/messages", dto);
    }
}
