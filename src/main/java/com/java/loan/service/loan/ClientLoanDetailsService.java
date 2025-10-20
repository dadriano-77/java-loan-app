package com.java.loan.service.loan;

import com.java.loan.dto.client.business.cpc.request.BusinessCPCDTO;
import com.java.loan.dto.client.business.isp.request.BusinessISPDTO;
import com.java.loan.dto.client.individual.request.IndividualClientRequestDTO;
import com.java.loan.model.Loan;
import com.java.loan.model.client.ClientLoan;

public interface ClientLoanDetailsService {

    ClientLoan createCopyClientIndividualDetails(String clientId, Loan loan, IndividualClientRequestDTO dto);
    ClientLoan createCopyClientBusinessISPDetails(String clientId, Loan loan, BusinessISPDTO dto);
    ClientLoan createCopyClientBusinessCPCDetails(String clientId, Loan loan, BusinessCPCDTO dto);
}
