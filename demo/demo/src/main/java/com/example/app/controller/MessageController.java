package com.example.app.controller;

import com.example.app.dto.*;
import com.example.app.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    // отправить сообщение
    @PostMapping
    public void send(@RequestBody SendMessageRequest request) {
        messageService.send(request);
    }

    // получить диалог с пользователем
    @GetMapping("/dialog/{userId}")
    public List<MessageDto> getDialog(@PathVariable Long userId) {
        return messageService.getDialog(userId);
    }

    // все сообщения (для списка чатов)
    @GetMapping
    public List<MessageDto> getMyMessages() {
        return messageService.getMyMessages();
    }
}