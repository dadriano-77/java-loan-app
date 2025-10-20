package com.java.hris.model.enums;

public enum CivilStatusEnum {

    SINGLE("SINGLE"),
    MARRIED("MARRIED"),
    WIDOWED("WIDOWED"),
    LEGALLY_SEPARATED("LEGALLY_SEPARATED");

    private final String value;

    CivilStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

}
