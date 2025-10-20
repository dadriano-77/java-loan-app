package com.java.loan.repository;

public interface LoanRowProjection {
    Long getId();
    String getClientId();
    String getLoanType();
    Double getLoanAmount();
    Double getApprovedLoanAmount();
    String getStatus();
    String getBranchManagerApproval();
}
