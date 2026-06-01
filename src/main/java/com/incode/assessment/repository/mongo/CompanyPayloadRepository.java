package com.incode.assessment.repository.mongo;

import com.incode.assessment.document.CompanyPayloadDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyPayloadRepository extends MongoRepository<CompanyPayloadDocument, String> {

}
