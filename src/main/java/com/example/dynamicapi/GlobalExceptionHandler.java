package com.example.dynamicapi;

import com.example.dynamicapi.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice  // 这里用 RestControllerAdvice，自动加 @ResponseBody
public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST) // 400 错误
    public ApiResponse<?> handleIllegalArgumentException(IllegalArgumentException ex) {
        return new ApiResponse<>(false, ex.getMessage());
    }
}
