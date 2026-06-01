package com.incode.assessment.service;

import com.incode.assessment.exception.company.CompanyNotFoundException;

import java.util.List;

public interface CompanySearchService<T> {

    List<T> searchCompanies(String query);

    default <E> void validateNotEmpty(List<E> result, String query) {
        if (result == null || result.isEmpty()) {
            throw new CompanyNotFoundException(query);
        }
    }

}
