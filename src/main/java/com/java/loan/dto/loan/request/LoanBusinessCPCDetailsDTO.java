package com.java.loan.dto.loan.request;

import com.java.loan.dto.client.business.cpc.request.BusinessCPCDTO;
import com.java.loan.model.Loan;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanBusinessCPCDetailsDTO implements LoanDetailsViewDTO {
    private Loan loan;
    private BusinessCPCDTO client;
}

