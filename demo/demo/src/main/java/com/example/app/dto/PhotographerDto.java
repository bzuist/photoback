package com.example.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.List;

@Data
public class PhotographerDto {

    private Long id;

    private Long userId;

    // email владельца профиля (заполняется сервером)
    private String userEmail;

    private String userName;

    @NotBlank
    private String city;

    @NotBlank
    private String description;

    @NotNull
    @Positive
    private Double price;

    private List<String> services;

    private List<String> portfolioImages;
}
