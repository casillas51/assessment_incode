package com.incode.assessment.service;

import com.incode.assessment.dto.response.BackendServiceResponseDto;

public interface BackendCompanySearchService {

    BackendServiceResponseDto searchCompanies(String verificationId, String query);

}
