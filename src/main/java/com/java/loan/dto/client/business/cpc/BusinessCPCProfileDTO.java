package com.java.loan.dto.client.business.cpc;

import com.java.loan.model.client.enums.business.BusinessCPCSubType;
import com.java.loan.model.client.enums.business.FirmSize;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BusinessCPCProfileDTO {
    private Long id;
    private BusinessCPCSubType clientSubType;
    private String businessName;
    private String tin;
    private String socialMedia;
    private Integer yearsOfOperation;
    private Integer numberOfBranches;
    private Integer numberOfSubsidiaries;
    private String natureOfBusiness;
    private String businessActivity;
    @JsonProperty("isMajorityOwnedByFemale")
    private Boolean isMajorityOwnedByFemale;
    @JsonProperty("isFemaleLed")
    private Boolean isFemaleLed;
    private FirmSize firmSize;
    private BigDecimal annualSales;
    private Integer fullTimeEmployees;
    private Integer partTimeEmployees;
    private String clientId;
}
