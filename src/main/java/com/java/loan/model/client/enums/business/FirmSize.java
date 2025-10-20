package com.java.loan.model.client.enums.business;

import lombok.Getter;

@Getter
public enum FirmSize {
    MICRO("MICRO"),
    SMALL("SMALL"),
    MEDIUM("MEDIUM");

    private final String value;

    FirmSize(String value) {
        this.value = value;
    }
}
