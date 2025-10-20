package com.java.loan.service.collateralclearance;

import com.java.loan.dto.loan.CollateralClearanceDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CollateralClearanceService {
    CollateralClearanceDTO saveClearance(Long loanId, CollateralClearanceDTO clearance);
    List<CollateralClearanceDTO> getClearancesByLoanId(Long loanId);
    List<CollateralClearanceDTO> getAllClearances();
}
