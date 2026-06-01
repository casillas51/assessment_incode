package com.incode.assessment.service;

import com.incode.assessment.client.CompanyClient;
import com.incode.assessment.dto.CompanyFreeDto;
import com.incode.assessment.dto.CompanyPayloadDto;
import com.incode.assessment.dto.CompanyPremiumDto;
import com.incode.assessment.dto.VerificationDto;
import com.incode.assessment.dto.response.ApiResponse;
import com.incode.assessment.dto.response.BackendServiceResponseDto;
import com.incode.assessment.exception.company.CompanyNotFoundException;
import com.incode.assessment.exception.verification.VerificationAlreadyExistsException;

import com.fasterxml.jackson.core.type.TypeReference;

import com.incode.assessment.service.impl.BackendCompanySearchServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings({"rawtypes", "uncheked"})
public class BackendCompanySearchServiceTests {

    @Mock(name = "freeCompanyClient")
    private CompanyClient freeCompanyClient;

    @Mock(name = "premiumCompanyClient")
    private CompanyClient premiumCompanyClient;

    @Mock
    private VerificationService verificationService;

    @Mock
    private CompanyPayloadService companyPayloadService;

    @Mock
    private RedisCacheService redisCacheService;

    private BackendCompanySearchService service;

    private CompanyFreeDto freeDto;

    private CompanyPremiumDto premiumDto;

    @BeforeEach
    void setUp() {

        service = new BackendCompanySearchServiceImpl(freeCompanyClient,  premiumCompanyClient,
                verificationService, companyPayloadService, redisCacheService);

        freeDto = new CompanyFreeDto(
                "OYLZ0IVB",
                "Reese Ltd",
                "2021-06-13",
                "6092 Robert Cliffs, Wesleyfurt, FL 10178",
                true
        );

        premiumDto = new  CompanyPremiumDto(
                "GBOIO7SG",
                "Smith LLC",
                "2021-07-20",
                "PSC 2047, Box 3321, APO AA 25240",
                true
        );
    }

    @Test
    void shouldReturnFreeCompany() {
        ApiResponse<List<CompanyFreeDto>> apiResponse = new ApiResponse<>(
                HttpStatus.OK,
                "Testing",
                1,
                null,
                List.of(freeDto)
        );

        when(verificationService.existsVerification("abc")).thenReturn(false);

        when(redisCacheService.get(anyString(), anyString(), any(TypeReference.class)))
                .thenReturn(Optional.empty());

        when(freeCompanyClient.searchCompanies("25"))
                .thenReturn(apiResponse);

        doNothing().when(verificationService).saveVerification(any(VerificationDto.class));
        doNothing().when(companyPayloadService).saveCompanyPayload(any(CompanyPayloadDto.class));
        doNothing().when(redisCacheService).put(anyString(), anyString(), any(BackendServiceResponseDto.class));

        BackendServiceResponseDto response = service.searchCompanies("abc", "25");

        assertEquals("abc", response.verificationId());
        assertEquals("25", response.query());

        verifyNoInteractions(premiumCompanyClient);
    }

    @Test
    void shouldReturnPremiumCompany() {

        ApiResponse<List<CompanyFreeDto>> apiFreeResponse = new ApiResponse<>(
                HttpStatus.NOT_FOUND,
                "Testing",
                0,
                null,
                List.of()
        );

        ApiResponse<List<CompanyPremiumDto>> apiPremiumResponse = new ApiResponse<>(
                HttpStatus.OK,
                "Testing",
                1,
                null,
                List.of(premiumDto)
        );

        when(verificationService.existsVerification("abc")).thenReturn(false);

        when(redisCacheService.get(anyString(), anyString(), any(TypeReference.class)))
                .thenReturn(Optional.empty());

        when(freeCompanyClient.searchCompanies("25"))
                .thenReturn(apiFreeResponse);

        when(premiumCompanyClient.searchCompanies("25"))
                .thenReturn(apiPremiumResponse);

        doNothing().when(verificationService).saveVerification(any(VerificationDto.class));
        doNothing().when(companyPayloadService).saveCompanyPayload(any(CompanyPayloadDto.class));
        doNothing().when(redisCacheService).put(anyString(), anyString(), any(BackendServiceResponseDto.class));

        BackendServiceResponseDto response = service.searchCompanies("abc", "25");

        assertEquals("abc", response.verificationId());
        assertEquals("25", response.query());
    }

    @Test
    void shouldThrowCompanyNotFoundExceptionWhenNoDataFound() {
        ApiResponse<List<CompanyFreeDto>> apiFreeResponse = new ApiResponse<>(
                HttpStatus.OK,
                "Testing",
                0,
                null,
                null
        );

        when(verificationService.existsVerification("abc")).thenReturn(false);

        when(redisCacheService.get(anyString(), anyString(), any(TypeReference.class)))
                .thenReturn(Optional.empty());

        when(freeCompanyClient.searchCompanies("25"))
                .thenReturn(apiFreeResponse);

        when(premiumCompanyClient.searchCompanies("25"))
                .thenReturn(null);

        assertThrows(CompanyNotFoundException.class,
                () -> service.searchCompanies("abc", "25")
        );

         verifyNoInteractions(companyPayloadService);
    }

    @Test
    void shouldThrowExceptionWhenVerificationAlreadyExists() {

        when(verificationService.existsVerification("abc")).thenReturn(true);

        assertThrows(VerificationAlreadyExistsException.class,
                () -> service.searchCompanies("abc", "25")
        );

        verifyNoInteractions(
                freeCompanyClient,
                premiumCompanyClient,
                companyPayloadService,
                redisCacheService
        );
    }

    @Test
    void shouldReturnCacheWhenExists() {

        BackendServiceResponseDto cached =
                new BackendServiceResponseDto(
                        "abc",
                        "25",
                        premiumDto,
                        List.of()
                );

        when(verificationService.existsVerification("abc")).thenReturn(false);

        when(redisCacheService.get(anyString(), anyString(), any(TypeReference.class)))
                .thenReturn(Optional.of(cached));

        BackendServiceResponseDto response = service.searchCompanies("abc", "25");

        assertEquals("abc", response.verificationId());
        assertEquals("25", response.query());

        verifyNoInteractions(
                freeCompanyClient,
                premiumCompanyClient,
                companyPayloadService
        );
    }
}
