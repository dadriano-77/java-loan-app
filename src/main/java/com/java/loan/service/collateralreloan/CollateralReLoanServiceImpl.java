package com.java.loan.service.collateralreloan;

import com.java.loan.dto.loan.CollateralReLoanDTO;
import com.java.loan.mapper.CollateralReLoanMapper;
import com.java.loan.model.CollateralReLoan;
import com.java.loan.model.Loan;
import com.java.loan.repository.CollateralReLoanRepository;
import com.java.loan.repository.LoanRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CollateralReLoanServiceImpl implements CollateralReLoanService {

    private final LoanRepository loanRepository;
    private final CollateralReLoanRepository collateralReLoanRepository;
    private final CollateralReLoanMapper mapper;


    @Override
    public CollateralReLoan saveCollateralReLoan(Long loanId, CollateralReLoan collateralReLoan) {
        log.info("ADD ReLoan for Loan ID: {}", loanId);
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new EntityNotFoundException("Loan not found: " + loanId));
        collateralReLoan.setLoan(loan);
        return collateralReLoanRepository.save(collateralReLoan);
    }

    @Override
    public CollateralReLoanDTO getCollateralReLoan(Long reLoanId) {
        log.info("GET ReLoan ID: {}", reLoanId);
        CollateralReLoan collateralReLoan = collateralReLoanRepository.findById(reLoanId).orElseThrow(() -> new EntityNotFoundException("ReLoan not found: " + reLoanId));
        return mapper.toDTO(collateralReLoan);
    }

    @Override
    public CollateralReLoanDTO updateCollateralReLoanDetails(Long reLoanId, CollateralReLoanDTO updatedReLoan) {
        log.info("UPDATE ReLoan ID: {}", reLoanId);
        if (reLoanId != null) {
            CollateralReLoan existing = collateralReLoanRepository.findById(reLoanId)
                    .orElseThrow(() -> new EntityNotFoundException("ReLoan not found: " + reLoanId));
            updatedReLoan.setId(existing.getId());
        }
        CollateralReLoan updatedReLoanEntity = mapper.toEntity(updatedReLoan);
        CollateralReLoan updated = collateralReLoanRepository.save(updatedReLoanEntity);
        return mapper.toDTO(updated);
    }
}
