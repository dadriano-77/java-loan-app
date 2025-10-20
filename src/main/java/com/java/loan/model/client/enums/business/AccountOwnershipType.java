package com.java.loan.model.client.enums.business;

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
