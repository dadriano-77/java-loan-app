package com.java.loan.dto.client.business;

import com.java.loan.model.client.enums.business.CreditCardOwnershipType;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BusinessCreditCardsDTO {
    private Long id;
    private String financialInstitution;
    private BigDecimal creditLimit;
    private BigDecimal outstandingBalance;
    private CreditCardOwnershipType ownershipType;
}
