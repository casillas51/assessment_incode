package com.incode.assessment.mapper;

import com.incode.assessment.dto.VerificationDto;
import com.incode.assessment.entity.VerificationEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VerificationMapper {

    VerificationDto toDto(VerificationEntity entity);

    VerificationEntity toEntity(VerificationDto dto);
}
