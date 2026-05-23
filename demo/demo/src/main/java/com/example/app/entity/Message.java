package com.example.app.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // кто отправил
    @ManyToOne
    private User sender;

    // кому отправил
    @ManyToOne
    private User receiver;

    private String content;

    private LocalDateTime createdAt;

    private String imageUrl; // nullable
}