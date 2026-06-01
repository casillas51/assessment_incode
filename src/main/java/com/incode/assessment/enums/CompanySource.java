package com.incode.assessment.enums;

import lombok.ToString;

public enum CompanySource {
    FREE("Free"),
    PREMIUM("Premium");

    private final String name;

    CompanySource(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
