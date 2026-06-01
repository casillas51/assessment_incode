package com.incode.assessment.service.impl;

import com.incode.assessment.document.CompanyPayloadDocument;
import com.incode.assessment.dto.CompanyPayloadDto;
import com.incode.assessment.exception.company.CompanyPayloadNotFoundException;
import com.incode.assessment.mapper.CompanyPayloadMapper;
import com.incode.assessment.repository.mongo.CompanyPayloadRepository;
import com.incode.assessment.service.CompanyPayloadService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.stereotype.Service;

@Slf4j
@AllArgsConstructor
@Service
    public class CompanyPayloadServiceImpl implements CompanyPayloadService {

    private final CompanyPayloadRepository companyPayloadRepository;

    private final CompanyPayloadMapper  companyPayloadMapper;

    @Override
    public void saveCompanyPayload(CompanyPayloadDto companyPayloadDto) {
        try {
            log.info("Save company payload with verificationId = {}", companyPayloadDto.verificationId());

            if (companyPayloadRepository.existsById(companyPayloadDto.verificationId())) {
                log.info("Company payload with verificationId = {} already exists, skipping save",
                        companyPayloadDto.verificationId());
                return;
            }

            CompanyPayloadDocument companyPayloadDocument = companyPayloadMapper.toDocument(companyPayloadDto);
            companyPayloadRepository.save(companyPayloadDocument);

        } catch (DataAccessResourceFailureException e) {
            log.error("Failed to save company payload with verificationId = {} due to database connection issue: {}",
                    companyPayloadDto.verificationId(), e.getMessage());

        }
    }

    @Override
    public CompanyPayloadDto findCompanyPayload(String verificationId) {
        log.info("Find company payload with verificationId = {}", verificationId);

        CompanyPayloadDocument companyPayloadDocument = companyPayloadRepository.findById(verificationId)
                .orElseThrow(() -> new CompanyPayloadNotFoundException(verificationId));

        return companyPayloadMapper.toDto(companyPayloadDocument);
    }
}
