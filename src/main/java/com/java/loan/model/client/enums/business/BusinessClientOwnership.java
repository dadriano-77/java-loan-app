package com.java.loan.model.client.enums.business;

import lombok.Getter;

@Getter
public enum BusinessClientOwnership {
    OWNED_UNENCUMBERED("OWNED_UNENCUMBERED"),
    OWNED_MORTGAGED("OWNED_MORTGAGED"),
    RENTED("RENTED"),
    LIVING_WITH_RELATIVES("LIVING_WITH_RELATIVES");

    private final String value;

    BusinessClientOwnership(String value) {
        this.value = value;
    }
}
