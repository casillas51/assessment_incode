package com.incode.assessment.dto.internal;

import com.incode.assessment.dto.CompanyResponse;
import com.incode.assessment.dto.response.ApiResponse;
import com.incode.assessment.enums.CompanySource;

import java.time.LocalDateTime;
import java.util.List;

public record CompanySearchResult(

        String verificationId,

        String query,

        LocalDateTime timestamp,

        ApiResponse<? extends List<CompanyResponse>> response,

        CompanySource source
) {
}
