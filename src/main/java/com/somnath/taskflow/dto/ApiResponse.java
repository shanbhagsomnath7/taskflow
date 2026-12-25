package com.somnath.taskflow.dto;

import com.somnath.taskflow.enums.StatusCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

    private int code;
    private String status;
    private String message;
    private T data;

    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .code(StatusCode.SUCCESS.getCode())
                .status(StatusCode.SUCCESS.getStatus())
                .message(message)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> failure(int code, String message, T data) {
        return ApiResponse.<T>builder()
                .code(code)
                .status(StatusCode.FAILURE.getStatus())
                .message(message)
                .data(data)
                .build();
    }
}