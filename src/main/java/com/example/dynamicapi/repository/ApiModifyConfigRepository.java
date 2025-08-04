package com.example.dynamicapi.repository;

import com.example.dynamicapi.entity.ApiModifyConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApiModifyConfigRepository extends JpaRepository<ApiModifyConfig, Long>{
    Optional<ApiModifyConfig> findByApiCode(String apiCode);
}
