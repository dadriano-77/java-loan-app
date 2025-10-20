package com.java.loan.model.enums;

public enum AddressOwnership {

    OWNED_UNENCUMBERED("OWNED_UNENCUMBERED"),
    OWNED("OWNED_MORTGAGED"),
    RENTED("RENTED"),
    USED_FREE("USED_FREE"),
    LIVING_WITH_RELATIVES("LIVING_WITH_RELATIVES"),
    NOT_APPLICABLE("NOT_APPLICABLE");

    private final String value;

    AddressOwnership(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
