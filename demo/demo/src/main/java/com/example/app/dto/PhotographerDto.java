package com.example.app.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.List;

@Data
public class PhotographerDto {

    private Long id;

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