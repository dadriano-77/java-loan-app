package com.java.loan.service.attachment;

import com.java.loan.dto.loan.AttachmentDTO;
import com.java.loan.exception.DecryptionException;
import com.java.loan.exception.FileStorageException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface AttachmentService {
    String uploadAttachment(
            MultipartFile file,
            String folder,
            Long loanId,
            String description
    ) throws FileStorageException, EntityNotFoundException;

    AttachmentDTO uploadAttachment(MultipartFile file, Long loanId, String itemCode, String groupCode, String description);

    List<AttachmentDTO> getAttachmentsByLoan(Long loanId);

    AttachmentDTO getAttachmentByLoanAndId(Long loanId, Long attachmentId);

    Resource downloadAttachment(Long loanId, Long attachmentId)
            throws EntityNotFoundException, FileStorageException, DecryptionException;
    String getDecryptedFilename(Long loanId, Long attachmentId) throws DecryptionException;


}
