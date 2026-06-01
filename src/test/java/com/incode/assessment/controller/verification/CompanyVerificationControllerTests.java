package com.incode.assessment.controller.verification;

import com.incode.assessment.dto.CompanyPayloadDto;
import com.incode.assessment.dto.response.ApiResponse;
import com.incode.assessment.enums.CompanySource;
import com.incode.assessment.factory.ResponseFactory;
import com.incode.assessment.service.CompanyPayloadService;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CompanyVerificationControllerTests {

    @Mock
    private CompanyPayloadService companyPayloadService;

    @Mock
    private HttpServletRequest request;

    @Mock
    private ResponseFactory responseFactory;

    private CompanyVerificationController controller;

    @BeforeEach
    void setup() {
        controller = new CompanyVerificationController(companyPayloadService, responseFactory);
    }

    @Test
    void retrieveVerificationInfo_shouldReturnSuccess() {
        CompanyPayloadDto companyPayloadDto = new CompanyPayloadDto(
                "12345",
                "Test Company",
                LocalDateTime.now(),
                "Test document",
                CompanySource.PREMIUM
        );

        ApiResponse<CompanyPayloadDto> apiResponse = new ApiResponse<>(
                HttpStatus.OK,
                "Free companies have been successfully searched",
                1,
                null,
                companyPayloadDto
        );

        ResponseEntity<ApiResponse<CompanyPayloadDto>> expectedResponse = ResponseEntity.ok(apiResponse);

        when(companyPayloadService.findCompanyPayload("12345")).thenReturn(companyPayloadDto);
        when(responseFactory.success(eq(companyPayloadDto), eq(request))).thenReturn(expectedResponse);

        controller.retrieveVerificationInfo("12345", request);

        verify(companyPayloadService).findCompanyPayload("12345");
        verify(responseFactory).success(eq(companyPayloadDto), eq(request));
    }
}
