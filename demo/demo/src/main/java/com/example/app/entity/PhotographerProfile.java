package com.example.app.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhotographerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // связь с пользователем (1 к 1)
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String city;

    private String description;

    private Double price;

    // список услуг
    @ElementCollection
    private List<String> services;

    // портфолио (ссылки на изображения)
    @ElementCollection
    private List<String> portfolioImages;
}