package com.example.app.service;

import com.example.app.dto.MessageDto;
import com.example.app.dto.SendMessageRequest;
import com.example.app.entity.Message;
import com.example.app.entity.User;
import com.example.app.repository.MessageRepository;
import com.example.app.repository.UserRepository;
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

    public void send(SendMessageRequest request) {
        User sender = getCurrentUser();
        User receiver = userRepository.findById(request.getReceiverId())
                .orElseThrow(() -> new RuntimeException("Receiver not found"));
        Message message = Message.builder()
                .sender(sender)
                .receiver(receiver)
                .content(request.getContent())
                .imageUrl(request.getImageUrl())
                .createdAt(LocalDateTime.now())
                .build();
        messageRepository.save(message);
    }

    public List<MessageDto> getDialog(Long userId) {
        User currentUser = getCurrentUser();
        User other = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return messageRepository
                .findDialog(currentUser, other)
                .stream().map(this::toDto).toList();
    }

    public List<MessageDto> getMyMessages() {
        User user = getCurrentUser();
        return messageRepository
                .findBySenderOrReceiverOrderByCreatedAtDesc(user, user)
                .stream().map(this::toDto).toList();
    }

    private MessageDto toDto(Message m) {
        return MessageDto.builder()
                .id(m.getId())
                .senderId(m.getSender().getId())
                .senderName(m.getSender().getName())
                .receiverId(m.getReceiver().getId())
                .content(m.getContent())
                .imageUrl(m.getImageUrl())
                .createdAt(m.getCreatedAt())
                .build();
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow();
    }
}
