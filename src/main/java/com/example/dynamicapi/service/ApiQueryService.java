package com.example.dynamicapi.service;

import com.example.dynamicapi.entity.ApiConfig;
import com.example.dynamicapi.repository.ApiConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ApiQueryService {
    @Autowired
    private ApiConfigRepository apiConfigRepository;
    @Autowired
    private DynamicSqlBuilder dynamicSqlBuilder;
    @Autowired
    private NamedParameterJdbcTemplate jdbc;

    public List<Map<String, Object>> execute(String apiCode, Map<String, String> params) {
        ApiConfig config = apiConfigRepository.findByApiCode(apiCode).orElseThrow(
                () -> new IllegalArgumentException("API configuration not found for code: " + apiCode)
        );
        String sql = dynamicSqlBuilder.buildSelect(config, params);
        return jdbc.queryForList(sql, new MapSqlParameterSource(params));
    }
}