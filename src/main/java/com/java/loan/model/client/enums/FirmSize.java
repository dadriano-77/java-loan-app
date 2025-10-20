package com.java.loan.model.client.enums;

public enum FirmSize {
    MICRO("MICRO"),
    SMALL("SMALL"),
    MEDIUM("MEDIUM");

    private final String value;

    FirmSize(String value) {
        this.value = value;
    }

    public String getValue() {return value;}
}
