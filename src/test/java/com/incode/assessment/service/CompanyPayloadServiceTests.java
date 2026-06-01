package com.incode.assessment.service;

import com.incode.assessment.document.CompanyPayloadDocument;
import com.incode.assessment.dto.CompanyPayloadDto;
import com.incode.assessment.enums.CompanySource;
import com.incode.assessment.exception.company.CompanyPayloadNotFoundException;
import com.incode.assessment.mapper.CompanyPayloadMapper;
import com.incode.assessment.repository.mongo.CompanyPayloadRepository;
import com.incode.assessment.service.impl.CompanyPayloadServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CompanyPayloadServiceTests {

    @Mock
    private CompanyPayloadRepository companyPayloadRepository;

    @Mock
    private CompanyPayloadMapper companyPayloadMapper;

    @InjectMocks
    private CompanyPayloadServiceImpl companyPayloadService;

    private CompanyPayloadDto companyPayloadDto;

    @BeforeEach
    void setUp() {
        companyPayloadDto = new CompanyPayloadDto(
                "12345",
                "25",
                LocalDateTime.now(),
                null,
                CompanySource.PREMIUM
        );
    }

    @Test
    void shouldSaveCompanyPayload() {
        when(companyPayloadRepository.existsById(anyString())).thenReturn(false);
        when(companyPayloadRepository.save(any())).thenReturn(null);
        when(companyPayloadMapper.toDocument(any(CompanyPayloadDto.class))).thenReturn(null);

        companyPayloadService.saveCompanyPayload(companyPayloadDto);

        verify(companyPayloadRepository).save(any());
    }

    @Test
    void shouldNotSaveCompanyPayloadWhenIdExists() {
        when(companyPayloadRepository.existsById(anyString())).thenReturn(true);
        companyPayloadService.saveCompanyPayload(companyPayloadDto);

        verify(companyPayloadRepository, never()).save(any());
        verifyNoInteractions(companyPayloadMapper);
    }

    @Test
    void shouldTrowDataAccessExceptionWhenSaveCompanyPayload() {
        when(companyPayloadRepository.existsById(anyString())).thenReturn(false);
        when(companyPayloadRepository.save(any())).thenThrow(new DataAccessResourceFailureException("Database connection error"));
        companyPayloadService.saveCompanyPayload(companyPayloadDto);

        verify(companyPayloadRepository).save(any());
    }

    @Test
    void shouldFindCompanyPayload() {
        CompanyPayloadDocument document = new CompanyPayloadDocument();
        when(companyPayloadRepository.findById(anyString())).thenReturn(java.util.Optional.of(document));
        when(companyPayloadMapper.toDto(any(CompanyPayloadDocument.class))).thenReturn(companyPayloadDto);

        CompanyPayloadDto result  = companyPayloadService.findCompanyPayload("12345");

        verify(companyPayloadRepository).findById(anyString());
        assertEquals("12345", result.verificationId());
    }

    @Test
    void shouldNotFindCompanyPayloadWhenIdDoesNotExist() {
        when(companyPayloadRepository.findById(anyString())).thenReturn(Optional.empty());

        assertThrows(CompanyPayloadNotFoundException.class, () ->
                companyPayloadService.findCompanyPayload("12345"));
    }

}
