package com.java.loan.dto.loan.request;

import com.java.loan.model.Loan;

public interface LoanDetailsViewDTO {
    Loan getLoan();
    Object getClient();
}
