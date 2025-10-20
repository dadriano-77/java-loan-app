package com.java.loan.dto.client.individual.request;

import com.java.loan.dto.client.ContactDTO;
import com.java.loan.dto.client.GovernmentIdDTO;
import com.java.loan.dto.client.PersonnelRelationDTO;
import com.java.loan.dto.client.ReferralInfoDTO;
import com.java.loan.dto.client.individual.*;
import com.java.loan.model.client.enums.ClientType;
import lombok.Data;

import java.util.List;

@Data
public class IndividualClientRequestDTO {
    private ClientType clientType;
    private IndividualClientProfileDTO profile;
    private List<ContactDTO> contacts;
    private List<IndividualClientAddressDTO> addresses;
    private IndividualClientSpouseProfileDTO spouse;
    private List<GovernmentIdDTO> governmentIds;
    private IndividualClientIncomeDetailsDTO incomeDetails;
    private IndividualClientSpouseIncomeDetailsDTO spouseIncomeDetails;
    private List<IndividualClientBusinessTradeReferenceDTO> tradeReferences;
    private List<IndividualClientOtherReferenceDTO> otherReferences;
    private ReferralInfoDTO referralInfo;
    private PersonnelRelationDTO personnelRelation;
}
