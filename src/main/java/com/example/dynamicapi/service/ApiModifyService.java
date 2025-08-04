package com.example.dynamicapi.service;

import com.example.dynamicapi.entity.ApiModifyConfig;
import com.example.dynamicapi.repository.ApiModifyConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ApiModifyService {
    @Autowired
    private ApiModifyConfigRepository apiModifyConfigRepository;
    @Autowired
    private DynamicSqlBuilder dynamicSqlBuilder;
    @Autowired
    private NamedParameterJdbcTemplate jdbc;

    public int execute(String apiCode, Map<String, Object> body) {
        ApiModifyConfig config = apiModifyConfigRepository.findByApiCode(apiCode).orElseThrow(() -> new IllegalArgumentException("API configuration not found for code: " + apiCode));
        String sql = dynamicSqlBuilder.buildModify(config, body);
        return jdbc.update(sql, new MapSqlParameterSource(body));
    }
}
