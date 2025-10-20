package com.java.loan.dto.loan.enums;

public enum SortField {

    ID("ID"),
    LOAN_TYPE("LOAN_TYPE"),
    CLIENT_NAME("CLIENT_NAME"),
    AMOUNT("AMOUNT"),
    STATUS("STATUS"),
    CREATED_AT("DATE"),
    BRANCH_MANAGER("BRANCH_MANAGER");

    private final String value;

    SortField(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
