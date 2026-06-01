package com.incode.assessment.exception.company;

import com.incode.assessment.exception.ApiException;
import com.incode.assessment.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public class CompanyPayloadNotFoundException extends ApiException {

    public CompanyPayloadNotFoundException(String verificationId) {
        super(ErrorCode.COMPANY_PAYLOAD_NOT_FOUND, HttpStatus.NOT_FOUND,
                "Company payload with verificationId = " + verificationId + " not found");
    }
}
