package com.incode.assessment.entity;

import com.incode.assessment.enums.CompanySource;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "verifications")
public class VerificationEntity {

    @Id
    private String verificationId;

    private String queryText;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CompanySource source;

    private Integer totalResults;

    private LocalDateTime createdAt;
}
