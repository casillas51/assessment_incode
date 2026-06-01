package com.incode.assessment.controller.health;

import com.incode.assessment.dto.HealthResponse;
import com.incode.assessment.dto.response.ApiResponse;
import com.incode.assessment.factory.ResponseFactory;
import com.incode.assessment.service.HealthService;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HealthControllerTests {

    @Mock
    private HealthService healthService;

    @Mock
    private ResponseFactory responseFactory;

    @Mock
    private HttpServletRequest request;

    private HealthController controller;

    @BeforeEach
    void setUp() {
        controller = new HealthController(healthService, responseFactory);
    }

    @Test
    void health_shouldReturnHealthStatus() {
        HealthResponse healthResponse = new HealthResponse(
                "UP",
                "Test",
                "1.0",
                "Unit testing",
                LocalDateTime.now(),
                "1 minute",
                Map.of()
        );

        ApiResponse<HealthResponse> apiResponse = new ApiResponse<>(
                HttpStatus.OK,
                "Service is up and running",
                1,
                null,
                healthResponse
        );

        ResponseEntity<ApiResponse<HealthResponse>> expectedResponse = ResponseEntity.ok(apiResponse);

        when(healthService.getHealthStatus()).thenReturn(healthResponse);
        when(responseFactory.success(
                eq(healthResponse),
                eq(request)
        )).thenReturn(expectedResponse);

        ResponseEntity<ApiResponse<HealthResponse>> result = controller.health(request);

        assertEquals(expectedResponse, result);
        verify(healthService).getHealthStatus();
        verify(responseFactory).success(eq(healthResponse), eq(request));
    }
}
