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

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String city;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private Double price;

    @ElementCollection
    @CollectionTable(name = "photographer_services", joinColumns = @JoinColumn(name = "profile_id"))
    @Column(name = "service")
    private List<String> services;

    @ElementCollection
    @CollectionTable(name = "photographer_portfolio", joinColumns = @JoinColumn(name = "profile_id"))
    @Column(name = "image_url")
    private List<String> portfolioImages;
}
