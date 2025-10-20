package com.java.loan.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

@Entity
@Table(name = "attachments")
@EntityListeners(AuditingEntityListener.class)
@Getter @Setter
public class Attachment implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false, unique = true)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "attachment_url")
    private String attachmentUrl;

    // NEW: Store where the file really is
    @Column(name = "bucket", length = 63)
    private String bucket;

    @Column(name = "s3_key", length = 512)
    private String s3Key;

    @Column(name = "file_name", length = 255)
    private String fileName;

    @Column(name = "content_type", length = 127)
    private String contentType;

    @Column(name = "size_bytes")
    private Long sizeBytes;

    @Column(name = "group_code", length = 32)  // e.g. personal-income
    private String groupCode;

    @Column(name = "item_code", length = 64)   // e.g. PAYSLIP_2M
    private String itemCode;

    @Column(name = "attachment_type", nullable = false)
    private String attachmentType;

    @Column
    private String originalFileName;

    @Column
    private String description;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private Instant submittedAt;

    @LastModifiedDate
    @Column(name = "modified_at")
    private Instant modifiedAt;

    @Column
    private Boolean isDeleted = false;

    @ManyToOne
    @JoinColumn(name = "loan_id", nullable = false)
    @JsonBackReference
    private Loan loan;
}
