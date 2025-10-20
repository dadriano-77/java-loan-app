package com.java.loan.model.enums;

public enum LoanStatus {

    APPROVED("APPROVED"),
    IN_REVIEW("IN_REVIEW"),
    DRAFT("DRAFT"),
    NEW("NEW");

    private final String value;

    LoanStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
