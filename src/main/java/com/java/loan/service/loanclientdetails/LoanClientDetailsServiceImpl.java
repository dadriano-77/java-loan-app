package com.java.loan.service.loanclientdetails;

import com.java.loan.client.ClientServiceClient;
import com.java.loan.dto.client.business.cpc.request.BusinessCPCDTO;
import com.java.loan.dto.client.business.isp.request.BusinessISPDTO;
import com.java.loan.dto.client.individual.request.IndividualClientRequestDTO;
import com.java.loan.dto.loan.request.LoanBusinessCPCDetailsDTO;
import com.java.loan.dto.loan.request.LoanBusinessISPDetailsDTO;
import com.java.loan.dto.loan.request.LoanDetailsViewDTO;
import com.java.loan.dto.loan.request.LoanIndividualClientDetailsDTO;
import com.java.loan.mapper.BusinessISPMapper;
import com.java.loan.model.Loan;
import com.java.loan.model.client.ClientLoan;
import com.java.loan.repository.LoanRepository;
import com.java.loan.repository.client.ClientLoanRepository;
import com.java.loan.repository.client.ContactRepository;
import com.java.loan.repository.client.GovernmentIdRepository;
import com.java.loan.repository.client.business.*;
import com.java.loan.repository.client.business.isp.BusinessISPBusinessDetailsRepository;
import com.java.loan.repository.client.business.isp.BusinessISPHomeAddressRepository;
import com.java.loan.repository.client.business.isp.BusinessISPProfileRepository;
import com.java.loan.repository.client.business.isp.BusinessISPSpouseProfileRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class LoanClientDetailsServiceImpl implements LoanClientDetailsService {

    private final LoanRepository loanRepository;
    private final ClientServiceClient clientServiceClient;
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
    private final ClientLoanRepository clientLoanRepository;

    private final BusinessISPMapper mapper;


    @Override
    @Transactional(readOnly = true)
    public LoanDetailsViewDTO getLoanDetails(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan " + loanId + " not found"));

        String clientId = loan.getClientId().toUpperCase();

        if (clientId.startsWith("CI")) {
            IndividualClientRequestDTO indProfile = clientServiceClient.getIndividualClientProfileByClientId(clientId);
            return new LoanIndividualClientDetailsDTO(loan, indProfile);
        } else if (clientId.startsWith("BI")) {
            ClientLoan clientLoan = clientLoanRepository.findByClientId(clientId)
                    .orElseThrow(() ->
                            new EntityNotFoundException("Business ISP Client not found with clientId: " + clientId));
            BusinessISPDTO ispProfile = buildFullProfileDto(clientLoan);
            return new LoanBusinessISPDetailsDTO(loan, ispProfile);
        } else if (clientId.startsWith("BC")) {
            BusinessCPCDTO cpcProfile = clientServiceClient.getBusinessCPCProfileByClientId(clientId);
            return new LoanBusinessCPCDetailsDTO(loan, cpcProfile);
        } else {
            throw new IllegalArgumentException("Unsupported client ID prefix: " + clientId);
        }
    }

    private BusinessISPDTO buildFullProfileDto(ClientLoan client) {
        BusinessISPDTO dto = new BusinessISPDTO();

        ispProfileRepository.findByClientLoan(client)
                .ifPresent(profile -> dto.setProfile(mapper.toDto(profile)));

        spouseProfileRepository.findByClientLoan(client)
                .ifPresent(spouse -> dto.setSpouseProfile(mapper.toDto(spouse)));

        homeAddressRepository.findByClientLoan(client)
                .ifPresent(addr -> dto.setHomeAddress(mapper.toDto(addr)));

        dto.setContacts(contactRepository.findByClientLoan(client)
                .stream().map(mapper::toDto).toList());

        dto.setGovernmentIds(governmentIdRepository.findByClientLoan(client)
                .stream().map(mapper::toDto).toList());

        businessDetailsRepository.findByClientLoan(client)
                .ifPresent(details -> dto.setBusinessDetails(mapper.toDto(details)));

        businessAddressRepository.findByClientLoan(client)
                .ifPresent(addr -> dto.setBusinessAddress(mapper.toDto(addr)));

        dto.setBusinessRegistrations(businessRegistrationRepository.findByClientLoan(client)
                .stream().map(mapper::toDto).toList());

        dto.setTradeReferences(topTradeReferencesRepository.findByClientLoan(client)
                .stream().map(mapper::toDto).toList());

        businessFinancialDetailsRepository.findByClientLoan(client)
                .ifPresent(fin -> dto.setFinancialDetails(mapper.toDto(fin)));

        dto.setExistingDepositAccounts(accountsRepository.findByClientLoan(client)
                .stream().map(mapper::toDto).toList());

        dto.setExistingLoans(existingLoansRepository.findByClientLoan(client)
                .stream().map(mapper::toDto).toList());

        dto.setCreditCards(creditCardsRepository.findByClientLoan(client)
                .stream().map(mapper::toDto).toList());

        return dto;
    }


}
