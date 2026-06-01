package com.incode.assessment.controller.search;

import com.incode.assessment.dto.CompanyPremiumDto;
import com.incode.assessment.dto.response.ApiResponse;
import com.incode.assessment.factory.ResponseFactory;
import com.incode.assessment.service.CompanySearchService;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PremiumCompanySearchControllerTests {

    @Mock
    private CompanySearchService<CompanyPremiumDto> companySearchService;

    @Mock
    private HttpServletRequest request;

    @Mock
    private ResponseFactory responseFactory;

    private PremiumCompanySearchController controller;

    @BeforeEach
    void setUp() {
        controller = new PremiumCompanySearchController(companySearchService, responseFactory);
    }

    @Test
    void search_shouldReturnSuccess() {
        CompanyPremiumDto companyFreeDto = new CompanyPremiumDto(
                "12345",
                "Test Company",
                "2011-11-05",
                "Company address",
                true
        );

        ApiResponse<List<CompanyPremiumDto>> apiResponse = new ApiResponse<>(
                HttpStatus.OK,
                "Premium companies have been successfully searched",
                1,
                null,
                List.of(companyFreeDto)
        );

        ResponseEntity<ApiResponse<List<CompanyPremiumDto>>> expectedResponse = ResponseEntity.ok(apiResponse);

        when(companySearchService.searchCompanies("test")).thenReturn(List.of(companyFreeDto));

        when(responseFactory.success(
                eq(HttpStatus.OK),
                eq("Premium companies have been successfully retrieved"),
                eq(List.of(companyFreeDto)),
                eq(request)
        )).thenReturn(expectedResponse);

        controller.search("test", request);

        verify(companySearchService).searchCompanies("test");
        verify(responseFactory).success(
                HttpStatus.OK,
                "Premium companies have been successfully retrieved",
                List.of(companyFreeDto),
                request
        );
    }
}
