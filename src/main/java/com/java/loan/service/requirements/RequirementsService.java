package com.java.loan.service.requirements;

import com.java.loan.dto.loan.RequirementsViewDTO;

public interface RequirementsService {
    RequirementsViewDTO getRequirementsForLoan(Long loanId);
}
