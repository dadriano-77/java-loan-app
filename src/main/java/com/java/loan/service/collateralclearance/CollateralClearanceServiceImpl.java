package com.java.loan.service.collateralclearance;

import com.java.loan.dto.loan.CollateralClearanceDTO;
import com.java.loan.dto.loan.CollateralDocumentDTO;
import com.java.loan.model.CollateralClearance;
import com.java.loan.model.CollateralDocument;
import com.java.loan.model.Loan;
import com.java.loan.repository.CollateralClearanceRepository;
import com.java.loan.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CollateralClearanceServiceImpl implements CollateralClearanceService {

    private final CollateralClearanceRepository repository;
    private final LoanRepository loanRepository;

    @Override
    public CollateralClearanceDTO saveClearance(Long loanId, CollateralClearanceDTO dto) {
        log.info("Saving new CollateralClearance for Loan ID: {}", loanId);

        // Map DTO to Entity
        CollateralClearance clearance = toEntity(dto);
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found: " + loanId));
        clearance.setLoan(loan);

        if (clearance.getDocuments() != null) {
            clearance.getDocuments().forEach(doc -> doc.setCollateralClearance(clearance));
        }

        CollateralClearance saved = repository.save(clearance);
        log.info("Saved CollateralClearance with ID: {}", saved.getId());

        return toDTO(saved);
    }

    @Override
    public List<CollateralClearanceDTO> getClearancesByLoanId(Long loanId) {
        log.info("Retrieving all CollateralClearances for Loan ID: {}", loanId);
        List<CollateralClearance> list = repository.findByLoanId(loanId);
        return list.stream().map(this::toDTO).toList();
    }

    @Override
    public List<CollateralClearanceDTO> getAllClearances() {
        log.info("Fetching all CollateralClearance records from the database.");
        List<CollateralClearance> list = repository.findAll();
        return list.stream().map(this::toDTO).toList();
    }

    // Mappers
    private CollateralClearance toEntity(CollateralClearanceDTO dto) {
        CollateralClearance entity = new CollateralClearance();
        entity.setId(dto.getId());
        entity.setApplicationId(dto.getApplicationId());
        entity.setLoanType(dto.getLoanType());
        entity.setLoanSubType(dto.getLoanSubType());
        entity.setClearanceDate(dto.getClearanceDate());
        entity.setBranchManager(dto.getBranchManager());
        entity.setBorrower(dto.getBorrower());
        entity.setOwnerOfTitle(dto.getOwnerOfTitle());
        entity.setRemarks(dto.getRemarks());

        if (dto.getDocuments() != null) {
            List<CollateralDocument> docs = dto.getDocuments().stream()
                    .map(this::toEntity)
                    .toList();
            entity.setDocuments(docs);
        }

        return entity;
    }

    private CollateralDocument toEntity(CollateralDocumentDTO dto) {
        CollateralDocument doc = new CollateralDocument();
        doc.setId(dto.getId());
        doc.setDocumentType(dto.getDocumentType());
        doc.setRemarks(dto.getDocumentName());
        return doc;
    }

    private CollateralClearanceDTO toDTO(CollateralClearance entity) {
        CollateralClearanceDTO dto = new CollateralClearanceDTO();
        dto.setId(entity.getId());
        dto.setLoanId(entity.getLoan() != null ? entity.getLoan().getId() : null);
        dto.setApplicationId(entity.getApplicationId());
        dto.setLoanType(entity.getLoanType());
        dto.setLoanSubType(entity.getLoanSubType());
        dto.setClearanceDate(entity.getClearanceDate());
        dto.setBranchManager(entity.getBranchManager());
        dto.setBorrower(entity.getBorrower());
        dto.setOwnerOfTitle(entity.getOwnerOfTitle());
        dto.setRemarks(entity.getRemarks());
        if (entity.getDocuments() != null) {
            List<CollateralDocumentDTO> docs = entity.getDocuments().stream()
                    .map(this::toDTO)
                    .toList();
            dto.setDocuments(docs);
        }
        return dto;
    }

    private CollateralDocumentDTO toDTO(CollateralDocument doc) {
        CollateralDocumentDTO dto = new CollateralDocumentDTO();
        dto.setId(doc.getId());
        dto.setDocumentType(doc.getDocumentType());
        dto.setDocumentName(doc.getRemarks());
        return dto;
    }
}
