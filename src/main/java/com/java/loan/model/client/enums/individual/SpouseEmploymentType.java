package com.java.loan.model.client.enums.individual;

import lombok.Getter;

@Getter
public enum SpouseEmploymentType {
    SEPARATE_BUSINESS("SEPARATE_BUSINESS"),
    EMPLOYED("EMPLOYED"),
    SELF_EMPLOYED("SELF_EMPLOYED");

    private final String value;

    SpouseEmploymentType(String value) {
        this.value = value;
    }
}
