package com.incode.assessment.controller.health;

import com.incode.assessment.dto.HealthResponse;
import com.incode.assessment.dto.response.ApiResponse;
import com.incode.assessment.factory.ResponseFactory;
import com.incode.assessment.service.HealthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("${api.base-path}/health")
@Tag(name = "Health", description = "Endpoints for checking the health of the application")
public class HealthController {

    private final HealthService healthService;

    private final ResponseFactory responseFactory;

    @GetMapping
    @Operation(summary = "Check the health of the application")
    public ResponseEntity<ApiResponse<HealthResponse>> health(HttpServletRequest request) {

        HealthResponse response = healthService.getHealthStatus();
        return responseFactory.success(response, request);
    }
}
