package com.incode.assessment.dto.response;

import java.time.LocalDateTime;

public record ApiMetadata(
        LocalDateTime timestamp,
        String verificationId,
        String path,
        String method
) {
}