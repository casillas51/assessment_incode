package com.incode.assessment.factory;

import com.incode.assessment.dto.response.ApiError;
import com.incode.assessment.dto.response.ApiMetadata;
import com.incode.assessment.dto.response.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.MDC;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

import java.util.Collection;
import java.util.List;

@Component
public class ResponseFactory {

    public <T> ResponseEntity<ApiResponse<T>> success(HttpStatus status, String message,
                                                      T data, HttpServletRequest request) {

        Integer count = extractCount(data);

        ApiResponse<T> response = new ApiResponse<>(status, message, count,
                buildMetadata(request), data);

        return ResponseEntity.status(status).body(response);
    }

    public <T> ResponseEntity<ApiResponse<T>> success(T data, HttpServletRequest request) {

        return success(HttpStatus.OK, "Request processed successfully", data, request);
    }

    public ResponseEntity<ApiResponse<ApiError>> error(HttpStatus status, String code, String message,
                                                       List<String> details, HttpServletRequest request) {

        ApiError apiError = new ApiError(code, message, details);

        ApiResponse<ApiError> response = new ApiResponse<>(status, message,
                0, buildMetadata(request), apiError);

        return ResponseEntity.status(status).body(response);
    }

    public ResponseEntity<ApiResponse<ApiError>> error(HttpStatus status, String code, String message,
                                                       HttpServletRequest request) {

        return error(status, code, message, List.of(), request);
    }

    private ApiMetadata buildMetadata(HttpServletRequest request) {
        return new ApiMetadata(LocalDateTime.now(), MDC.get("verificationId"), request.getRequestURI(), request.getMethod());
    }

    private <T> Integer extractCount(T data) {

        if (data instanceof Collection<?> collection) {
            return collection.size();
        }

        return 0;
    }
}