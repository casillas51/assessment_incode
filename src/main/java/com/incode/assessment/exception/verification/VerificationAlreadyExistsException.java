package com.incode.assessment.exception.verification;

import com.incode.assessment.exception.ApiException;
import com.incode.assessment.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public class VerificationAlreadyExistsException extends ApiException {

    public VerificationAlreadyExistsException(String verificationId) {
        super(ErrorCode.VERIFICATION_ID_ALREADY_EXISTS, HttpStatus.CONFLICT,
                "Verification Id " + verificationId + " already exists");
    }
}
