package com.java.loan.dto.loan;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class CollateralClearanceDTO {
    private Long id;
    private Long loanId;
    private String applicationId;
    private String loanType;
    private String loanSubType;
    private LocalDate clearanceDate;
    private String branchManager;
    private String borrower;
    private String ownerOfTitle;
    private List<CollateralDocumentDTO> documents;
    private String remarks;
}
