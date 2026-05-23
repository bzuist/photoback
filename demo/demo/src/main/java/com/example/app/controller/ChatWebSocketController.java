package com.example.app.controller;

import com.example.app.dto.ChatMessage;
import com.example.app.entity.*;
import com.example.app.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.*;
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

        User sender = userRepository.findByEmail(email).orElseThrow();
        User receiver = userRepository.findById(message.getReceiverId()).orElseThrow();

        Message msg = Message.builder()
                .sender(sender)
                .receiver(receiver)
                .content(message.getContent())
                .imageUrl(message.getImageUrl())
                .createdAt(LocalDateTime.now())
                .build();

        messageRepository.save(msg);

        // отправка получателю
        messagingTemplate.convertAndSendToUser(
                receiver.getEmail(),
                "/queue/messages",
                msg
        );

        // отправка отправителю (чтобы у него тоже обновился чат)
        messagingTemplate.convertAndSendToUser(
                sender.getEmail(),
                "/queue/messages",
                msg
        );
    }
}