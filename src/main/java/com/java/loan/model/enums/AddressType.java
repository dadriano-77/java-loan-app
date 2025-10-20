package com.java.loan.model.enums;

public enum AddressType {

    BUSINESS("BUSINESS"),
    EMPLOYMENT("EMPLOYMENT"),
    COLLATERAL("COLLATERAL"),
    PERSONAL("PERSONAL"),
    NOT_APPLICABLE("NOT_APPLICABLE");

    private final String value;

    AddressType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
