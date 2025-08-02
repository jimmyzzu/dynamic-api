package com.example.dynamicapi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "api_config")
@Data
public class ApiConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "api_code")
    private String apiCode;
    @Column(name = "table_name")
    private String tableName;
    @Column(name = "field_mapping")
    private String fieldMapping;
    @Column(name = "where_config")
    private String whereConfig;
    @Column(name = "is_paged")
    private String isPaged;
}
