package com.incode.assessment.controller.backend;

import com.incode.assessment.dto.response.ApiResponse;
import com.incode.assessment.dto.response.BackendServiceResponseDto;
import com.incode.assessment.factory.ResponseFactory;
import com.incode.assessment.service.BackendCompanySearchService;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BackendControllerTests {

    @Mock
    private BackendCompanySearchService backendCompanySearchService;

    @Mock
    private ResponseFactory responseFactory;

    @Mock
    private HttpServletRequest request;

    private BackendController controller;

    @BeforeEach
    void setUp() {
        controller = new BackendController(backendCompanySearchService, responseFactory);
    }

    @Test
    void searchCompanies_shouldReturnSuccessResponse() {
        // Arrange
        String verificationId = "verification-123";
        String query = "apple";

        BackendServiceResponseDto serviceResponse = new BackendServiceResponseDto(
                verificationId,
                query,
                null,
                null
        );

        ApiResponse<BackendServiceResponseDto> apiResponse = new ApiResponse<>(
                HttpStatus.OK,
                "Test processed",
                1,
                null,
                serviceResponse
        );

        ResponseEntity<ApiResponse<BackendServiceResponseDto>> expectedResponse = ResponseEntity.ok(apiResponse);

        when(backendCompanySearchService.searchCompanies(verificationId, query))
                .thenReturn(serviceResponse);

        when(responseFactory.success(
                eq(HttpStatus.OK),
                eq("Free companies have been successfully retrieved"),
                eq(serviceResponse),
                eq(request)
        )).thenReturn(expectedResponse);

        ResponseEntity<ApiResponse<BackendServiceResponseDto>> result =
                controller.searchCompanies(verificationId, query, request);

        assertEquals(expectedResponse, result);

        verify(backendCompanySearchService).searchCompanies(verificationId, query);

        verify(responseFactory).success(
                HttpStatus.OK,
                "Free companies have been successfully retrieved",
                serviceResponse,
                request
        );

        verifyNoMoreInteractions(
                backendCompanySearchService,
                responseFactory
        );
    }
}
