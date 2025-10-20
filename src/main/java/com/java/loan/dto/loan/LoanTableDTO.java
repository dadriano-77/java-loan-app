package com.java.loan.dto.loan;



public interface LoanTableDTO {

    Long getId();
    String getClientName();
    String getLoanType();
    Double getLoanAmount();
    Double getApprovedLoanAmount();
    String getStatus();
    String getBranchManagerApproval();
}
