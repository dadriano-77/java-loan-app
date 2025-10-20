package com.java.loan.service.requirements;

import com.java.loan.dto.loan.RequirementsViewDTO;
import com.java.loan.repository.AttachmentRepository;
import com.java.loan.repository.LoanRepository;
import com.java.loan.util.RequirementCatalog;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class RequirementsServiceImpl implements RequirementsService{
    private final RequirementCatalog catalog;
    private final LoanRepository loanRepository;
    private final AttachmentRepository attachmentRepository;

    @Override
    @Transactional(readOnly = true)
    public RequirementsViewDTO getRequirementsForLoan(Long loanId) {
        var loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new EntityNotFoundException("Loan not found: " + loanId));

        var derivedClientType = com.java.loan.util.ClientTypeUtil
                .fromClientId(loan.getClientId());
        String loanType = (loan.getLoanType() != null) ? loan.getLoanType().getName() : "SME";

        String yamlClientType = switch (derivedClientType) {
            case INDIVIDUAL -> "INDIVIDUAL";
            case BUSINESS_INDIVIDUAL -> "SOLE_PROP";     // or "BUSINESS_INDIVIDUAL" if that's what you used in YAML
            case CORPORATION -> "CORPORATION";
        };

        var tpl = catalog.template(loanType, yamlClientType);

        var groups = tpl.getGroups().stream().map(g -> {
            var items = g.getItems().stream().map(i ->
                    new RequirementsViewDTO.ItemDTO(
                            i.getCode(), i.getName(), i.isMandatory(), i.isMultiUpload(),
                            i.getMinFiles() == null ? 0 : i.getMinFiles(),
                            i.getMaxFiles() == null ? 0 : i.getMaxFiles(),
                            i.getAcceptedMime(),
                            attachmentRepository.countByLoanIdAndItemCodeAndIsDeletedFalse(loanId, i.getCode())
                    )).toList();
            return new RequirementsViewDTO.GroupDTO(
                    g.getCode(), g.getName(), g.getSlug(), items);
        }).toList();

        return new RequirementsViewDTO(loanId, loanType, yamlClientType, groups);
    }
}
