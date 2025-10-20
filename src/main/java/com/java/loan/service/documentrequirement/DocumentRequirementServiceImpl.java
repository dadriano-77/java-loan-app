package com.java.loan.service.documentrequirement;

import com.java.loan.anotation.Auditable;
import com.java.loan.model.DocumentRequirement;
import com.java.loan.repository.DocumentRequirementRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DocumentRequirementServiceImpl implements  DocumentRequirementService{

    private final DocumentRequirementRepository documentRequirementRepository;

    @Auditable(event = "POST", resourceType = "DocumentRequirement", description = "Added new Document Requirement")
    @Override
    public DocumentRequirement createDocumentRequirement(DocumentRequirement documentType) {
        return documentRequirementRepository.save(documentType);
    }

    @Auditable(event = "PUT", resourceType = "DocumentRequirement", description = "Update a Document Requirement")
    @Override
    public DocumentRequirement updateDocumentRequirement(DocumentRequirement documentType, Long id) {
        Optional<DocumentRequirement> documentRequirementOptional = documentRequirementRepository.findById(id);
        if (documentRequirementOptional.isEmpty()) {
            throw new EntityNotFoundException("Document Requirement not found");
        }
        DocumentRequirement existingDocReq = documentRequirementOptional.get();
        existingDocReq.setName(documentType.getName());
        return documentRequirementRepository.save(existingDocReq);

    }

    @Override
    public DocumentRequirement getDocumentRequirementById(Long id) {
        return documentRequirementRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Document Requirement not found"));
    }

    @Override
    public void deleteDocumentRequirement(Long id) {
        documentRequirementRepository.deleteById(id);
    }
}
