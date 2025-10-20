package com.java.loan.dto.loan.enums;

import lombok.Getter;

@Getter
public enum ClientMobileType {
    PREPAID("PREPAID"),
    POSTPAID("POSTPAID");

    private final String value;

    ClientMobileType(String value) {
        this.value = value;
    }
}
