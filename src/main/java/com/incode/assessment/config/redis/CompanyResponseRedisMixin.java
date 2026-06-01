package com.incode.assessment.config.redis;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.incode.assessment.dto.CompanyFreeDto;
import com.incode.assessment.dto.CompanyPremiumDto;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "_type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(
                value = CompanyFreeDto.class,
                name = "FREE"
        ),
        @JsonSubTypes.Type(
                value = CompanyPremiumDto.class,
                name = "PREMIUM"
        )
})
public interface CompanyResponseRedisMixin {
}
