package com.incode.assessment.service;

import com.incode.assessment.dto.VerificationDto;

public interface VerificationService {

    boolean existsVerification(String verificationId);

    void saveVerification(VerificationDto  verificationDto);

    VerificationDto findVerification(String verificationId);

}
