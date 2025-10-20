package com.java.loan.dto.loan;

import java.time.ZonedDateTime;

public record DecoupledLoanTableDTO(
        Long id,
        String clientName,
        String loanType,
        Double loanAmount,
        Double approvedLoanAmount,
        ZonedDateTime createdAt,
        String status,
        String branchManagerApproval
) {}
