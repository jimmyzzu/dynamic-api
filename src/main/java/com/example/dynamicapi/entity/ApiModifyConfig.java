package com.example.dynamicapi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "api_modify_config")
public class ApiModifyConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    @Column(name = "api_code")
    private String apiCode;
    @Column(name = "table_name")
    private String tableName;
    @Column(name = "field_mapping")
    private String fieldMapping;
    @Column(name = "key_field")
    private String keyField;
}
