package com.java.loan.model.client.enums;

import lombok.Getter;

@Getter
public enum ClientContactType {
    HOME("HOME"),
    MOBILE("MOBILE"),
    BUSINESS("BUSINESS"),
    EMAIL("EMAIL");

    private final String value;

    ClientContactType(String value) {
        this.value = value;
    }
}
