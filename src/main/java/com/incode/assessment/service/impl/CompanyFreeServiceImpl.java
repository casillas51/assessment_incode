package com.incode.assessment.service.impl;

import static com.incode.assessment.constants.CacheConstants.COMPANY_CACHE_NAME;
import static com.incode.assessment.constants.CacheConstants.COMPANY_FREE_CACHE_KEY;

import com.fasterxml.jackson.core.type.TypeReference;
import com.incode.assessment.dto.CompanyFreeDto;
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
@Service("companyFreeService")
public class CompanyFreeServiceImpl implements CompanySearchService<CompanyFreeDto> {

    private final CompanyRepository companyRepository;

    private final CompanyMapper companyMapper;

    private final RedisCacheService redisCacheService;

    private final FailureSimulator failureSimulator;

    @Override
    public List<CompanyFreeDto> searchCompanies(String query) {
        log.info("Searching free companies");

        failureSimulator.simulateFreeFailure();

        String cacheKey = COMPANY_FREE_CACHE_KEY + ":" + query;

        Optional<List<CompanyFreeDto>> cachedResult = redisCacheService.get(COMPANY_CACHE_NAME, cacheKey,
                new TypeReference<>() {});

        if (cachedResult.isPresent()) {
            return cachedResult.get();
        }

        List<CompanyFreeDto> companyFreeList = companyRepository.searchByQuery(query, CompanySource.FREE)
                .stream()
                .map(companyMapper::toCompanyFreeDto)
                .toList();

        validateNotEmpty(companyFreeList, query);

        redisCacheService.put(COMPANY_CACHE_NAME, cacheKey, companyFreeList);

        log.info("Found {} free companies", companyFreeList.size());
        return companyFreeList;
    }
}
