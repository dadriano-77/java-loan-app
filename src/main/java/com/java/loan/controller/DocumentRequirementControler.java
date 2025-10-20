package com.java.loan.controller;

import com.java.loan.model.DocumentRequirement;
import com.java.loan.service.documentrequirement.DocumentRequirementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/v1/document-requirement")
@RequiredArgsConstructor
public class DocumentRequirementControler {

    private final DocumentRequirementService documentRequirementService;

    @PostMapping("/create")
    public ResponseEntity<DocumentRequirement> createDocumentRequirement(@RequestBody DocumentRequirement documentRequirement) {
        return ResponseEntity.ok(documentRequirementService.createDocumentRequirement(documentRequirement));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<DocumentRequirement> updateDocumentRequirement(@RequestBody DocumentRequirement documentRequirement, @PathVariable Long id) {
        return ResponseEntity.ok(documentRequirementService.updateDocumentRequirement(documentRequirement, id));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<DocumentRequirement> getDocumentRequirementById(@PathVariable Long id) {
        return ResponseEntity.ok(documentRequirementService.getDocumentRequirementById(id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteDocumentRequirement(@PathVariable Long id) {
        documentRequirementService.deleteDocumentRequirement(id);
        return ResponseEntity.noContent().build();
    }
}
