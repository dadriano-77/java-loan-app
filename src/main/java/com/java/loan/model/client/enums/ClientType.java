package com.java.loan.model.client.enums;

import lombok.Getter;

@Getter
public enum ClientType {
    INDIVIDUAL("INDIVIDUAL"),
    BUSINESS_ISP("BUSINESS_ISP"),
    BUSINESS_CPC("BUSINESS_CPC");

    private final String value;

    ClientType(String value) {
        this.value = value;
    }

}
