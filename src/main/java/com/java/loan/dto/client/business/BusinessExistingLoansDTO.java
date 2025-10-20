package com.java.loan.dto.client.business;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BusinessExistingLoansDTO {
    private Long id;
    private String financialInstitution;
    private BigDecimal loanAmount;
    private String dateGranted;
    private String maturityDate;
    private BigDecimal outstandingBalance;
    private String collateralsOffered;
}
