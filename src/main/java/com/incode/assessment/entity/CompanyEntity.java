package com.incode.assessment.entity;

import com.incode.assessment.enums.CompanySource;
import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "companies")
public class CompanyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cin;

    @Column(name = "company_name")
    private String companyName;

    @Column(name = "registration_date")
    private LocalDate registrationDate;

    private String address;

    private Boolean active;

    @Enumerated(EnumType.STRING)
    private CompanySource source;
}