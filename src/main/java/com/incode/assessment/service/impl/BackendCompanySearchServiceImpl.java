package com.incode.assessment.service.impl;

import static com.incode.assessment.constants.CacheConstants.BACKEND_CACHE_KEY;
import static com.incode.assessment.constants.CacheConstants.BACKEND_CACHE_NAME;

import com.fasterxml.jackson.core.type.TypeReference;
import com.incode.assessment.client.CompanyClient;
import com.incode.assessment.dto.CompanyPayloadDto;
import com.incode.assessment.dto.CompanyResponse;
import com.incode.assessment.dto.VerificationDto;
import com.incode.assessment.dto.internal.CompanySearchResult;
import com.incode.assessment.dto.response.ApiResponse;
import com.incode.assessment.dto.response.BackendServiceResponseDto;
import com.incode.assessment.enums.CompanySource;
import com.incode.assessment.exception.company.CompanyNotFoundException;
import com.incode.assessment.exception.verification.VerificationAlreadyExistsException;
import com.incode.assessment.service.BackendCompanySearchService;
import com.incode.assessment.service.CompanyPayloadService;
import com.incode.assessment.service.RedisCacheService;
import com.incode.assessment.service.VerificationService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@AllArgsConstructor
@Service
@SuppressWarnings("rawtypes")
public class BackendCompanySearchServiceImpl implements BackendCompanySearchService {

    private final CompanyClient freeCompanyClient;

    private final CompanyClient premiumCompanyClient;

    private final VerificationService verificationService;

    private final CompanyPayloadService companyPayloadService;

    private final RedisCacheService redisCacheService;

    @Override
    public BackendServiceResponseDto searchCompanies(String verificationId, String query) {

        validateVerificationId(verificationId);

        String cacheKey = BACKEND_CACHE_KEY + ":" + query;
        Optional<BackendServiceResponseDto> cachedResult = getCachedResponse(cacheKey);

        if (cachedResult.isPresent()) {
            log.info("Backend cache hit key=[{}]",  cacheKey);
            return cachedResult.get();
        }

        CompanySearchResult searchResult = executeSearch(verificationId, query);

        BackendServiceResponseDto backendResponse = buildResponse(searchResult);

        saveVerification(searchResult);

        savePayload(searchResult, backendResponse);

        saveCache(cacheKey, backendResponse);

        return backendResponse;
    }

    private void validateVerificationId(String verificationId) {
        if (verificationService.existsVerification(verificationId)) {
            throw new VerificationAlreadyExistsException(verificationId);
        }
    }

    private Optional<BackendServiceResponseDto> getCachedResponse(String cacheKey) {
        return redisCacheService.get(BACKEND_CACHE_NAME, cacheKey,
                new TypeReference<>() {});
    }

    @SuppressWarnings("unchecked")
    private CompanySearchResult executeSearch(String verificationId,
                                              String query) {

        ApiResponse<? extends List<CompanyResponse>> freeResponse = freeCompanyClient.searchCompanies(query);

        if (isSuccessfulResponse(freeResponse)) {
            return new CompanySearchResult(verificationId, query, LocalDateTime.now(), freeResponse, CompanySource.FREE);
        }

        log.info("Falling back to FREE source query=[{}]", query);

        ApiResponse<? extends List<CompanyResponse>> premiumResponse = premiumCompanyClient.searchCompanies(query);

        if (isSuccessfulResponse(premiumResponse)) {
            return new CompanySearchResult(verificationId, query, LocalDateTime.now(), premiumResponse, CompanySource.PREMIUM);
        }

        log.info("Falling back to PREMIUM source query=[{}]", query);

        throw new CompanyNotFoundException(query);
    }

    private boolean isSuccessfulResponse(ApiResponse<? extends List<CompanyResponse>> response) {

        return response != null
                && response.status() == HttpStatus.OK
                && response.data() != null;
    }

    private BackendServiceResponseDto buildResponse(CompanySearchResult searchResult) {

        return new  BackendServiceResponseDto(
                searchResult.verificationId(),
                searchResult.query(),
                searchResult.response().data().getFirst(),
                searchResult.response().data().stream().skip(1).toList()
        );
    }

    private void saveVerification(CompanySearchResult searchResult) {

        VerificationDto verificationDto = new VerificationDto(
                searchResult.verificationId(),
                searchResult.query(),
                searchResult.source(),
                searchResult.response().data().size(),
                searchResult.timestamp()
        );

        verificationService.saveVerification(verificationDto);
    }

    private void savePayload(CompanySearchResult searchResult,
                             BackendServiceResponseDto backendResponse) {

        CompanyPayloadDto companyPayloadDto = new CompanyPayloadDto(
                searchResult.verificationId(),
                searchResult.query(),
                searchResult.timestamp(),
                backendResponse,
                searchResult.source()
        );

        companyPayloadService.saveCompanyPayload(companyPayloadDto);
    }

    private void saveCache(String cacheKey, BackendServiceResponseDto backendResponse) {
        redisCacheService.put(BACKEND_CACHE_NAME, cacheKey, backendResponse);
    }

}
