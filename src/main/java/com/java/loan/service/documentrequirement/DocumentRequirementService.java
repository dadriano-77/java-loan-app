package com.java.loan.service.documentrequirement;

import com.java.loan.model.DocumentRequirement;

public interface DocumentRequirementService {

    DocumentRequirement createDocumentRequirement(DocumentRequirement documentType);
    DocumentRequirement updateDocumentRequirement(DocumentRequirement documentType, Long id);
    DocumentRequirement getDocumentRequirementById(Long id);
    void deleteDocumentRequirement(Long id);


}
