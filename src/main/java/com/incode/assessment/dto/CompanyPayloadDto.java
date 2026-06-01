package com.incode.assessment.dto;

import com.incode.assessment.enums.CompanySource;

import java.time.LocalDateTime;

public record CompanyPayloadDto(

        String verificationId,

        String queryText,

        LocalDateTime timestamp,

        Object result,

        CompanySource source) {
}
