package com.incode.assessment.mapper;

import com.incode.assessment.document.CompanyPayloadDocument;
import com.incode.assessment.dto.CompanyPayloadDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompanyPayloadMapper {

    CompanyPayloadDocument toDocument(CompanyPayloadDto dto);

    CompanyPayloadDto toDto(CompanyPayloadDocument document);
}
