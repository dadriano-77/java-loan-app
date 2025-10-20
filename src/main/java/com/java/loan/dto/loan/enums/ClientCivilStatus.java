package com.java.loan.dto.loan.enums;

import lombok.Getter;

@Getter
public enum ClientCivilStatus {
    SINGLE("SINGLE"),
    MARRIED("MARRIED"),
    WIDOWED("WIDOWED"),
    SEPARATED("SEPARATED"),
    LEGALLY_SEPARATED("LEGALLY_SEPARATED");

    private final String value;

    ClientCivilStatus(String value) {
        this.value = value;
    }
}
