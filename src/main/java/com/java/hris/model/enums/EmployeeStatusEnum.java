package com.java.hris.model.enums;

public enum EmployeeStatusEnum {

    ACTIVE("ACTIVE"),
    INACTIVE("INACTIVE"),
    RESIGNED("RESIGNED"),
    TERMINATED("TERMINATED"),
    RETIRED("RETIRED");

    private final String value;

    EmployeeStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

}
