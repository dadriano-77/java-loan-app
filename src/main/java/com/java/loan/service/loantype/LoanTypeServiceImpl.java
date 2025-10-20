package com.java.loan.service.loantype;

import com.java.loan.anotation.Auditable;
import com.java.loan.model.LoanType;
import com.java.loan.repository.LoanTypeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoanTypeServiceImpl implements LoanTypeService {

    private final LoanTypeRepository loanTypeRepository;

    @Auditable(event = "POST", resourceType = "LoanType", description = "Added new Type of Loan")
    @Override
    public LoanType createLoanType(LoanType loanType) {
        return loanTypeRepository.save(loanType);
    }

    @Auditable(event = "PUT", resourceType = "LoanType", description = "update a Type of Loan")
    @Override
    public LoanType updateLoanType(LoanType loanType, Long id) {
        Optional<LoanType> loanTypeOptional = loanTypeRepository.findById(id);

        if (loanTypeOptional.isEmpty()) {
            throw new EntityNotFoundException("Loan Type not found");
        }

        LoanType existingType = loanTypeOptional.get();
        existingType.setName(loanType.getName());
        return loanTypeRepository.save(existingType);
    }

    @Override
    public LoanType getLoanTypeById(Long id) {
        return loanTypeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Loan Type not found"));
    }

    @Override
    public List<LoanType> getAllLoanTypes() {
        return loanTypeRepository.findAll();
    }

    @Override
    public void deleteLoanType(Long id) {
        loanTypeRepository.deleteById(id);
    }
}
