package com.java.loan.model.enums;

public enum DocumentRequirementTypeEnum {

    PRIMARY("PRIMARY"),
    SUPPLEMENTARY_PRIMARY("SUPPLEMENTARY"),
    APPRAISAL("APPRAISAL"),
    COLLATERAL("COLLATERAL");

    private final String value;

    DocumentRequirementTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
