package com.java.loan.dto.loan;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class CollateralReLoanDTO {

    private Long id;
    private LocalDateTime reLoanDateTime;
    private String appraiserNumber;
    private String cmap;
    private String nfis;
    private String branchOfficer;
    private String borrowerFirstName;
    private String borrowerLastName;
    private String borrowerMiddleName;
    private String borrowerSuffix;
    private String ownerOfTitle;
    private String propertyAreaInSquareMeters;
    private String nameCollateralDocument;
    private String transferCertificateOfTitle;
    private String taxDeclarationTitleNumber;
    private String spouseValidIdName;
    private LocalDate previousAppraisalReportDate;
    private String remarks;
}
