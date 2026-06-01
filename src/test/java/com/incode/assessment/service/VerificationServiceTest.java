package com.incode.assessment.service;

import com.incode.assessment.dto.VerificationDto;
import com.incode.assessment.entity.VerificationEntity;
import com.incode.assessment.enums.CompanySource;
import com.incode.assessment.exception.verification.VerificationAlreadyExistsException;
import com.incode.assessment.exception.verification.VerificationNotFoundException;
import com.incode.assessment.mapper.VerificationMapper;
import com.incode.assessment.repository.VerificationRepository;
import com.incode.assessment.service.impl.VerificationServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class VerificationServiceTest {

    @Mock
    private VerificationRepository verificationRepository;

    @Mock
    private VerificationMapper verificationMapper;

    @InjectMocks
    private VerificationServiceImpl verificationService;

    private VerificationDto verificationDto;

    private VerificationEntity  verificationEntity;

    @BeforeEach
    public void setUp() {
        verificationEntity = new VerificationEntity();
        verificationEntity.setVerificationId("12345");
        verificationEntity.setQueryText("25");
        verificationEntity.setSource(CompanySource.PREMIUM);
        verificationEntity.setTotalResults(1);
        verificationEntity.setCreatedAt(LocalDateTime.now());

        verificationDto = new VerificationDto(
                "12345",
                "25",
                CompanySource.PREMIUM,
                1,
                LocalDateTime.now()
        );
    }

    @Test
    void shouldExistVerification() {
        when(verificationRepository.existsById(anyString())).thenReturn(true);
        boolean exists = verificationService.existsVerification("Test");

        assertTrue(exists);
    }

    @Test
    void shouldSaveVerification() {
        when(verificationRepository.existsById(anyString())).thenReturn(false);
        when(verificationMapper.toEntity(any())).thenReturn(verificationEntity);
        when(verificationRepository.save(any())).thenReturn(verificationEntity);

        verificationService.saveVerification(verificationDto);
        verify(verificationRepository).save(any());
    }

    @Test
    void shouldThrowExceptionWhenSaveVerificationFail() {
        when(verificationRepository.existsById(anyString())).thenReturn(true);

        assertThrows(VerificationAlreadyExistsException.class, () -> verificationService.saveVerification(verificationDto));
        verify(verificationRepository).existsById(anyString());
    }

    @Test
    void shouldFindVerification() {
        when(verificationRepository.findById(anyString())).thenReturn(Optional.of(verificationEntity));
        when(verificationMapper.toDto(any())).thenReturn(verificationDto);

        VerificationDto verificationDto = verificationService.findVerification("Test");
        verify(verificationMapper).toDto(any());
        assertEquals("12345", verificationDto.verificationId());
        assertEquals("25", verificationDto.queryText());
    }

    @Test
    void shouldThrowExceptionWhenFindVerificationFail() {
        when(verificationRepository.findById(anyString())).thenReturn(Optional.empty());

        assertThrows(VerificationNotFoundException.class, () -> verificationService.findVerification("Test"));
        verify(verificationRepository).findById(anyString());
    }
}
