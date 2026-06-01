package com.incode.assessment.client.impl;

import com.incode.assessment.client.AbstractCompanyClient;
import com.incode.assessment.dto.CompanyFreeDto;
import com.incode.assessment.dto.CompanyResponse;
import com.incode.assessment.dto.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Slf4j
@Component("freeCompanyClient")
@RequiredArgsConstructor
public class FreeCompanyClientImpl extends AbstractCompanyClient<CompanyFreeDto> {

    private final WebClient freeWebClient;

    @Value("${client.free.companies-path}")
    private String freeCompanyPath;

    @Override
    protected WebClient getWebClient() {
        return freeWebClient;
    }

    @Override
    protected String getServiceName() {
        return freeCompanyPath;
    }

    @Override
    protected ParameterizedTypeReference<ApiResponse<List<CompanyFreeDto>>> getResponseType() {
        return new ParameterizedTypeReference<>() { };
    }

}