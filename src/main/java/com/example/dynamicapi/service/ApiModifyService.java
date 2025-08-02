package com.example.dynamicapi.service;

import com.example.dynamicapi.repository.ApiConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ApiModifyService {
    @Autowired
    private ApiConfigRepository configMapper;
    @Autowired
    private DynamicSqlBuilder dynamicSqlBuilder;
    @Autowired
    private NamedParameterJdbcTemplate jdbc;

    public int execute(String apiCode, Map<String, Object> body) {
//        ApiModifyConfig config = configMapper.findByApiCode(apiCode);
//        String sql = dynamicSqlBuilder.buildModify(config, body);
//        return jdbc.update(sql, new MapSqlParameterSource(body));
        return 1;
    }
}
