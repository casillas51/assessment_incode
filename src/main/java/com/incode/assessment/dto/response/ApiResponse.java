package com.incode.assessment.dto.response;

import org.springframework.http.HttpStatus;

public record ApiResponse<T>(
        HttpStatus status,
        String message,
        Integer count,
        ApiMetadata metadata,
        T data
) {
}