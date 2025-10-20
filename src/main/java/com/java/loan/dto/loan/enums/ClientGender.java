package com.java.loan.dto.loan.enums;

import lombok.Getter;

@Getter
public enum ClientGender {
    MALE("MALE"), FEMALE("FEMALE");

    private final String value;

    ClientGender(String value) {
        this.value = value;
    }
}
