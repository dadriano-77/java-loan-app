package com.java.loan.dto.client.business.isp.request;

import com.java.loan.dto.client.ContactDTO;
import com.java.loan.dto.client.GovernmentIdDTO;
import com.java.loan.dto.client.business.*;
import com.java.loan.dto.client.business.isp.BusinessISPBusinessDetailsDTO;
import com.java.loan.dto.client.business.isp.BusinessISPHomeAddressDTO;
import com.java.loan.dto.client.business.isp.BusinessISPProfileDTO;
import com.java.loan.dto.client.business.isp.BusinessISPSpouseProfileDTO;
import com.java.loan.model.client.enums.ClientType;
import lombok.Data;

import java.util.List;

@Data
public class BusinessISPDTO {
    private ClientType clientType;
    private BusinessISPProfileDTO profile;
    private BusinessISPSpouseProfileDTO spouseProfile;
    private BusinessISPHomeAddressDTO homeAddress;
    private List<ContactDTO> contacts;
    private List<GovernmentIdDTO> governmentIds;
    private BusinessISPBusinessDetailsDTO businessDetails;
    private BusinessAddressDTO businessAddress;
    private List<BusinessRegistrationDTO> businessRegistrations;
    private List<TopTradeReferencesDTO> tradeReferences;
    private BusinessFinancialDetailsDTO financialDetails;
    private List<BusinessExistingDepositAccountsDTO> existingDepositAccounts;
    private List<BusinessExistingLoansDTO> existingLoans;
    private List<BusinessCreditCardsDTO> creditCards;
}
