package com.example.dynamicapi.repository;

import com.example.dynamicapi.entity.ApiConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApiConfigRepository extends JpaRepository<ApiConfig, Long> {
    Optional<ApiConfig> findByApiCode(String apiCode);
}
