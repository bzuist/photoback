package com.example.app.controller;

import com.example.app.dto.PhotographerDto;
import com.example.app.service.PhotographerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/photographers")
@RequiredArgsConstructor
public class PhotographerController {

    private final PhotographerService service;

    @PostMapping("/me")
    public PhotographerDto create(@Valid @RequestBody PhotographerDto dto) {
        return service.create(dto);
    }

    @GetMapping("/me")
    public PhotographerDto getMe() {
        return service.getMe();
    }

    @PutMapping("/me")
    public PhotographerDto update(@Valid @RequestBody PhotographerDto dto) {
        return service.update(dto);
    }

    @GetMapping
    public Page<PhotographerDto> getAll(Pageable pageable) {
        return service.getAll(pageable);
    }

    @GetMapping("/search")
    public Page<PhotographerDto> search(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Double price,
            @RequestParam(required = false) String serviceType,
            Pageable pageable
    ) {
        return service.search(city, price, serviceType, pageable);
    }
}
