package com.somnath.taskflow.enums;

public enum StatusCode {
    SUCCESS(200, "Success"),
    FAILURE(500, "Failure");

    private final int code;
    private final String status;

    StatusCode(int code, String status) {
        this.code = code;
        this.status = status;
    }

    public int getCode() {
        return code;
    }

    public String getStatus() {
        return status;
    }
}