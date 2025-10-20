package com.java.loan.model.client.enums.business;

public enum BusinessCPCSubType {
    COOPERATIVE("COOPERATIVE"),
    PARTNERSHIP("PARTNERSHIP"),
    ONE_PERSON_CORPORATION("ONE_PERSON_CORPORATION"),
    CORPORATION("CORPORTAION"),
    NOT_APPLICABLE("NOT_APPLICABLE");

    private final String value;

    BusinessCPCSubType(String value) { this.value =  value; }
}
