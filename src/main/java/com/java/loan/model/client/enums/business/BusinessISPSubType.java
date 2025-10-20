package com.java.loan.model.client.enums.business;

public enum BusinessISPSubType {
    INDIVIDUAL("INDIVIDUAL"),
    SOLE_PROPRIETORSHIP("SOLE_PROPRIETORSHIP"),
    NOT_APPLICABLE("NOT_APPLICABLE");

    private final String value;

    BusinessISPSubType(String value) {this.value = value; }
}
