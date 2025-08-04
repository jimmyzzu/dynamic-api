package com.example.dynamicapi.service;

import com.example.dynamicapi.entity.ApiConfig;
import com.example.dynamicapi.entity.ApiModifyConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.StringJoiner;

@Component
@Slf4j
public class DynamicSqlBuilder {
    private final ObjectMapper mapper = new ObjectMapper();

    public String buildSelect(ApiConfig config, Map<String, String> params) {
        Map<String, String> fields = parse(config.getFieldMapping());
        StringJoiner select = new StringJoiner(", ");
        fields.forEach((alias, column) -> select.add(column + " AS " + alias));
        StringBuilder sql = new StringBuilder("SELECT " + select + " FROM " + config.getTableName());
        // where clause simplified
        if (config.getWhereConfig() != null) {
            Map<String, String> where = parse(config.getWhereConfig());
            sql.append(" WHERE ");
            where.forEach((k, v) -> sql.append(k).append(" = :").append(v.substring(1)).append(" AND "));
            sql.setLength(sql.length() - 5);
        }
        log.info("Generated SQL: {}", sql);
        return sql.toString();
    }

    public String buildModify(ApiModifyConfig config, Map<String, Object> body) {
        Map<String, String> fields = parse(config.getFieldMapping());
        if (config.getKeyField() == null) {
            // insert
            StringJoiner cols = new StringJoiner(", ");
            StringJoiner vals = new StringJoiner(", ");
            fields.forEach((k, v) -> {
                cols.add(v);
                vals.add(":" + k);
            });
            return "INSERT INTO " + config.getTableName() + "(" + cols + ") VALUES(" + vals + ")";
        } else {
            // update
            StringJoiner sets = new StringJoiner(", ");
            fields.forEach((k, v) -> {
                if (!k.equals(config.getKeyField()))
                    sets.add(k + " = :" + v);
            });
            return "UPDATE " + config.getTableName() + " SET " + sets +
                    " WHERE " + config.getKeyField() + " = :" + config.getKeyField();
        }
    }

    private Map<String, String> parse(String json) {
        try {
            return mapper.readValue(json, Map.class);
        } catch (Exception e) {
            throw new RuntimeException("Invalid JSON: " + json);
        }
    }
}