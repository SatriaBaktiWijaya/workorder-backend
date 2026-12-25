package com.alexander.workorder.common;

import java.time.Instant;

public record ApiError(int status, String error, String message, String timestamp) {
    public static ApiError of(int status, String error, String message) {
        return new ApiError(status, error, message, Instant.now().toString());
    }
}
