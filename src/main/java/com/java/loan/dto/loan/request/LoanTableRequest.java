package com.java.loan.dto.loan.request;

import com.java.loan.dto.loan.enums.SortDirection;
import com.java.loan.dto.loan.enums.SortField;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.domain.Pageable;

@Data
@Builder
public class LoanTableRequest {

    private Pageable pageable;
    private String searchTerm;
    private String filterByStatus;
    private String filterByLoanType;
    private String filterByBranchManager;
    private SortField sortField;
    private SortDirection sortBy;
}
