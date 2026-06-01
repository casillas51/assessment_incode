package com.incode.assessment.dto.response;

import java.util.List;

public record ApiError(
        String code,
        String message,
        List<String> details
) {
}
