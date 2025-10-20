package com.java.loan.controller;

import com.java.loan.dto.loan.AttachmentDTO;
import com.java.loan.dto.loan.RequirementsViewDTO;
import com.java.loan.service.attachment.AttachmentService;
import com.java.loan.service.requirements.RequirementsService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j; // <-- Lombok Slf4j
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/loans/{loanId}")
@Slf4j
public class AttachmentController {

    private final AttachmentService attachmentService;
    private final RequirementsService requirementsService;
    private static final String DOWNLOAD_HEADER = "attachment; filename=\"%s\"";

    @GetMapping("/requirements")
    public ResponseEntity<RequirementsViewDTO> getRequirements(@PathVariable Long loanId) {
        return ResponseEntity.ok(requirementsService.getRequirementsForLoan(loanId));
    }

    @PostMapping("/attachments")
    public ResponseEntity<AttachmentDTO> uploadAttachment(
            @PathVariable Long loanId,
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "itemCode", required = false) String itemCode,   // NEW
            @RequestParam(value = "groupCode", required = false) String groupCode, // optional
            @RequestParam(value = "description", required = false) String description) {
        var dto = attachmentService.uploadAttachment(file, loanId, itemCode, groupCode, description);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/attachments/legacy")
    public ResponseEntity<String> uploadAttachmentLegacy(
            @PathVariable Long loanId,
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "folder", required = false) String folder,
            @RequestParam(value = "description", required = false) String description) {
        try {
            String url = attachmentService.uploadAttachment(file, folder, loanId, description);
            return ResponseEntity.ok(url);
        } catch (Exception ex) {
            return ResponseEntity.status(500).body("Upload failed: " + ex.getMessage());
        }
    }

    @GetMapping("/attachments")
    public ResponseEntity<List<AttachmentDTO>> getAttachmentsByLoan(@PathVariable Long loanId) {
        List<AttachmentDTO> attachments = attachmentService.getAttachmentsByLoan(loanId);
        return ResponseEntity.ok(attachments);
    }

    @GetMapping("/attachments/{attachmentId}")
    public ResponseEntity<AttachmentDTO> getAttachment(
            @PathVariable Long loanId,
            @PathVariable Long attachmentId) {
        AttachmentDTO attachment = attachmentService.getAttachmentByLoanAndId(loanId, attachmentId);
        return ResponseEntity.ok(attachment);
    }

    @GetMapping("/attachments/{attachmentId}/download")
    public ResponseEntity<Resource> downloadAttachment(
            @PathVariable Long loanId,
            @PathVariable Long attachmentId) {
        try {
            Resource fileResource = attachmentService.downloadAttachment(loanId, attachmentId);
            String filename = attachmentService.getDecryptedFilename(loanId, attachmentId);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, String.format(DOWNLOAD_HEADER, filename))
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(fileResource);
        } catch (EntityNotFoundException ex) {
            log.warn("Download failed: attachment not found. loanId={}, attachmentId={}", loanId, attachmentId);
            return ResponseEntity.notFound().build();
        } catch (RuntimeException ex) {
            log.error("Download failed: runtime error. loanId={}, attachmentId={}, error={}", loanId, attachmentId, ex.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
}
