package com.incode.assessment.service.impl;

import static com.incode.assessment.constants.CacheConstants.COMPANY_CACHE_NAME;
import static com.incode.assessment.constants.CacheConstants.COMPANY_PREMIUM_CACHE_KEY;

import com.fasterxml.jackson.core.type.TypeReference;
import com.incode.assessment.dto.CompanyPremiumDto;
import com.incode.assessment.enums.CompanySource;
import com.incode.assessment.mapper.CompanyMapper;
import com.incode.assessment.repository.CompanyRepository;
import com.incode.assessment.service.CompanySearchService;
import com.incode.assessment.service.RedisCacheService;
import com.incode.assessment.simulation.FailureSimulator;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Slf4j
@Service("companyPremiumService")
public class CompanyPremiumServiceImpl implements CompanySearchService<CompanyPremiumDto> {

    private final CompanyRepository companyRepository;

    private final CompanyMapper companyMapper;

    private final RedisCacheService redisCacheService;

    private final FailureSimulator failureSimulator;

    @Override
    public List<CompanyPremiumDto> searchCompanies(String query) {
        log.info("Searching premium companies");

        failureSimulator.simulatePremiumFailure();

        String cacheKey = COMPANY_PREMIUM_CACHE_KEY + ":" + query;

        Optional<List<CompanyPremiumDto>> cachedResult = redisCacheService.get(COMPANY_CACHE_NAME, cacheKey,
                new TypeReference<>() {});

        if (cachedResult.isPresent()) {
            return cachedResult.get();
        }

        List<CompanyPremiumDto> companyPremiumList = companyRepository.searchByQuery(query, CompanySource.PREMIUM)
                .stream()
                .map(companyMapper::toCompanyPremiumDto)
                .toList();

        validateNotEmpty(companyPremiumList, query);

        redisCacheService.put(COMPANY_CACHE_NAME, cacheKey, companyPremiumList);

        log.info("Found {} premium companies", companyPremiumList.size());
        return companyPremiumList;
    }
}
