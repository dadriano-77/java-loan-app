package com.java.loan.model.client.enums.individual;

import lombok.Getter;

@Getter
public enum IndividualClientAddressType {
    PERMANENT("PERMANENT"),
    PRESENT("PRESENT"),
    PREVIOUS("PREVIOUS");

    private final String value;

    IndividualClientAddressType(String value) {
        this.value = value;
    }
}
