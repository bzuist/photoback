package com.example.app.dto;

import lombok.Data;

@Data
public class ChatMessage {
    private Long receiverId;
    private String content;
    private String imageUrl;
}