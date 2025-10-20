package com.java.loan.dto.loan.enums;

public enum Months {
    JAN(1, "JAN"),
    FEB(2, "FEB"),
    MAR(3, "MAR"),
    APR(4, "APR"),
    MAY(5, "MAY"),
    JUN(6, "JUN"),
    JUL(7, "JUL"),
    AUG(8, "AUG"),
    SEP(9, "SEP"),
    OCT(10, "OCT"),
    NOV(11, "NOV"),
    DEC(12, "DEC");

    private final int number;
    private final String value;

    Months(int number, String value) {
        this.number = number;
        this.value = value;
    }

    public int getNumber() {
        return number;
    }

    public String getValue() {
        return value;
    }
}
