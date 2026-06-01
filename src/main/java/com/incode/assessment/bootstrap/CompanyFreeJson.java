package com.incode.assessment.bootstrap;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CompanyFreeJson(

        String cin,

        String name,

        @JsonProperty("registration_date")
        String registrationDate,

        String address,

        @JsonProperty("is_active")
        Boolean active
) implements CompanyJson {
}
