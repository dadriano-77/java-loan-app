package com.java.loan.mapper;

import com.java.loan.dto.client.ContactDTO;
import com.java.loan.dto.client.GovernmentIdDTO;
import com.java.loan.dto.client.business.*;
import com.java.loan.dto.client.business.isp.BusinessISPBusinessDetailsDTO;
import com.java.loan.dto.client.business.isp.BusinessISPHomeAddressDTO;
import com.java.loan.dto.client.business.isp.BusinessISPProfileDTO;
import com.java.loan.dto.client.business.isp.BusinessISPSpouseProfileDTO;
import com.java.loan.model.client.Contact;
import com.java.loan.model.client.GovernmentId;
import com.java.loan.model.client.business.*;
import com.java.loan.model.client.business.isp.BusinessISPBusinessDetails;
import com.java.loan.model.client.business.isp.BusinessISPHomeAddress;
import com.java.loan.model.client.business.isp.BusinessISPProfile;
import com.java.loan.model.client.business.isp.BusinessISPSpouseProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface BusinessISPMapper {

    @Mapping(source = "civilStatus", target = "civilStatus")
    @Mapping(source = "gender", target = "gender")
    @Mapping(source = "clientSubType", target = "clientSubType")
    BusinessISPProfile toEntity(BusinessISPProfileDTO dto);

    BusinessISPSpouseProfile toEntity(BusinessISPSpouseProfileDTO dto);

    @Mapping(source = "ownership", target = "ownership")
    BusinessISPHomeAddress toEntity(BusinessISPHomeAddressDTO dto);

    @Mapping(source = "firmSize", target = "firmSize")
    BusinessISPBusinessDetails toEntity(BusinessISPBusinessDetailsDTO dto);

    @Mapping(source = "ownership", target = "ownership")
    BusinessAddress toEntity(BusinessAddressDTO dto);

    @Mapping(source = "firmSize", target = "firmSize")
    List<BusinessRegistration> toBusinessRegistrationList(List<BusinessRegistrationDTO> dtoList);

    @Mapping(source = "referenceType", target = "referenceType")
    List<TopTradeReferences> toTopTradeReferencesList(List<TopTradeReferencesDTO> dtoList);

    @Mapping(source = "accountOwnership", target = "accountOwnership")
    List<BusinessExistingDepositAccounts> toBusinessExistingDepositAccountsList(List<BusinessExistingDepositAccountsDTO> dtoList);

    List<BusinessExistingLoans> toBusinessExistingLoansList(List<BusinessExistingLoansDTO> dtoList);

    @Mapping(source = "ownershipType", target = "ownershipType")
    List<BusinessCreditCards> toBusinessCreditCardsList(List<BusinessCreditCardsDTO> dtoList);

    BusinessFinancialDetails toEntity(BusinessFinancialDetailsDTO dto);

    @Mapping(target = "contactType")
    @Mapping(target = "mobileType")
    List<Contact> toContactEntityList(List<ContactDTO> dtoList);

    List<GovernmentId> toGovernmentIdEntityList(List<GovernmentIdDTO> dtoList);

    @Mapping(source = "clientLoan.clientId", target = "clientId")
    BusinessISPProfileDTO toDto(BusinessISPProfile entity);

    BusinessISPSpouseProfileDTO toDto(BusinessISPSpouseProfile entity);
    BusinessISPHomeAddressDTO toDto(BusinessISPHomeAddress entity);
    ContactDTO toDto(Contact entity);
    GovernmentIdDTO toDto(GovernmentId entity);
    BusinessISPBusinessDetailsDTO toDto(BusinessISPBusinessDetails entity);
    BusinessAddressDTO toDto(BusinessAddress entity);
    BusinessRegistrationDTO toDto(BusinessRegistration entity);
    TopTradeReferencesDTO toDto(TopTradeReferences entity);
    BusinessFinancialDetailsDTO toDto(BusinessFinancialDetails entity);
    BusinessExistingDepositAccountsDTO toDto(BusinessExistingDepositAccounts entity);
    BusinessExistingLoansDTO toDto(BusinessExistingLoans entity);
    BusinessCreditCardsDTO toDto(BusinessCreditCards entity);
}
