package com.java.loan.dto.client.individual;

import com.java.loan.model.client.enums.individual.IndividualClientIndustryType;
import com.java.loan.model.client.enums.individual.IndividualClientSourceOfIncomeType;
import lombok.Data;

@Data
public class IndividualClientIncomeDetailsDTO {
    private Long id;
    private IndividualClientIndustryType natureOfBusiness;
    private IndividualClientSourceOfIncomeType sourceOfIncome;
    private String businessOwnershipPercentage;
    private String employerOrBusinessName;
    private String tenure;
    private String position;
    private String employmentAddress;
    private String otherSourceOfIncome;
    private String otherTenure;
    private String mainMonthlyIncome;
    private String otherMonthlyIncome;
    private String totalMonthlyIncome;
}
