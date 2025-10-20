package com.java.loan.dto.loan.enums.business;

import lombok.Getter;

@Getter
public enum AccountOwnershipType {
    PERSONAL("PERSONAL"),
    BUSINESS_MERCHANT("BUSINESS_MERCHANT");

    private final String value;

    AccountOwnershipType(String value) {
        this.value = value;
    }
}
