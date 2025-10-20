package com.java.loan.dto.client.business.cpc.request;

import com.java.loan.model.client.enums.business.FirmSize;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BusinessCPCSearchRequestDTO {
    private String businessName;
    private String tin;
    private Integer yearsOfOperation;
    private Integer numberOfBranches;
    private Integer numberOfSubsidiaries;
    private String socialMedia;
    private String natureOfBusiness;
    private String businessActivity;
    private Boolean isMajorityOwnedByFemale;
    private Boolean isFemaleLed;
    private FirmSize firmSize;
    private BigDecimal annualSales;
    private Integer fullTimeEmployees;
    private Integer partTimeEmployees;
}
