package com.java.loan.dto.client.request;

import com.java.loan.dto.client.business.cpc.request.BusinessCPCDTO;
import com.java.loan.dto.client.business.isp.request.BusinessISPDTO;
import com.java.loan.dto.client.individual.request.IndividualClientRequestDTO;
import com.java.loan.model.Loan;
import com.java.loan.model.client.enums.ClientType;
import lombok.Data;

@Data
public class NewClientLoanRequestDTO {

    private ClientType clientType;
    private IndividualClientRequestDTO individualClient;
    private BusinessISPDTO businessISP;
    private BusinessCPCDTO businessCPC;
    private Loan loan;
    private String clientId;
}
