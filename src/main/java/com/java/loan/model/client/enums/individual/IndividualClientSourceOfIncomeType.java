package com.java.loan.model.client.enums.individual;

import lombok.Getter;

@Getter
public enum IndividualClientSourceOfIncomeType {
    BUSINESS("BUSINESS"),
    EMPLOYED_PRIVATE_SECTOR("EMPLOYED_PRIVATE_SECTOR"),
    EMPLOYED_GOVERNMENT("EMPLOYED_GOVERNMENT"),
    SELF_EMPLOYED("SELF_EMPLOYED"),
    FREELANCER("FREELANCER"),
    OFW("OFW"),
    OTHER("OTHER");

    private final String value;

    IndividualClientSourceOfIncomeType(String value) {
        this.value = value;
    }
}
