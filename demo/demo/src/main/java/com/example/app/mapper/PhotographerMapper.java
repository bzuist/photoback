package com.example.app.mapper;

import com.example.app.dto.PhotographerDto;
import com.example.app.entity.PhotographerProfile;

public class PhotographerMapper {

    public static PhotographerDto toDto(PhotographerProfile p) {
        PhotographerDto dto = new PhotographerDto();
        dto.setId(p.getId());
        dto.setUserEmail(p.getUser().getEmail());
        dto.setUserName(p.getUser().getName());
        dto.setCity(p.getCity());
        dto.setDescription(p.getDescription());
        dto.setPrice(p.getPrice());
        dto.setServices(p.getServices());
        dto.setPortfolioImages(p.getPortfolioImages());
        dto.setUserId(p.getUser().getId());
        return dto;
    }
}
