package com.java.loan.model.enums;

public enum EmploymentType {

    BUSINESS("BUSINESS"),
    SELF_EMPLOYED("SELF_EMPLOYED"),
    EMPLOYED("EMPLOYED"),
    NOT_APPLICABLE("NOT_APPLICABLE");


    private final String value;

    EmploymentType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
