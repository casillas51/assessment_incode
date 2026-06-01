package com.incode.assessment.controller.verification;

import com.incode.assessment.dto.CompanyPayloadDto;
import com.incode.assessment.dto.response.ApiResponse;
import com.incode.assessment.factory.ResponseFactory;
import com.incode.assessment.service.CompanyPayloadService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
@RequestMapping("${api.base-path}/retrieve")
@Tag(name = "Verification Operations", description = "Endpoints for verification operations")
public class CompanyVerificationController {

    private final CompanyPayloadService companyPayloadService;

    private final ResponseFactory responseFactory;

    @GetMapping
    public ResponseEntity<ApiResponse<CompanyPayloadDto>> retrieveVerificationInfo(
            @RequestParam @NotBlank(message = "verificationId is required") String verificationId,
            HttpServletRequest request) {

        log.info("Retrieve document payload for verificationId={}", verificationId);

        CompanyPayloadDto response = companyPayloadService.findCompanyPayload(verificationId);

        return responseFactory.success(response, request);
    }
}
