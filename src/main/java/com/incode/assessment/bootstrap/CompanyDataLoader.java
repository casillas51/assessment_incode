package com.incode.assessment.bootstrap;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.incode.assessment.enums.CompanySource;
import com.incode.assessment.mapper.CompanyMapper;
import com.incode.assessment.repository.CompanyRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.InputStream;

@Slf4j
@Component
@RequiredArgsConstructor
public class CompanyDataLoader implements CommandLineRunner {

    private final CompanyRepository companyRepository;

    private final CompanyMapper companyMapper;

    private final ObjectMapper objectMapper;

    @Override
    @Transactional
    public void run(String... args) {

        if(companyRepository.countBySource(CompanySource.FREE) == 0) {
            log.info("Creating company free data");
            List<CompanyFreeJson> freeCompanies = getCompanyList("db/data/free_service_companies-1.json",
                    CompanySource.FREE);

            companyRepository.saveAll(freeCompanies.stream()
                    .map(companyMapper::toEntity)
                    .peek(entity -> entity.setSource(CompanySource.FREE))
                    .toList());
        }

        if(companyRepository.countBySource(CompanySource.PREMIUM) == 0) {
            log.info("Creating company premium data");
            List<CompanyPremiumJson> premiumCompanies = getCompanyList("db/data/premium_service_companies-1.json",
                    CompanySource.PREMIUM);

            companyRepository.saveAll(premiumCompanies.stream()
                    .map(companyMapper::toEntity)
                    .peek(entity -> entity.setSource(CompanySource.PREMIUM))
                    .toList());
        }
    }

    @SuppressWarnings("unchecked")
    private <T extends CompanyJson> List<T> getCompanyList(String path, CompanySource source) {
        try (InputStream is = new ClassPathResource(path).getInputStream()) {

            if (source == CompanySource.FREE) {
                return (List<T>) objectMapper.readValue(is, new TypeReference<List<CompanyFreeJson>>() {
                });
            } else {
                return (List<T>) objectMapper.readValue(is, new TypeReference<List<CompanyPremiumJson>>() {
                });
            }

        } catch (IOException e) {
            log.error("Failed to load companies from {} - {}", path, e.getMessage(), e);
            throw new RuntimeException("Failed to load companies from " + path, e);
        }
    }

}
