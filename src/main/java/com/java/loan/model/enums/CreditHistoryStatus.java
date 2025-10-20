package com.java.loan.model.enums;

public enum CreditHistoryStatus {

    EXISTING_LOAN("EXISTING_LOAN"),
    FULLY_SETTLED("FULLY_SETTLED"),
    NOT_APPLICABLE("NOT_APPLICABLE");

    private final String value;

    CreditHistoryStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
