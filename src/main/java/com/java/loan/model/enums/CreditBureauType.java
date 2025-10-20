package com.java.loan.model.enums;

public enum CreditBureauType {
    CMAP("CMAP"),
    CIC("CIC"),
    NFIS("NFIS");

    private final String value;

    CreditBureauType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
