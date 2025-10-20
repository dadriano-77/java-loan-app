package com.java.loan.service.loantype;

import com.java.loan.model.LoanType;

import java.util.List;

public interface LoanTypeService {

    LoanType createLoanType(LoanType loanType);
    LoanType updateLoanType(LoanType loanType, Long id);
    LoanType getLoanTypeById(Long id);
    List<LoanType> getAllLoanTypes();
    void deleteLoanType(Long id);
}
