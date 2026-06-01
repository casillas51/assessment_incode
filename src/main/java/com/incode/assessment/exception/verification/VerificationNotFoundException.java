package com.incode.assessment.exception.verification;

import com.incode.assessment.exception.ApiException;
import com.incode.assessment.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public class VerificationNotFoundException extends ApiException {

    public VerificationNotFoundException(String validationId) {
        super(ErrorCode.VERIFICATION_ID_NOT_FOUND, HttpStatus.NOT_FOUND,
                "No verification found for validationId: " + validationId);
    }
}
