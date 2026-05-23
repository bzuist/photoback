package com.example.app.service;

import com.example.app.dto.*;
import com.example.app.entity.*;
import com.example.app.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    // отправка сообщения
    public void send(SendMessageRequest request) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        User sender = userRepository.findByEmail(email).orElseThrow();
        User receiver = userRepository.findById(request.getReceiverId()).orElseThrow();

        Message message = Message.builder()
                .sender(sender)
                .receiver(receiver)
                .content(request.getContent())
                .imageUrl(request.getImageUrl())
                .createdAt(LocalDateTime.now())
                .build();

        messageRepository.save(message);
    }

    // получить диалог
    public List<MessageDto> getDialog(Long userId) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userRepository.findByEmail(email).orElseThrow();

        User otherUser = userRepository.findById(userId).orElseThrow();

        return messageRepository
                .findBySenderAndReceiverOrSenderAndReceiverOrderByCreatedAtAsc(
                        currentUser, otherUser,
                        otherUser, currentUser
                )
                .stream()
                .map(this::toDto)
                .toList();
    }

    // список всех диалогов (упрощенно)
    public List<MessageDto> getMyMessages() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow();

        return messageRepository
                .findBySenderOrReceiverOrderByCreatedAtDesc(user, user)
                .stream()
                .map(this::toDto)
                .toList();
    }

    private MessageDto toDto(Message m) {
        return MessageDto.builder()
                .id(m.getId())
                .senderId(m.getSender().getId())
                .receiverId(m.getReceiver().getId())
                .content(m.getContent())
                .createdAt(m.getCreatedAt())
                .build();
    }
}