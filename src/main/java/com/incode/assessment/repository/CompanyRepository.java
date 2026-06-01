package com.incode.assessment.repository;

import com.incode.assessment.entity.CompanyEntity;
import com.incode.assessment.enums.CompanySource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyRepository extends JpaRepository<CompanyEntity, Long> {

    Long countBySource(CompanySource source);

    @Query("""
        SELECT c
        FROM CompanyEntity c
        WHERE
            c.source = :source AND
            c.active = true AND (
                LOWER(c.cin) LIKE LOWER(CONCAT('%', :query, '%'))
                OR LOWER(c.companyName) LIKE LOWER(CONCAT('%', :query, '%'))
                OR LOWER(c.address) LIKE LOWER(CONCAT('%', :query, '%'))
                OR STR(c.registrationDate) LIKE CONCAT('%', :query, '%')
            )
        ORDER BY
            CASE
                WHEN LOWER(c.cin) = LOWER(:query) THEN 1
                WHEN LOWER(c.companyName) = LOWER(:query) THEN 2
                WHEN LOWER(c.address) = LOWER(:query) THEN 3
                WHEN STR(c.registrationDate) = :query THEN 4
                ELSE 5
            END,
            c.companyName ASC
    """)
    List<CompanyEntity> searchByQuery(@Param("query")  String query,
                                      @Param("source") CompanySource source);

}
