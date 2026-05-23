package com.example.app.service;

import com.example.app.dto.PhotographerDto;
import com.example.app.entity.PhotographerProfile;
import com.example.app.entity.User;
import com.example.app.mapper.PhotographerMapper;
import com.example.app.repository.PhotographerRepository;
import com.example.app.repository.UserRepository;
import com.example.app.specification.PhotographerSpecification;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PhotographerService {

    private final PhotographerRepository photographerRepository;
    private final UserRepository userRepository;

    // создание профиля
    public PhotographerDto create(PhotographerDto dto) {

        User user = getCurrentUser();

        if (photographerRepository.findByUser(user).isPresent()) {
            throw new RuntimeException("Profile already exists");
        }

        PhotographerProfile profile = PhotographerProfile.builder()
                .user(user)
                .city(dto.getCity())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .services(dto.getServices())
                .portfolioImages(dto.getPortfolioImages())
                .build();

        return PhotographerMapper.toDto(
                photographerRepository.save(profile)
        );
    }

    // все фотографы
    public Page<PhotographerDto> getAll(Pageable pageable) {

        return photographerRepository.findAll(pageable)
                .map(PhotographerMapper::toDto);
    }

    // случайные фотографы
    public List<PhotographerProfile> getRandom() {

        List<PhotographerProfile> list = photographerRepository.findAll();

        Collections.shuffle(list);

        return list.stream()
                .limit(10)
                .toList();
    }

    // поиск
    public Page<PhotographerDto> search(
            String city,
            Double price,
            String service,
            Pageable pageable
    ) {

        return photographerRepository
                .findAll(
                        PhotographerSpecification.byFilters(city, price, service),
                        pageable
                )
                .map(PhotographerMapper::toDto);
    }

    // обновление профиля
    public PhotographerDto update(PhotographerDto dto) {

        User user = getCurrentUser();

        PhotographerProfile profile = photographerRepository
                .findByUser(user)
                .orElseThrow();

        profile.setCity(dto.getCity());
        profile.setDescription(dto.getDescription());
        profile.setPrice(dto.getPrice());
        profile.setServices(dto.getServices());
        profile.setPortfolioImages(dto.getPortfolioImages());

        return PhotographerMapper.toDto(
                photographerRepository.save(profile)
        );
    }

    // текущий пользователь
    private User getCurrentUser() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow();
    }
}