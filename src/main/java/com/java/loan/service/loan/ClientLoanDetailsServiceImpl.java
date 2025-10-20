package com.java.loan.service.loan;

import com.java.loan.dto.client.business.cpc.request.BusinessCPCDTO;
import com.java.loan.dto.client.business.isp.request.BusinessISPDTO;
import com.java.loan.dto.client.individual.request.IndividualClientRequestDTO;
import com.java.loan.mapper.BusinessCPCMapper;
import com.java.loan.mapper.BusinessISPMapper;
import com.java.loan.model.Loan;
import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.Contact;
import com.java.loan.model.client.GovernmentId;
import com.java.loan.model.client.business.*;
import com.java.loan.model.client.business.cpc.BusinessCPCAuthorizedRepresentative;
import com.java.loan.model.client.business.cpc.BusinessCPCProfile;
import com.java.loan.model.client.business.isp.BusinessISPBusinessDetails;
import com.java.loan.model.client.business.isp.BusinessISPHomeAddress;
import com.java.loan.model.client.business.isp.BusinessISPProfile;
import com.java.loan.model.client.business.isp.BusinessISPSpouseProfile;
import com.java.loan.repository.client.ClientLoanRepository;
import com.java.loan.repository.client.ContactRepository;
import com.java.loan.repository.client.GovernmentIdRepository;
import com.java.loan.repository.client.business.*;
import com.java.loan.repository.client.business.cpc.BusinessCPCAuthorizedRepresentativesRepository;
import com.java.loan.repository.client.business.cpc.BusinessCPCProfileRepository;
import com.java.loan.repository.client.business.isp.BusinessISPBusinessDetailsRepository;
import com.java.loan.repository.client.business.isp.BusinessISPHomeAddressRepository;
import com.java.loan.repository.client.business.isp.BusinessISPProfileRepository;
import com.java.loan.repository.client.business.isp.BusinessISPSpouseProfileRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientLoanDetailsServiceImpl implements ClientLoanDetailsService {

    private final ClientLoanRepository clientLoanRepository;
    private final BusinessISPProfileRepository ispProfileRepository;
    private final BusinessISPSpouseProfileRepository spouseProfileRepository;
    private final BusinessISPHomeAddressRepository homeAddressRepository;
    private final ContactRepository contactRepository;
    private final GovernmentIdRepository governmentIdRepository;
    private final BusinessISPBusinessDetailsRepository businessDetailsRepository;
    private final BusinessAddressRepository businessAddressRepository;
    private final BusinessRegistrationRepository businessRegistrationRepository;
    private final TopTradeReferencesRepository topTradeReferencesRepository;
    private final BusinessFinancialDetailsRepository businessFinancialDetailsRepository;
    private final BusinessExistingDepositAccountsRepository accountsRepository;
    private final BusinessExistingLoansRepository existingLoansRepository;
    private final BusinessCreditCardsRepository creditCardsRepository;

    private final BusinessCPCProfileRepository cpcProfileRepository;
    private final BusinessAddressRepository addressRepository;
    private final BusinessRegistrationRepository registrationRepository;
    private final BusinessCPCAuthorizedRepresentativesRepository representativesRepository;
    private final TopTradeReferencesRepository referencesRepository;
    private final BusinessFinancialDetailsRepository financialDetailsRepository;
    private final BusinessExistingLoansRepository loansRepository;
    private final BusinessCreditCardsRepository cardsRepository;

    private final BusinessCPCMapper mapperCPC;

    private final BusinessISPMapper mapper;

    @Override
    public ClientLoan createCopyClientIndividualDetails(String clientId, Loan loan, IndividualClientRequestDTO dto) {

        return null;
    }

    @Override
    @Transactional
    public ClientLoan createCopyClientBusinessISPDetails(String clientId,  Loan loan, BusinessISPDTO dto) {
        ClientLoan clientLoan = new ClientLoan();
        clientLoan.setActive(true);
        clientLoan.setClientId(clientId);
        clientLoan.setLoan(loan);
        clientLoanRepository.save(clientLoan);

        BusinessISPProfile ispProfile =
                mapper.toEntity(dto.getProfile());
        ispProfile.setClientLoan(clientLoan);
        ispProfileRepository.save(ispProfile);

        BusinessISPSpouseProfile spouseProfile = mapper.toEntity(dto.getSpouseProfile());
        spouseProfile.setClientLoan(clientLoan);
        spouseProfileRepository.save(spouseProfile);

        BusinessISPHomeAddress homeAddress = mapper.toEntity(dto.getHomeAddress());
        homeAddress.setClientLoan(clientLoan);
        homeAddressRepository.save(homeAddress);

        List<Contact> contacts =
                mapper.toContactEntityList(dto.getContacts());
        contacts.forEach(contact -> contact.setClientLoan(clientLoan));
        contactRepository.saveAll(contacts);

        List<GovernmentId> governmentIds =
                mapper.toGovernmentIdEntityList(dto.getGovernmentIds());
        governmentIds.forEach(id -> id.setClientLoan(clientLoan));
        governmentIdRepository.saveAll(governmentIds);

        BusinessISPBusinessDetails businessDetails = mapper.toEntity(dto.getBusinessDetails());
        businessDetails.setClientLoan(clientLoan);
        businessDetailsRepository.save(businessDetails);

        BusinessAddress businessAddress = mapper.toEntity(dto.getBusinessAddress());
        businessAddress.setClientLoan(clientLoan);
        businessAddressRepository.save(businessAddress);

        List<BusinessRegistration> registrations =
                mapper.toBusinessRegistrationList(dto.getBusinessRegistrations());
        registrations.forEach(registration -> registration.setClientLoan(clientLoan));
        businessRegistrationRepository.saveAll(registrations);

        List<TopTradeReferences> tradeReferences =
                mapper.toTopTradeReferencesList(dto.getTradeReferences());
        tradeReferences.forEach(reference -> reference.setClientLoan(clientLoan));
        topTradeReferencesRepository.saveAll(tradeReferences);

        BusinessFinancialDetails financialDetails = mapper.toEntity(dto.getFinancialDetails());
        financialDetails.setClientLoan(clientLoan);
        businessFinancialDetailsRepository.save(financialDetails);

        List<BusinessExistingDepositAccounts> accountsList =
                mapper.toBusinessExistingDepositAccountsList(dto.getExistingDepositAccounts());
        accountsList.forEach(account -> account.setClientLoan(clientLoan));
        accountsRepository.saveAll(accountsList);

        List<BusinessExistingLoans> loans =
                mapper.toBusinessExistingLoansList(dto.getExistingLoans());
        loans.forEach(businessLoan -> businessLoan.setClientLoan(clientLoan));
        existingLoansRepository.saveAll(loans);

        List<BusinessCreditCards> creditCards =
                mapper.toBusinessCreditCardsList(dto.getCreditCards());
        creditCards.forEach(card -> card.setClientLoan(clientLoan));
        creditCardsRepository.saveAll(creditCards);

        return clientLoan;
    }

    @Override
    public ClientLoan createCopyClientBusinessCPCDetails(String clientId, Loan loan, BusinessCPCDTO dto) {
        ClientLoan clientLoan = new ClientLoan();
        clientLoan.setActive(true);
        clientLoan.setClientId(clientId);
        clientLoan.setLoan(loan);
        clientLoanRepository.save(clientLoan);

        BusinessCPCProfile cpcProfile =
                mapperCPC.toEntity(dto.getProfile());
        cpcProfile.setClientLoan(clientLoan);
        cpcProfileRepository.save(cpcProfile);

        BusinessAddress address = mapperCPC.toEntity(dto.getBusinessAddress());
        address.setClientLoan(clientLoan);
        addressRepository.save(address);

        List<BusinessRegistration> registrationList =
                mapperCPC.toBusinessRegistrationList(dto.getBusinessRegistrations());
        registrationList.forEach(registration -> registration.setClientLoan(clientLoan));
        registrationRepository.saveAll(registrationList);

        List<BusinessCPCAuthorizedRepresentative> representativeList =
                mapperCPC.toAuthorizedRepresentativeList(dto.getAuthorizedRepresentatives());
        representativeList.forEach(rep -> rep.setClientLoan(clientLoan));
        representativesRepository.saveAll(representativeList);

        List<TopTradeReferences> tradeReferences =
                mapperCPC.toTopTradeReferencesList(dto.getTopTradeReferences());
        tradeReferences.forEach(trade -> trade.setClientLoan(clientLoan));
        referencesRepository.saveAll(tradeReferences);

        BusinessFinancialDetails financialDetails =
                mapper.toEntity(dto.getFinancialDetails());
        financialDetails.setClientLoan(clientLoan);
        financialDetailsRepository.save(financialDetails);

        List<BusinessExistingDepositAccounts> accountsList =
                mapper.toBusinessExistingDepositAccountsList(dto.getExistingDepositAccounts());
        accountsList.forEach(account -> account.setClientLoan(clientLoan));
        accountsRepository.saveAll(accountsList);

        List<BusinessExistingLoans> loans =
                mapper.toBusinessExistingLoansList(dto.getExistingLoans());
        loans.forEach(businessLoan -> businessLoan.setClientLoan(clientLoan));
        loansRepository.saveAll(loans);

        List<BusinessCreditCards> creditCards =
                mapper.toBusinessCreditCardsList(dto.getCreditCards());
        creditCards.forEach(card -> card.setClientLoan(clientLoan));
        cardsRepository.saveAll(creditCards);

        return clientLoan;
    }
}
