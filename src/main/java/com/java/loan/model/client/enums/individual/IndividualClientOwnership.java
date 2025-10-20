package com.java.loan.model.client.enums.individual;

import lombok.Getter;

@Getter
public enum IndividualClientOwnership {
    OWNED("OWNED"),
    RENTED("RENTED"),
    MORTGAGED("MORTGAGED"),
    USED_FREE("USED_FREE"),
    LIVING_WITH_RELATIVE("LIVING_WITH_RELATIVE");

    private final String value;

    IndividualClientOwnership(String value) {
        this.value = value;
    }
}
