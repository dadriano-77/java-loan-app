package com.java.loan.model.client.enums.individual;

import lombok.Getter;

@Getter
public enum IndividualClientTradeType {
    MAJOR_CUSTOMER("MAJOR_CUSTOMER"),
    MAJOR_SUPPLIER("MAJOR_SUPPLIER");

    private final String value;

    IndividualClientTradeType(String value) {
        this.value = value;
    }
}
