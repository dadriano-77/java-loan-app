package com.java.loan.dto.client.business;

import com.java.loan.model.client.enums.business.AccountOwnershipType;
import lombok.Data;

@Data
public class BusinessExistingDepositAccountsDTO {
    private Long id;
    private String financialInstitution;
    private String accountType;
    private String yearOpened;
    private AccountOwnershipType accountOwnership;
}
