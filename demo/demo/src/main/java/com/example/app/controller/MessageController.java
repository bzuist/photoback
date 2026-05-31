package com.example.app.controller;

import com.example.app.dto.MessageDto;
import com.example.app.dto.SendMessageRequest;
import com.example.app.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void send(@Valid @RequestBody SendMessageRequest request) {
        messageService.send(request);
    }

    @GetMapping("/dialog/{userId}")
    public List<MessageDto> getDialog(@PathVariable Long userId) {
        return messageService.getDialog(userId);
    }

    @GetMapping
    public List<MessageDto> getMyMessages() {
        return messageService.getMyMessages();
    }
}
