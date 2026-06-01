package com.incode.assessment.client.impl;

import com.incode.assessment.client.AbstractCompanyClient;
import com.incode.assessment.dto.CompanyFreeDto;
import com.incode.assessment.dto.CompanyPremiumDto;
import com.incode.assessment.dto.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Slf4j
@Component("premiumCompanyClient")
@RequiredArgsConstructor
public class PremiumCompanyClientImpl extends AbstractCompanyClient<CompanyPremiumDto> {

    private final WebClient premiumWebClient;

    @Value("${client.premium.companies-path}")
    private String premiumCompanyPath;


    @Override
    protected WebClient getWebClient() {
        return premiumWebClient;
    }

    @Override
    protected String getServiceName() {
        return premiumCompanyPath;
    }

    @Override
    protected ParameterizedTypeReference<ApiResponse<List<CompanyPremiumDto>>> getResponseType() {
        return new ParameterizedTypeReference<>() { };
    }
}
