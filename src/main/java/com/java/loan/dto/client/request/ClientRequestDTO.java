package com.java.loan.dto.client.request;

import com.java.loan.dto.client.business.cpc.request.BusinessCPCDTO;
import com.java.loan.dto.client.business.isp.request.BusinessISPDTO;
import com.java.loan.dto.client.individual.request.IndividualClientRequestDTO;
import com.java.loan.model.client.enums.ClientType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;


@Data
@AllArgsConstructor
@Builder
public class ClientRequestDTO {
    private ClientType clientType;
    private IndividualClientRequestDTO individualClient;
    private BusinessISPDTO businessISP;
    private BusinessCPCDTO businessCPC;
}
