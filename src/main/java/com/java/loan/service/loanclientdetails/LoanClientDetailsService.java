package com.java.loan.service.loanclientdetails;

import com.java.loan.dto.loan.request.LoanDetailsViewDTO;
import org.springframework.stereotype.Service;

@Service
public interface LoanClientDetailsService {
    LoanDetailsViewDTO getLoanDetails(Long loanId);
}
