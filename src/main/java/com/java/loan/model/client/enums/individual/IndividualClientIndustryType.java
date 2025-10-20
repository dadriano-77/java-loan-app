package com.java.loan.model.client.enums.individual;

import lombok.Getter;

@Getter
public enum IndividualClientIndustryType {
    AGRICULTURE("AGRICULTURE"),
    FISHING("FISHING"),
    CONSTRUCTION("CONSTRUCTION"),
    FINANCIAL_INTERMIDIARIES("FINANCIAL_INTERMIDIARIES"),
    MANUFACTURING("MANUFACTURING"),
    ELECTRICITY("ELECTRICITY"),
    GAS_AND_WATER("GAS_AND_WATER"),
    TRADE("TRADE"),
    TRANSPORTATION("TRANSPORTATION"),
    REAL_ESTATES("REAL_ESTATES"),
    EDUCATION("EDUCATION"),
    HOTEL_AND_RESTAURANTS("HOTEL_AND_RESTAURANTS"),
    OTHER("OTHER");

    private final String value;

    IndividualClientIndustryType(String value) {
        this.value = value;
    }
}
