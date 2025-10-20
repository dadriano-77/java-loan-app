package com.java.loan.dto.loan;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoanSummaryDTO {

    private Integer draftLoans;
    private Integer approvedLoans;
    private Integer pendingLoans;
    private Integer underReviewLoans;
    private Integer newApplicationLoans;
}
