package com.example.app.repository;

import com.example.app.entity.PhotographerProfile;
import com.example.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface PhotographerRepository
        extends JpaRepository<PhotographerProfile, Long>,
        JpaSpecificationExecutor<PhotographerProfile> {

    Optional<PhotographerProfile> findByUser(User user);
}