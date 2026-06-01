package com.incode.assessment.dto;

import java.time.LocalDateTime;

import java.util.Map;

public record HealthResponse(
        String status,
        String application,
        String version,
        String environment,
        LocalDateTime timestamp,
        String uptime,
        Map<String, String> services
) {
}