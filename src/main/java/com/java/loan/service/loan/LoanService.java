package com.java.loan.service.loan;

import com.java.loan.dto.client.request.NewClientLoanRequestDTO;
import com.java.loan.dto.loan.DecoupledLoanTableDTO;
import com.java.loan.dto.loan.LoanSummaryDTO;
import com.java.loan.dto.loan.YearReviewDTO;
import com.java.loan.dto.loan.request.LoanTableRequest;
import com.java.loan.model.Loan;
import org.springframework.data.domain.Page;


import java.util.List;

public interface LoanService {

    Loan createLoan(Loan loan);
    Loan updateLoan(Long id, Loan loan);
    Loan getLoanById(Long id);
    Loan saveAsDraft(Loan loan);
    LoanSummaryDTO getLoanSummary();
    List<YearReviewDTO> getYearReview();
    Page<DecoupledLoanTableDTO> getAllLoans(
            LoanTableRequest req);
    Integer getChartIncrement();
    void updateChartIncrement(Integer increment);
    Loan submitLoan(Loan loan);
    Loan submitLoanWithNewClient(String clientId, NewClientLoanRequestDTO newClientLoanRequestDTO);



}
