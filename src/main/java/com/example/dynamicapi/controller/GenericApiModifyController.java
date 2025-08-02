package com.example.dynamicapi.controller;

import com.example.dynamicapi.service.ApiModifyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/modify")
public class GenericApiModifyController {
    @Autowired
    private ApiModifyService apiModifyService;

    @PostMapping("/{apiCode}")
    public Object modify(@PathVariable String apiCode, @RequestBody Map<String, Object> body) {
        return apiModifyService.execute(apiCode, body);
    }
}