package com.incode.assessment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CompanyPremiumDto(

        String companyIdentificationNumber,

        String companyName,

        String registrationDate,

        String companyFullAddress,

        @JsonProperty("isActive")
        Boolean active
    ) implements CompanyResponse {
}
