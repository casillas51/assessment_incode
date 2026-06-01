package com.incode.assessment.controller.search;

import com.incode.assessment.dto.CompanyFreeDto;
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
@RequestMapping("${api.base-path}/free-third-party")
@Tag(name = "Free Companies", description = "Endpoints for searching free companies")
public class FreeCompanySearchController {

    private final CompanySearchService<CompanyFreeDto> companySearchService;

    private final ResponseFactory responseFactory;

    @GetMapping
    @Operation(summary = "Search free companies")
    public ResponseEntity<ApiResponse<List<CompanyFreeDto>>> search(
            @RequestParam @NotBlank(message = "Query parameter cannot be null or empty")
            String query, HttpServletRequest request) {

        log.info("Searching free companies query=[{}]", query);
        List<CompanyFreeDto> companyFreeList = companySearchService.searchCompanies(query);

        return responseFactory.success(HttpStatus.OK,
                "Free companies have been successfully retrieved", companyFreeList, request);
    }
}
