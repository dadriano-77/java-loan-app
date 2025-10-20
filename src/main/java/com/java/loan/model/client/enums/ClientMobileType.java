package com.java.loan.model.client.enums;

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
