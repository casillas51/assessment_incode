package com.incode.assessment.service;

import com.incode.assessment.dto.CompanyPremiumDto;
import com.incode.assessment.entity.CompanyEntity;
import com.incode.assessment.mapper.CompanyMapper;
import com.incode.assessment.repository.CompanyRepository;
import com.incode.assessment.service.impl.CompanyPremiumServiceImpl;
import com.incode.assessment.simulation.FailureSimulator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CompanyPremiumServiceTests {

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private CompanyMapper companyMapper;

    @Mock
    private RedisCacheService redisCacheService;

    @Mock
    private FailureSimulator failureSimulator;

    @InjectMocks
    private CompanyPremiumServiceImpl companyPremiumService;

    private CompanyEntity premiumEntity;

    private CompanyPremiumDto premiumDto;

    @BeforeEach
    public void setUp() {
        premiumEntity = new CompanyEntity();
        premiumEntity.setId(1L);
        premiumEntity.setCin("OYLZ0IVB");
        premiumEntity.setCompanyName("Reese Ltd");
        premiumEntity.setRegistrationDate(java.time.LocalDate.parse("2021-06-13"));
        premiumEntity.setAddress("6092 Robert Cliffs, Wesleyfurt, FL 10178");
        premiumEntity.setActive(true);

        premiumDto = new CompanyPremiumDto(
                "OYLZ0IVB",
                "Reese Ltd",
                "2021-06-13",
                "6092 Robert Cliffs, Wesleyfurt, FL 10178",
                true
        );
    }

    @Test
    void shouldReturnListOfPremiumCompanies() {
        when(redisCacheService.get(anyString(), anyString(), any())).thenReturn(Optional.empty());
        when(companyRepository.searchByQuery(anyString(), any())).thenReturn(List.of(premiumEntity));
        when(companyMapper.toCompanyPremiumDto(any())).thenReturn(premiumDto);
        doNothing().when(redisCacheService).put(anyString(), anyString(), any(List.class));

        List<CompanyPremiumDto>  response = companyPremiumService.searchCompanies("OYLZ0IVB");

        assertEquals(1, response.size());
        assertEquals("OYLZ0IVB", response.getFirst().companyIdentificationNumber());
        assertEquals("Reese Ltd", response.getFirst().companyName());
    }

    @Test
    void shouldReturnFromCache() {
        when(redisCacheService.get(anyString(), anyString(), any())).thenReturn(Optional.of(List.of(premiumDto)));

        List<CompanyPremiumDto>  response = companyPremiumService.searchCompanies("OYLZ0IVB");

        assertEquals(1, response.size());
        assertEquals("OYLZ0IVB", response.getFirst().companyIdentificationNumber());
        assertEquals("Reese Ltd", response.getFirst().companyName());
    }

}
