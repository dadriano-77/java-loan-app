package com.java.loan.dto.loan.enums.business;

import lombok.Getter;

@Getter
public enum CreditCardOwnershipType {
    PERSONAL("PERSONAL"),
    BUSINESS("BUSINESS");

    private final String value;

    CreditCardOwnershipType(String value) {
        this.value = value;
    }
}
