package com.java.loan.model.enums;

public enum PropertyType {

    VACANT_LOT("VACANT_LOT"),
    HOUSE_AND_LOT("HOUSE_AND_LOT"),
    TOWNHOUSE("TOWNHOUSE"),
    CONDOMINIUM("CONDOMINIUM"),
    FACTORY_WAREHOUSE("FACTORY_WAREHOUSE"),
    NOT_APPLICABLE("NOT_APPLICABLE");

    private final String value;

    PropertyType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
