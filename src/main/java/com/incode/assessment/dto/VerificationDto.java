package com.incode.assessment.dto;

import com.incode.assessment.enums.CompanySource;

import java.time.LocalDateTime;

public record VerificationDto(
        String verificationId,

        String queryText,

        CompanySource source,

        Integer totalResults,

        LocalDateTime createdAt
) {
}
