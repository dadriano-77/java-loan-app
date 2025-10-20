package com.java.loan.mapper;

import com.java.loan.dto.client.business.*;
import com.java.loan.dto.client.business.cpc.BusinessCPCAuthorizedRepresentativeDTO;
import com.java.loan.dto.client.business.cpc.BusinessCPCProfileDTO;
import com.java.loan.model.client.business.*;
import com.java.loan.model.client.business.cpc.BusinessCPCAuthorizedRepresentative;
import com.java.loan.model.client.business.cpc.BusinessCPCProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BusinessCPCMapper {

    @Mapping(source = "firmSize", target = "firmSize")
    BusinessCPCProfile toEntity(BusinessCPCProfileDTO dto);

    @Mapping(source = "ownership", target = "ownership")
    BusinessAddress toEntity(BusinessAddressDTO dto);

    BusinessRegistration toEntity(BusinessRegistrationDTO dto);

    @Mapping(source = "gender", target = "gender")
    BusinessCPCAuthorizedRepresentative toEntity(BusinessCPCAuthorizedRepresentativeDTO dto);

    @Mapping(source = "referenceType", target = "referenceType")
    TopTradeReferences toEntity(TopTradeReferencesDTO dto);

    BusinessFinancialDetails toEntity(BusinessFinancialDetailsDTO dto);

    @Mapping(source = "accountOwnership", target = "accountOwnership")
    BusinessExistingDepositAccounts toEntity(BusinessExistingDepositAccountsDTO dto);

    BusinessExistingLoans toEntity(BusinessExistingLoansDTO dto);

    @Mapping(source = "ownershipType", target = "ownershipType")
    BusinessCreditCardsDTO toEntity(BusinessCreditCardsDTO dto);

    @Mapping(source = "firmSize", target = "firmSize")
    List<BusinessRegistration> toBusinessRegistrationList(List<BusinessRegistrationDTO> dtoList);

    @Mapping(source = "gender", target = "gender")
    List<BusinessCPCAuthorizedRepresentative> toAuthorizedRepresentativeList(List<BusinessCPCAuthorizedRepresentativeDTO> dtoList);

    @Mapping(source = "referenceType", target = "referenceType")
    List<TopTradeReferences> toTopTradeReferencesList(List<TopTradeReferencesDTO> dtoList);

    @Mapping(source = "accountOwnership", target = "accountOwnership")
    List<BusinessExistingDepositAccounts> toBusinessExistingDepositAccountsList(List<BusinessExistingDepositAccountsDTO> dtoList);

    List<BusinessExistingLoans> toBusinessExistingLoansList(List<BusinessExistingLoansDTO> dtoList);

    @Mapping(source = "ownershipType", target = "ownershipType")
    List<BusinessCreditCards> toBusinessCreditCardsList(List<BusinessCreditCardsDTO> dtoList);
}
