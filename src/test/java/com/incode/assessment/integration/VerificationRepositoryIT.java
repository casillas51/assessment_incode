package com.incode.assessment.integration;

import com.incode.assessment.entity.VerificationEntity;
import com.incode.assessment.enums.CompanySource;
import com.incode.assessment.repository.VerificationRepository;

import com.incode.assessment.BaseIntegrationTest;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class VerificationRepositoryIT extends BaseIntegrationTest {

    @Autowired
    private VerificationRepository verificationRepository;

    @Test
    void shouldSaveAndFindVerificationByVerificationId() {

        VerificationEntity entity = new VerificationEntity();
        entity.setVerificationId("test-verification-001");
        entity.setQueryText("25");
        entity.setSource(CompanySource.PREMIUM);
        entity.setTotalResults(200);
        entity.setCreatedAt(LocalDateTime.now());

        verificationRepository.save(entity);

        boolean exists = verificationRepository.existsById("test-verification-001");

        assertTrue(exists);
    }
}
