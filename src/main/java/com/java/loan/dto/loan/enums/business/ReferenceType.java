package com.java.loan.dto.loan.enums.business;

import lombok.Getter;

@Getter
public enum ReferenceType {
    SUPPLIER("SUPPLIER"),
    CUSTOMER("CUSTOMER");

    private final String value;
    ReferenceType(String value) {
        this.value = value;
    }
}
