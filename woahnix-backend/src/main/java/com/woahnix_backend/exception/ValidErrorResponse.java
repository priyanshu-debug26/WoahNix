package com.woahnix_backend.exception;

import java.time.Instant;
import java.util.Map;

public record ValidErrorResponse(
        int status,
        String message,
        Map<String, String> errors,
        Instant timestamp
){
    public ValidErrorResponse(int status, String message, Map<String, String> errors){
        this(status, message, errors, Instant.now());
    }
}
