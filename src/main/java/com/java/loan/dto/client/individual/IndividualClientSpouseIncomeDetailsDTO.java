package com.java.loan.dto.client.individual;

import com.java.loan.model.client.enums.individual.SpouseEmploymentType;

import lombok.Data;

@Data
public class IndividualClientSpouseIncomeDetailsDTO {
    private Long id;
    private SpouseEmploymentType employmentType;
    private String employerOrBusinessName;
    private String employmentAddress;
    private String tenure;
    private String otherSourceOfIncome;
    private String otherTenure;
    private String grossMonthlyIncome;
    private String otherMonthlyIncome;
    private String totalMonthlyIncome;
}
