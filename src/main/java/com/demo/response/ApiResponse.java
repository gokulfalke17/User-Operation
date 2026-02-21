package com.demo.response;

import java.time.LocalDateTime;

public record ApiResponse<T>(
    boolean success,
    String message,
    T data,
    String timestamp,
    String statusCode
) {
    
    public ApiResponse(boolean success, String message, T data, String statusCode) {
        this(success, message, data, LocalDateTime.now().toString(), statusCode);
    }
    
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data, "200");
    }
    
    public static <T> ApiResponse<T> success(String message, T data, String statusCode) {
        return new ApiResponse<>(true, message, data, statusCode);
    }
    
    public static <T> ApiResponse<T> error(String message, String statusCode) {
        return new ApiResponse<>(false, message, null, statusCode);
    }
    
    public static <T> ApiResponse<T> error(String message, T data, String statusCode) {
        return new ApiResponse<>(false, message, data, statusCode);
    }
}
