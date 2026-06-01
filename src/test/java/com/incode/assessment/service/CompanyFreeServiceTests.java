package com.incode.assessment.service;

import com.incode.assessment.dto.CompanyFreeDto;
import com.incode.assessment.entity.CompanyEntity;
import com.incode.assessment.mapper.CompanyMapper;
import com.incode.assessment.repository.CompanyRepository;
import com.incode.assessment.service.impl.CompanyFreeServiceImpl;
import com.incode.assessment.simulation.FailureSimulator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CompanyFreeServiceTests {

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private CompanyMapper companyMapper;

    @Mock
    private RedisCacheService redisCacheService;

    @Mock
    private FailureSimulator failureSimulator;

    @InjectMocks
    private CompanyFreeServiceImpl companySearchService;

    private CompanyEntity freeEntity;

    private CompanyFreeDto freeDto;

    @BeforeEach
    void setUp() {
        freeEntity = new CompanyEntity();
        freeEntity.setId(1L);
        freeEntity.setCin("OYLZ0IVB");
        freeEntity.setCompanyName("Reese Ltd");
        freeEntity.setRegistrationDate(java.time.LocalDate.parse("2021-06-13"));
        freeEntity.setAddress("6092 Robert Cliffs, Wesleyfurt, FL 10178");
        freeEntity.setActive(true);

        freeDto = new CompanyFreeDto(
                "OYLZ0IVB",
                "Reese Ltd",
                "2021-06-13",
                "6092 Robert Cliffs, Wesleyfurt, FL 10178",
                true
        );
    }

    @Test
    void shouldReturnListOfFreeCompanies() {
        when(redisCacheService.get(anyString(), anyString(), any())).thenReturn(Optional.empty());
        when(companyRepository.searchByQuery(anyString(), any())).thenReturn(List.of(freeEntity));
        when(companyMapper.toCompanyFreeDto(any())).thenReturn(freeDto);
        doNothing().when(redisCacheService).put(anyString(), anyString(), any(List.class));

        List<CompanyFreeDto>  response = companySearchService.searchCompanies("OYLZ0IVB");

        assertEquals(1, response.size());
        assertEquals("OYLZ0IVB", response.getFirst().cin());
        assertEquals("Reese Ltd", response.getFirst().name());
    }

    @Test
    void shouldReturnFromCache() {
        when(redisCacheService.get(anyString(), anyString(), any())).thenReturn(Optional.of(List.of(freeDto)));

        List<CompanyFreeDto>  response = companySearchService.searchCompanies("OYLZ0IVB");

        assertEquals(1, response.size());
        assertEquals("OYLZ0IVB", response.getFirst().cin());
        assertEquals("Reese Ltd", response.getFirst().name());
    }
}