package com.example.dynamicapi.controller;

import com.example.dynamicapi.service.ApiQueryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/query")
@Slf4j
public class GenericApiQueryController {
    @Autowired
    private ApiQueryService apiQueryService;

    @GetMapping("/{apiCode}")
    public Object query(@PathVariable String apiCode, @RequestParam Map<String, String> params) {
        if (params == null || params.isEmpty()) {
            log.error("请求参数不能为空");
            throw new IllegalArgumentException("请求参数不能为空");
        }
        return apiQueryService.execute(apiCode, params);
    }
}
