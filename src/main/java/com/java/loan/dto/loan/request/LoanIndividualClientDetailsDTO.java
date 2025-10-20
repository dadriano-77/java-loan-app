package com.java.loan.dto.loan.request;

import com.java.loan.dto.client.individual.request.IndividualClientRequestDTO;
import com.java.loan.model.Loan;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanIndividualClientDetailsDTO implements LoanDetailsViewDTO{
    private Loan loan;
    private IndividualClientRequestDTO client;
}
