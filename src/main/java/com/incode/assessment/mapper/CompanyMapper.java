package com.incode.assessment.mapper;

import com.incode.assessment.bootstrap.CompanyFreeJson;
import com.incode.assessment.bootstrap.CompanyPremiumJson;
import com.incode.assessment.dto.CompanyFreeDto;
import com.incode.assessment.dto.CompanyPremiumDto;
import com.incode.assessment.entity.CompanyEntity;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    @Mapping(
            target = "cin",
            expression = "java(entity.getCin())"
    )
    @Mapping(
            target = "name",
            expression = "java(entity.getCompanyName())"
    )
    @Mapping(
            target = "registrationDate",
            expression = "java(formatDate(entity.getRegistrationDate()))"
    )
    @Mapping(
            target = "address",
            expression = "java(entity.getAddress())"
    )
    @Mapping(
            target = "active",
            expression = "java(entity.getActive())"
    )
    CompanyFreeDto toCompanyFreeDto(CompanyEntity entity);

    @Mapping(
            target = "cin",
            expression = "java(json.cin())"
    )
    @Mapping(
            target = "companyName",
            expression = "java(json.name())"
    )
    @Mapping(
            target = "registrationDate",
            expression = "java(java.time.LocalDate.parse(json.registrationDate()))"
    )
    @Mapping(
            target = "address",
            expression = "java(json.address())"
    )
    @Mapping(
            target = "active",
            expression = "java(json.active())"
    )
    CompanyEntity toEntity(CompanyFreeJson json);

    @Mapping(
            target = "companyIdentificationNumber",
            expression = "java(entity.getCin())"
    )
    @Mapping(
            target = "companyName",
            expression = "java(entity.getCompanyName())"
    )
    @Mapping(
            target = "registrationDate",
            expression = "java(formatDate(entity.getRegistrationDate()))"
    )
    @Mapping(
            target = "companyFullAddress",
            expression = "java(entity.getAddress())"
    )
    @Mapping(
            target = "active",
            expression = "java(entity.getActive())"
    )
    CompanyPremiumDto toCompanyPremiumDto(CompanyEntity entity);

    @Mapping(
            target = "cin",
            expression = "java(json.companyIdentificationNumber())"
    )
    @Mapping(
            target = "companyName",
            expression = "java(json.companyName())"
    )
    @Mapping(
            target = "registrationDate",
            expression = "java(java.time.LocalDate.parse(json.registrationDate()))"
    )
    @Mapping(
            target = "address",
            expression = "java(json.fullAddress())"
    )
    @Mapping(
            target = "active",
            expression = "java(json.active())"
    )
    CompanyEntity toEntity(CompanyPremiumJson json);

    default String formatDate(LocalDate date) {
        return date != null ? date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) : null;
    }
}