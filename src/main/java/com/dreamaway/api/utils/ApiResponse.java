package com.dreamaway.api.utils;

import com.dreamaway.api.enums.ApiResponseCustomCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse<T> {

    private boolean success;
    private String message;
    private String code;
    private T data;

    public static <T> ApiResponse<T> success(String message, ApiResponseCustomCode code, T data) {
        return ApiResponse
                .<T>builder()
                .success(true)
                .message(message)
                .code(code.name())
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> error(String message, ApiResponseCustomCode code, T data) {
        return ApiResponse
                .<T>builder()
                .success(false)
                .message(message)
                .code(code.name())
                .data(data)
                .build();
    }

}
