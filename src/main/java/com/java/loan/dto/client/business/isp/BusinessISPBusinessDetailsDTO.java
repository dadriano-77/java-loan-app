package com.java.loan.dto.client.business.isp;

import com.java.loan.model.client.enums.business.FirmSize;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BusinessISPBusinessDetailsDTO {
    private Long id;
    private String tradeName;
    private Integer yearsOfOperation;
    private Integer numberOfBranches;
    private String socialMedia;
    private Boolean hasFemaleManager;
    private Boolean hasFemaleHeadOfficer;
    private String natureOfBusiness;
    private String businessActivity;
    private FirmSize firmSize;
    private BigDecimal annualSales;
    private Integer fullTimeEmployees;
    private Integer partTimeEmployees;
}
