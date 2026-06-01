package com.incode.assessment.dto.response;

import com.incode.assessment.dto.CompanyResponse;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

public record BackendServiceResponseDto(

    String verificationId,

    String query,

    CompanyResponse result,

    List<CompanyResponse> otherResults
){
}
