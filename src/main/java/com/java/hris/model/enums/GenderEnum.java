package com.java.hris.model.enums;

public enum GenderEnum {

    MALE("MALE"), FEMALE("FEMALE");

    private final String value;

    GenderEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

}
