package com.incode.assessment.client;

import com.incode.assessment.dto.CompanyResponse;
import com.incode.assessment.dto.response.ApiResponse;

import java.util.List;

public interface CompanyClient<T extends CompanyResponse> {

    ApiResponse<List<T>> searchCompanies(String query);

}
