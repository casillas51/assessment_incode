package com.incode.assessment.dto;

public sealed interface CompanyResponse
        permits CompanyFreeDto,
        CompanyPremiumDto {
}
