package com.incode.assessment.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CompanyFreeDto(

        String cin,

        String name,

        @JsonProperty("registration_date")
        String registrationDate,

        String address,

        @JsonProperty("is_active")
        Boolean active
    ) implements CompanyResponse {
}
