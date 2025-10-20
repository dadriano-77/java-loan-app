package com.java.hris.model.enums;

public enum BloodTypeEnum {

    O_PLUS("O+"), 
    O_MINUS("O-"),

    A_PLUS("A+"), 
    A_MINUS("A-"),

    B_PLUS("B+"), 
    B_MINUS("B-"),

    AB_PLUS("AB+"), 
    AB_MINUS("AB-"),

    NOT_DISCLOSED("NOT_DISCLOSED");

    private final String value;

    BloodTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

}
