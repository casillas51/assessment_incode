package com.incode.assessment.controller.search;

import com.incode.assessment.dto.CompanyPremiumDto;
import com.incode.assessment.dto.response.ApiResponse;
import com.incode.assessment.factory.ResponseFactory;
import com.incode.assessment.service.CompanySearchService;
import io.swagger.v3.oas.annotations.Operation;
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

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("${api.base-path}/premium-third-party")
@Tag(name = "Premium Companies", description = "Endpoints for searching premium companies")
public class PremiumCompanySearchController {

    private final CompanySearchService<CompanyPremiumDto> companySearchService;

    private final ResponseFactory responseFactory;

    @GetMapping
    @Operation(summary = "Search premium companies")
    public ResponseEntity<ApiResponse<List<CompanyPremiumDto>>> search(
            @RequestParam @NotBlank(message = "Query parameter cannot be null or empty")
            String query, HttpServletRequest request) {

        log.info("Searching premium companies query=[{}]", query);
        List<CompanyPremiumDto> companyPremiumList = companySearchService.searchCompanies(query);

        return responseFactory.success(HttpStatus.OK,
                "Premium companies have been successfully retrieved", companyPremiumList, request);
    }

}
