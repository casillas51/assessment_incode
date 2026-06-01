package com.incode.assessment.service;

import com.incode.assessment.dto.CompanyPayloadDto;

public interface CompanyPayloadService {

    void saveCompanyPayload(CompanyPayloadDto companyPayloadDto);

    CompanyPayloadDto findCompanyPayload(String verificationId);

}
