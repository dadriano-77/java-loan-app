package com.java.loan.dto.loan.request;

import com.java.loan.dto.client.business.isp.request.BusinessISPDTO;
import com.java.loan.model.Loan;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanBusinessISPDetailsDTO implements LoanDetailsViewDTO{
    private Loan loan;
    private BusinessISPDTO client;
}
