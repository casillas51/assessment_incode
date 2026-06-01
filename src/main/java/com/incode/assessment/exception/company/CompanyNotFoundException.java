package com.incode.assessment.exception.company;

import com.incode.assessment.exception.ApiException;
import com.incode.assessment.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public class CompanyNotFoundException extends ApiException {

    public CompanyNotFoundException(String query) {
        super(ErrorCode.COMPANY_NOT_FOUND, HttpStatus.NOT_FOUND,
                "No companies found for query: " + query);
    }

}