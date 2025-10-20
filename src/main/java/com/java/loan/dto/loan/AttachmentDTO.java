package com.java.loan.dto.loan;

import java.time.Instant;

public record AttachmentDTO(
        Long id,
        String attachmentUrl,
        String attachmentType,
        String originalFileName,
        String description,
        Boolean isDeleted,
        Instant submittedAt,
        Instant modifiedAt,
        Long loanId
) {}

