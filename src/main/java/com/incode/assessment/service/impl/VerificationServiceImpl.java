package com.incode.assessment.service.impl;

import com.incode.assessment.dto.VerificationDto;
import com.incode.assessment.entity.VerificationEntity;
import com.incode.assessment.exception.verification.VerificationAlreadyExistsException;
import com.incode.assessment.exception.verification.VerificationNotFoundException;
import com.incode.assessment.mapper.VerificationMapper;
import com.incode.assessment.repository.VerificationRepository;
import com.incode.assessment.service.VerificationService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@AllArgsConstructor
@Service
public class VerificationServiceImpl implements VerificationService {

    private final VerificationRepository verificationRepository;

    private final VerificationMapper verificationMapper;

    @Override
    public boolean existsVerification(String verificationId) {
        return verificationRepository.existsById(verificationId);
    }

    @Override
    public void saveVerification(VerificationDto verificationDto) {
        log.info("Save query with verificationId = {}", verificationDto.verificationId());

        if (existsVerification(verificationDto.verificationId())) {
            throw new VerificationAlreadyExistsException(verificationDto.verificationId());
        }

        VerificationEntity verificationEntity = verificationMapper.toEntity(verificationDto);
        verificationRepository.save(verificationEntity);
    }

    @Override
    public VerificationDto findVerification(String verificationId) {
        log.info("Find query with verificationId = {}", verificationId);

        VerificationEntity verificationEntity = verificationRepository.findById(verificationId)
                .orElseThrow(() -> new VerificationNotFoundException(verificationId));

        return verificationMapper.toDto(verificationEntity);
    }
}
