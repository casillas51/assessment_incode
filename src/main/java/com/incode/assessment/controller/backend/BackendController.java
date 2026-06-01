package com.incode.assessment.controller.backend;

import com.incode.assessment.dto.response.ApiResponse;
import com.incode.assessment.dto.response.BackendServiceResponseDto;
import com.incode.assessment.factory.ResponseFactory;
import com.incode.assessment.service.BackendCompanySearchService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("${api.base-path}/backend-service")
@Tag(name = "Backend Operations", description = "Endpoints for backend operations")
public class BackendController {

    private final BackendCompanySearchService backendCompanySearchService;

    private final ResponseFactory responseFactory;

    @GetMapping
    public ResponseEntity<ApiResponse<BackendServiceResponseDto>> searchCompanies(
            @RequestParam @NotBlank(message = "verificationId is required") String verificationId,
            @RequestParam @NotBlank(message = "query is required") String query,
            HttpServletRequest request
    ) {

        log.info("Search companies for verificationId={}, query={}", verificationId, query);

        BackendServiceResponseDto response = backendCompanySearchService.searchCompanies(
                verificationId, query);

        return responseFactory.success(HttpStatus.OK,
                "Free companies have been successfully retrieved", response, request);
    }
}
