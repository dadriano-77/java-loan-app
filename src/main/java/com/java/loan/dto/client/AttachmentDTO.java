package com.java.loan.dto.client;

import java.time.ZonedDateTime;

public record AttachmentDTO(Long id,
                           String attachmentUrl,
                           String attachmentType,
                           String originalFileName,
                           String description,
                           Boolean isDeleted,
                           ZonedDateTime submittedAt,
                           ZonedDateTime modifiedAt,
                           Long clientId
) {}
