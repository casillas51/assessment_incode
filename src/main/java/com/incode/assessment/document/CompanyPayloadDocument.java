package com.incode.assessment.document;

import com.incode.assessment.enums.CompanySource;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@Document(collection = "company_payloads")
public class CompanyPayloadDocument {

    @Id
    private String verificationId;

    private String queryText;

    private LocalDateTime timestamp;

    private Object result;

    private CompanySource source;
}
