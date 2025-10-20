package com.java.loan.service.loan;

import com.java.loan.anotation.Auditable;
import com.java.loan.client.ClientServiceClient;
import com.java.loan.dto.client.request.ClientRequestDTO;
import com.java.loan.dto.client.request.NewClientLoanRequestDTO;
import com.java.loan.dto.loan.*;
import com.java.loan.dto.loan.enums.ClientType;
import com.java.loan.dto.loan.enums.Months;
import com.java.loan.dto.loan.enums.SortDirection;
import com.java.loan.dto.loan.enums.SortField;
import com.java.loan.dto.loan.request.LoanTableRequest;
import com.java.loan.model.*;
import com.java.loan.model.enums.LoanStatus;
import com.java.loan.repository.LoanConfigRepository;
import com.java.loan.model.client.Address;
import com.java.loan.model.enums.AddressOwnership;
import com.java.loan.model.enums.AddressType;
import com.java.loan.model.enums.CollateralType;
import com.java.loan.model.enums.CreditHistoryStatus;
import com.java.loan.model.enums.EmploymentType;
import com.java.loan.model.enums.PropertyType;
import com.java.loan.repository.LoanRepository;
import feign.FeignException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;


@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements  LoanService {

    private final LoanRepository loanRepository;
    private final LoanConfigRepository configRepository;

    private static final String CHART_INCREMENT_KEY = "year_review_chart_increment";
    private final ClientLoanDetailsService clientLoanDetailsService;

    private final ClientServiceClient clientServiceClient;

    @Auditable(event = "POST", resourceType = "Loans", description = "Added a new loan application")
    @Override
    public Loan createLoan(Loan loan) {
        for (LoanCreditHistory history : loan.getLoanCreditHistoryList()) {
            history.setLoan(loan);
        }
        return loanRepository.save(loan);
    }

    @Auditable(event = "PUT", resourceType = "Loans", description = "Update Loan Application")
    @Override
    public Loan updateLoan(Long id, Loan loan) {
        Optional<Loan> existing = loanRepository.findById(id);

        if (existing.isEmpty()) {
            throw new EntityNotFoundException("Loan not found");
        }

        loan.setId(id);
        return loanRepository.save(loan);
    }

    @Override
    public Loan getLoanById(Long id) {
        return loanRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Loan not found"));
    }

    @Override
    public Loan saveAsDraft(Loan loan) {
        loan.setStatus("DRAFT");

        setLoanCoMakerDefaults(loan.getLoanCoMaker());
        setLoanCollateralDefaults(loan.getLoanCollateral());

        setNewLoanCreditHistoryDefaults(loan);

        if (loan.getId() != null) {
            return updateExistingLoan(loan);
        } else {
            for (LoanCreditHistory history : loan.getLoanCreditHistoryList()) {
                history.setLoan(loan);
            }
            return loanRepository.save(loan);
        }
    }

    private void setLoanCoMakerDefaults(LoanCoMaker coMaker) {
        if (coMaker == null) return;

        if (coMaker.getEmploymentType() == null) {
            coMaker.setEmploymentType(EmploymentType.NOT_APPLICABLE);
        }

        setAddressDefaults(coMaker.getAddress());
        setAddressDefaults(coMaker.getEmploymentAddress());
    }

    private void setLoanCollateralDefaults(LoanCollateral collateral) {
        if (collateral == null) return;

        if (collateral.getPropertyType() == null) {
            collateral.setPropertyType(PropertyType.NOT_APPLICABLE);
        }

        if (collateral.getCollateralType() == null) {
            collateral.setCollateralType(CollateralType.NOT_APPLICABLE);
        }

        setAddressDefaults(collateral.getPropertyAddress());
        setAddressDefaults(collateral.getOwnerAddress());
    }

    private void setAddressDefaults(Address address) {
        if (address == null) return;

        if (address.getAddressType() == null) {
            address.setAddressType(AddressType.NOT_APPLICABLE);
        }

        if (address.getAddressOwnership() == null) {
            address.setAddressOwnership(AddressOwnership.NOT_APPLICABLE);
        }
    }

    private void setNewLoanCreditHistoryDefaults(Loan loan) {
        if (loan.getLoanCreditHistoryList() == null) return;

        for (LoanCreditHistory history : loan.getLoanCreditHistoryList()) {
            if (history != null) {
                history.setLoan(loan);
                if (history.getCreditStatus() == null) {
                    history.setCreditStatus(CreditHistoryStatus.NOT_APPLICABLE);
                }
            }
        }
    }

    private void setExistingLoanCreditHistoryDefaults(Loan existing) {
        if (existing.getLoanCreditHistoryList() == null) return;

        for (LoanCreditHistory history : existing.getLoanCreditHistoryList()) {
            if (history != null) {
                history.setLoan(existing);
            }
        }
    }

    private Loan updateExistingLoan(Loan loan) {
        Loan existing = loanRepository.findById(loan.getId())
                .orElseThrow(() -> new EntityNotFoundException("Loan not found."));

        existing.setLoanCreditHistoryList(loan.getLoanCreditHistoryList());
        setExistingLoanCreditHistoryDefaults(existing);

        return loanRepository.save(existing);
    }


    @Override
    public Page<DecoupledLoanTableDTO> getAllLoans(LoanTableRequest req) {
        String searchTerm = req.getSearchTerm();
        String filterByStatus = req.getFilterByStatus();
        String filterByLoanType = req.getFilterByLoanType();
        String filterByBranchManager = req.getFilterByBranchManager();
        SortField sortField = req.getSortField();
        SortDirection sortDir = req.getSortBy();
        Pageable originalPageable = req.getPageable();

        // 1) Resolve clientIds when searching by name
        List<String> nameMatchedClientIds = List.of();
        boolean clientIdsEmpty = true;
        if (StringUtils.hasText(searchTerm)) {
            try {
                nameMatchedClientIds = clientServiceClient.searchClientIds(searchTerm, 500);
            } catch (FeignException e) {
                nameMatchedClientIds = List.of(); // degrade gracefully
            }
            clientIdsEmpty = nameMatchedClientIds == null || nameMatchedClientIds.isEmpty();
        }

        // 2) Use DB sort when NOT sorting by clientName
        Pageable effectivePageable = originalPageable;
        if (sortField != null && sortField != SortField.CLIENT_NAME) {
            Sort sort = mapDbSort(sortField, sortDir);
            effectivePageable = PageRequest.of(
                    originalPageable.getPageNumber(),
                    originalPageable.getPageSize(),
                    sort
            );
        }

        // 3) Query DB
        Page<Loan> page = loanRepository.searchLoans(
                searchTerm, filterByStatus, filterByLoanType, filterByBranchManager,
                nameMatchedClientIds, clientIdsEmpty, effectivePageable
        );

        System.out.println(page.getContent().size());

        // 4) Hydrate names
        List<String> idsForBatch = page.getContent().stream()
                .map(Loan::getClientId).distinct().toList();

        Map<String, ClientServiceClient.ClientSummary> summaries =
                idsForBatch.isEmpty() ? Map.of() : clientServiceClient.getSummaries(idsForBatch);

        List<DecoupledLoanTableDTO> mappedRows = page.getContent().stream()
                .map(l -> new DecoupledLoanTableDTO(
                        l.getId(),
                        Optional.ofNullable(summaries.get(l.getClientId()))
                                .map(ClientServiceClient.ClientSummary::displayName).orElse(""),
                        l.getLoanType().getName(),
                        l.getLoanAmount(),
                        Optional.ofNullable(l.getLoanApproval())
                                .map(LoanApproval::getApprovedLoanAmount)
                                .orElse(null),
                        l.getCreatedAt(),
                        l.getStatus(),
                        l.getBranchManagerApproval()
                ))
                .toList();

        // 5) If sorting by clientName, do per-page in-memory
        if (sortField == SortField.CLIENT_NAME) {
            Comparator<DecoupledLoanTableDTO> cmp = Comparator.comparing(
                    dto -> dto.clientName() == null ? "" : dto.clientName(),
                    String.CASE_INSENSITIVE_ORDER
            );
            if (sortDir == SortDirection.DESC) {
                cmp = cmp.reversed();
            }
            List<DecoupledLoanTableDTO> sorted = mappedRows.stream().sorted(cmp).toList();
            return new PageImpl<>(sorted, originalPageable, page.getTotalElements());
        }

        return new PageImpl<>(mappedRows, originalPageable, page.getTotalElements());
    }

    @Override
    public Loan submitLoan(Loan loan) {
        loan.setStatus(LoanStatus.IN_REVIEW.getValue());
        if (loan.getId() != null) {
            Optional<Loan> existing = loanRepository.findById(loan.getId());

            if (existing.isEmpty()) {
                throw new EntityNotFoundException("Loan not found");
            }

            loan.setId(loan.getId());
        } else {
            for (LoanCreditHistory history : loan.getLoanCreditHistoryList()) {
                history.setLoan(loan);
            }
        }
        return loanRepository.save(loan);
    }

    @Auditable(event = "POST", resourceType = "Loans", description = "Added a new loan application")
    @Override
    @Transactional
    public Loan submitLoanWithNewClient(String clientId, NewClientLoanRequestDTO newClientLoanRequestDTO) {
        validateClientPayload(
                ClientRequestDTO.builder()
                        .clientType(newClientLoanRequestDTO.getClientType())
                        .businessCPC(newClientLoanRequestDTO.getBusinessCPC())
                        .businessISP(newClientLoanRequestDTO.getBusinessISP())
                        .individualClient(newClientLoanRequestDTO.getIndividualClient())
                        .build()
        );

        if (clientId == null) {
            throw new IllegalStateException("Failed to create client");
        }

        Loan loan = newClientLoanRequestDTO.getLoan();
        if (loan == null) {
            throw new IllegalArgumentException("Loan details are required");
        }

        newClientLoanRequestDTO.getLoan().setClientId(clientId);
        newClientLoanRequestDTO.getLoan().setStatus(LoanStatus.IN_REVIEW.getValue());
        if (newClientLoanRequestDTO.getLoan().getId() != null) {
            Optional<Loan> existing = loanRepository.findById(newClientLoanRequestDTO.getLoan().getId());

            if (existing.isEmpty()) {
                throw new EntityNotFoundException("Loan not found");
            }

            newClientLoanRequestDTO.getLoan().setId(newClientLoanRequestDTO.getLoan().getId());
        } else {
            for (LoanCreditHistory history : newClientLoanRequestDTO.getLoan().getLoanCreditHistoryList()) {
                history.setLoan(newClientLoanRequestDTO.getLoan());
            }

            for (LoanGuarantor guarantor : newClientLoanRequestDTO.getLoan().getLoanGuarantorList()) {
                guarantor.setLoan(newClientLoanRequestDTO.getLoan());
            }
        }

        Loan createdLoan = loanRepository.save(newClientLoanRequestDTO.getLoan());

        if (newClientLoanRequestDTO.getClientType().getValue().equals(ClientType.INDIVIDUAL.getValue())) {
            clientLoanDetailsService.createCopyClientIndividualDetails(newClientLoanRequestDTO.getLoan().getClientId(), createdLoan, newClientLoanRequestDTO.getIndividualClient());

        } else if (newClientLoanRequestDTO.getClientType().getValue().equals(ClientType.BUSINESS_ISP.getValue())) {
            clientLoanDetailsService.createCopyClientBusinessISPDetails(newClientLoanRequestDTO.getLoan().getClientId(), createdLoan, newClientLoanRequestDTO.getBusinessISP());

        } else if (newClientLoanRequestDTO.getClientType().getValue().equals(ClientType.BUSINESS_CPC.getValue())) {
            clientLoanDetailsService.createCopyClientBusinessCPCDetails(newClientLoanRequestDTO.getLoan().getClientId(), createdLoan, newClientLoanRequestDTO.getBusinessCPC());

        }

        return createdLoan;
    }

    private Sort mapDbSort(SortField field, SortDirection dir) {
        String property = switch (field) {
            case ID -> "id";
            case LOAN_TYPE -> "loanType.name";
            case AMOUNT -> "loanAmount";
            case STATUS -> "status";
            case BRANCH_MANAGER -> "branchManagerApproval";
            case CREATED_AT -> "createdAt";
            // CLIENT_NAME is handled in-memory; never reaches here
            case CLIENT_NAME -> "id";
        };
        return (dir == SortDirection.DESC)
                ? Sort.by(Sort.Order.desc(property))
                : Sort.by(Sort.Order.asc(property));
    }

    @Override
    public LoanSummaryDTO getLoanSummary() {
        Integer draftCount = loanRepository.countByStatusContaining("DRAFT");
        Integer pendingCount = loanRepository.countByStatusContaining("PENDING");
        Integer approvedCount = loanRepository.countByStatusContaining("APPROVED");
        Integer underReviewCount = loanRepository.countByStatusContaining("IN_REVIEW");
        Integer newCount = loanRepository.countByStatusContaining("NEW");

        return LoanSummaryDTO.builder()
                .draftLoans(draftCount)
                .approvedLoans(approvedCount)
                .pendingLoans(pendingCount)
                .underReviewLoans(underReviewCount)
                .newApplicationLoans(newCount)
                .build();

    }

    @Override
    public Integer getChartIncrement() {
        return configRepository.findByConfigKey(CHART_INCREMENT_KEY)
                .map(cfg -> Integer.valueOf(cfg.getConfigValue()))
                .orElse(500_000); // default if not set
    }

    @Override
    public void updateChartIncrement(Integer increment) {
        LoanChartConfig config = configRepository.findByConfigKey(CHART_INCREMENT_KEY)
                .orElse(LoanChartConfig.builder()
                        .configKey(CHART_INCREMENT_KEY)
                        .build());

        config.setConfigValue(String.valueOf(increment));
        configRepository.save(config);
    }
    @Override
    public List<YearReviewDTO> getYearReview() {
        LocalDate now = LocalDate.now();
        int currentYear = now.getYear();
        int year2 = currentYear - 1;
        int year3 = currentYear - 2;

        LocalDateTime startDate = LocalDate.of(year3, 1, 1).atStartOfDay();
        List<YearReviewRow> rawData = loanRepository.getLoanReviewByDateRange(startDate);
        Map<Integer, Map<Integer, Double>> monthYearToAmount = new HashMap<>();
        for (YearReviewRow row : rawData) {
            monthYearToAmount
                    .computeIfAbsent(row.getMonth(), m -> new HashMap<>())
                    .put(row.getYear(), row.getTotalApprovedAmount());
        }

        List<YearReviewDTO> result = new ArrayList<>();
        for (Months month: Months.values()) {
            Map<Integer, Double> yearMap = monthYearToAmount.getOrDefault(month.getNumber(), new HashMap<>());

            Double series1 = yearMap.getOrDefault(currentYear, 0D);
            Double series2 = yearMap.getOrDefault(year2, 0D);
            Double series3 = yearMap.getOrDefault(year3, 0D);

            result.add(YearReviewDTO.builder()
                    .month(month.getValue())
                    .year1(series1)
                    .year2(series2)
                    .year3(series3)
                    .build());
        }

        return result;
    }

    private void validateClientPayload(ClientRequestDTO dto) {
        if (dto.getClientType().getValue().equals(ClientType.INDIVIDUAL.getValue()) && dto.getIndividualClient() == null) {
            throw new IllegalArgumentException("Missing individual client data for INDIVIDUAL client type");
        } else if (dto.getClientType().getValue().equals(ClientType.BUSINESS_ISP.getValue()) && dto.getBusinessISP() == null) {
            throw new IllegalArgumentException("Missing business ISP data for BUSINESS_ISP client type");
        } else if (dto.getClientType().getValue().equals(ClientType.BUSINESS_CPC.getValue()) && dto.getBusinessCPC() == null) {
            throw new IllegalArgumentException("Missing business CPC data for BUSINESS_CPC client type");
        }
    }
}
