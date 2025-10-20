package com.java.loan.service.attachment;

import com.java.loan.dto.loan.AttachmentDTO;
import com.java.loan.exception.DecryptionException;
import com.java.loan.exception.FileStorageException;
import com.java.loan.model.Attachment;
import com.java.loan.model.Loan;
import com.java.loan.repository.AttachmentRepository;
import com.java.loan.repository.LoanRepository;
import com.java.loan.util.RequirementCatalog;
import com.java.loan.util.S3KeyBuilder;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PresignedGetObjectRequest;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class AttachmentServiceImpl implements AttachmentService {

    private static final Pattern S3_URL_KEY_PATTERN = Pattern.compile("\\.com/(.+)$");

    private final AttachmentRepository attachmentRepository;
    private final LoanRepository loanRepository;
    private final S3Presigner s3Presigner;
    private final S3Client s3Client;
    private final RequirementCatalog catalog;

    @Value("${loan.attachment.bucket-name}")
    private String bucketName;


    @Override
    public String uploadAttachment(
            MultipartFile file,
            String folder,
            Long loanId,
            String description) throws FileStorageException {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new EntityNotFoundException("Loan not found: " + loanId));

        String key = S3KeyBuilder.build(
                loan.getClientId(),
                loan.getId(),
                folder,
                UUID.randomUUID().toString(),
                Objects.requireNonNull(file.getOriginalFilename())
        );

        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .contentType(file.getContentType())
                .build();

        try {
            s3Client.putObject(request, RequestBody.fromInputStream(file.getInputStream(), file.getSize()));
        } catch (IOException e) {
            throw new FileStorageException("Could not read file input stream.", e);
        }

        Attachment a = new Attachment();
        a.setBucket(bucketName);
        a.setS3Key(key);
        a.setFileName(file.getOriginalFilename());
        a.setContentType(file.getContentType());
        a.setSizeBytes(file.getSize());
        a.setAttachmentType(file.getContentType());
        a.setOriginalFileName(file.getOriginalFilename());
        a.setDescription(description);
        a.setSubmittedAt(Instant.now());
        a.setIsDeleted(false);
        a.setLoan(loan);

        attachmentRepository.save(a);

        return presignReadUrl(a, Duration.ofMinutes(10));
    }

    @Override
    public AttachmentDTO uploadAttachment(
            MultipartFile file, Long loanId, String itemCode, String groupCode, String description) {
        var loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new EntityNotFoundException("Loan not found: " + loanId));

        String loanType = (loan.getLoanType() != null) ? loan.getLoanType().getName() : "Business Loan";
        String clientType = "CORPORATION";

        var tpl  = catalog.template(loanType, clientType);
        var item = catalog.findItem(tpl, itemCode);
        var groupSlug = catalog.groupSlugOfItem(tpl, itemCode);

        validateMime(file.getContentType(), item.getAcceptedMime());
        enforceCounts(loanId, itemCode, item);

        String key = String.join("/",
                loan.getClientId(),
                S3KeyBuilder.loanCode(loan.getId()),
                groupSlug,
                item.getCode(),
                UUID.randomUUID() + "_" + S3KeyBuilder.safe(Objects.requireNonNull(file.getOriginalFilename()))
        );

        var put = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .contentType(file.getContentType())
                .build();

        try {
            s3Client.putObject(put, RequestBody.fromInputStream(file.getInputStream(), file.getSize()));
        } catch (IOException e) {
            throw new FileStorageException("Upload failed", e);
        }

        var a = new Attachment();
        a.setBucket(bucketName);
        a.setS3Key(key);
        a.setFileName(file.getOriginalFilename());
        a.setContentType(file.getContentType());
        a.setSizeBytes(file.getSize());
        a.setGroupCode(groupSlug);
        a.setItemCode(item.getCode());
        a.setAttachmentType(file.getContentType());
        a.setOriginalFileName(file.getOriginalFilename());
        a.setDescription(description);
        a.setSubmittedAt(Instant.now());
        a.setIsDeleted(false);
        a.setLoan(loan);
        attachmentRepository.save(a);

        return toDTO(a);
    }

    private void validateMime(String contentType, String accepted) {
        if (accepted == null || accepted.isBlank()) return;
        for (String pat : accepted.split(",")) {
            pat = pat.trim();
            if (pat.endsWith("/*")) {
                if (contentType != null && contentType.startsWith(pat.substring(0, pat.length() - 1))) return;
            } else if (pat.equalsIgnoreCase(contentType)) return;
        }
        throw new IllegalArgumentException("Unsupported file type. Allowed: " + accepted);
    }

    private void enforceCounts(Long loanId, String itemCode, RequirementCatalog.Item item) {
        long current = attachmentRepository.countByLoanIdAndItemCodeAndIsDeletedFalse(loanId, itemCode);
        if (!item.isMultiUpload() && current >= 1)
            throw new IllegalArgumentException("Only 1 file allowed for " + itemCode);
        Integer max = item.getMaxFiles() == null ? 0 : item.getMaxFiles();
        if (max > 0 && current >= max)
            throw new IllegalArgumentException("Max files reached for " + itemCode);
    }

    @Override
    public List<AttachmentDTO> getAttachmentsByLoan(Long loanId) {
        List<Attachment> attachments = attachmentRepository.findByLoanId(loanId);
        return attachments.stream().map(this::toDTO).toList();
    }

    @Override
    public AttachmentDTO getAttachmentByLoanAndId(Long loanId, Long attachmentId) {
        Attachment attachment = attachmentRepository.findByIdAndLoanId(attachmentId, loanId)
                .orElseThrow(() -> new EntityNotFoundException("Attachment not found for this loan."));
        return toDTO(attachment);
    }

    private AttachmentDTO toDTO(Attachment a) {
        String presigned = presignReadUrl(a, Duration.ofMinutes(10));
        return new AttachmentDTO(
            a.getId(),
            presigned,
            a.getAttachmentType(),
            a.getOriginalFileName(),
            a.getDescription(),
            a.getIsDeleted(),
            a.getSubmittedAt(),
            a.getModifiedAt(),
            a.getLoan().getId()
        );
    }

    @Override
    public Resource downloadAttachment(Long loanId, Long attachmentId)
            throws EntityNotFoundException, FileStorageException, DecryptionException {

        Attachment a = findAttachmentForLoan(loanId, attachmentId);

        GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                .bucket(a.getBucket())
                .key(a.getS3Key())
                .build();

        try {
            ResponseInputStream<GetObjectResponse> s3InputStream = s3Client.getObject(getObjectRequest);
            return new InputStreamResource(s3InputStream);
        } catch (UncheckedIOException e) {
            throw new FileStorageException("IO error when reading attachment from S3.", e);
        } catch (S3Exception e) {
            throw new FileStorageException("S3 error when downloading attachment: " + e.awsErrorDetails().errorMessage(), e);
        }
    }

    @Override
    public String getDecryptedFilename(Long loanId, Long attachmentId) throws DecryptionException {
        Attachment attachment = findAttachmentForLoan(loanId, attachmentId);
        return Optional.ofNullable(attachment.getOriginalFileName()).orElse("attachment");
    }

    private Attachment findAttachmentForLoan(Long loanId, Long attachmentId) {
        return attachmentRepository.findByIdAndLoanId(attachmentId, loanId)
                .orElseThrow(() -> new EntityNotFoundException("Attachment not found for this loan."));
    }


    private String presignReadUrl(Attachment a, Duration ttl) {
        var getReq = GetObjectRequest.builder()
                .bucket(a.getBucket())
                .key(a.getS3Key())
                .build();
        PresignedGetObjectRequest p = s3Presigner.presignGetObject(b -> b
                .signatureDuration(ttl)
                .getObjectRequest(getReq));
        return p.url().toString();
    }

}
