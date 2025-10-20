package com.java.loan.model.enums;

public enum CollateralType {

    RESIDENTIAL("RESIDENTIAL"),
    COMMERCIAL("COMMERCIAL"),
    INDUSTRIAL("INDUSTRIAL"),
    AGRICULTURAL("AGRICULTURAL"),
    NOT_APPLICABLE("NOT_APPLICABLE");

    private final String value;

    CollateralType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
