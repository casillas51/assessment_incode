package com.incode.assessment.integration;

import com.incode.assessment.document.CompanyPayloadDocument;
import com.incode.assessment.enums.CompanySource;
import com.incode.assessment.repository.mongo.CompanyPayloadRepository;

import com.incode.assessment.BaseIntegrationTest;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CompanyPayloadRepositoryIT extends BaseIntegrationTest {

    @Autowired
    private CompanyPayloadRepository companyPayloadRepository;

    @Test
    void shouldSavePayloadInMongo() {

        CompanyPayloadDocument document = new CompanyPayloadDocument();
        document.setVerificationId("mongo-test-001");
        document.setQueryText("25");
        document.setTimestamp(LocalDateTime.now());
        document.setSource(CompanySource.PREMIUM);
        document.setResult(Map.of(
                "companyName",
                "Smith LLC"
        ));

        CompanyPayloadDocument saved = companyPayloadRepository.save(document);

        assertTrue(companyPayloadRepository.existsById(saved.getVerificationId()));
    }
}
