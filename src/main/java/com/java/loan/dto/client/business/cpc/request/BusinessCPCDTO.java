package com.java.loan.dto.client.business.cpc.request;

import com.java.loan.dto.client.business.*;
import com.java.loan.dto.client.business.cpc.BusinessCPCAuthorizedRepresentativeDTO;
import com.java.loan.dto.client.business.cpc.BusinessCPCProfileDTO;
import com.java.loan.model.client.enums.ClientType;
import lombok.Data;

import java.util.List;

@Data
public class BusinessCPCDTO {
    private ClientType clientType;
    private BusinessCPCProfileDTO profile;
    private BusinessAddressDTO businessAddress;
    private List<BusinessRegistrationDTO> businessRegistrations;
    private List<BusinessCPCAuthorizedRepresentativeDTO> authorizedRepresentatives;
    private List<TopTradeReferencesDTO> topTradeReferences;
    private BusinessFinancialDetailsDTO financialDetails;
    private List<BusinessExistingDepositAccountsDTO> existingDepositAccounts;
    private List<BusinessExistingLoansDTO> existingLoans;
    private List<BusinessCreditCardsDTO> creditCards;
}
