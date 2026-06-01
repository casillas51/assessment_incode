package com.incode.assessment.bootstrap;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CompanyPremiumJson(

        String companyIdentificationNumber,

        String companyName,

        String registrationDate,

        String fullAddress,

        @JsonProperty("isActive")
        Boolean active
) implements CompanyJson {
}
