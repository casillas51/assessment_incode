package com.incode.assessment.exception.service;

import com.incode.assessment.exception.ApiException;
import com.incode.assessment.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public class ServiceUnavailableException extends ApiException {

    public ServiceUnavailableException(String service) {
        super(ErrorCode.SERVICE_UNAVAILABLE, HttpStatus.SERVICE_UNAVAILABLE,
                "Service " + service + " unavailable");
    }
}
