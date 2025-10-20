package com.java.loan.service.collateralreloan;


import com.java.loan.dto.loan.CollateralReLoanDTO;
import com.java.loan.model.CollateralReLoan;
import org.springframework.stereotype.Service;

@Service
public interface CollateralReLoanService {

    CollateralReLoan saveCollateralReLoan(Long loanId, CollateralReLoan collateralReLoan);
    CollateralReLoanDTO getCollateralReLoan(Long reLoanId);
    CollateralReLoanDTO updateCollateralReLoanDetails(Long reLoanId, CollateralReLoanDTO updatedReLoan);

}
