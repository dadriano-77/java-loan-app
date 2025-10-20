package com.java.loan.model;

import com.java.loan.model.enums.DocumentRequirementTypeEnum;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.io.Serial;
import java.io.Serializable;
import java.time.ZonedDateTime;

@Entity
@Table(name = "submitted_requirements")
public class SubmittedRequirements implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Column(name = "attachment_url", nullable = false)
    private String attachmentUrl;

    @Enumerated(EnumType.STRING)
    @Column
    private DocumentRequirementTypeEnum documentRequirementType;

    @Column
    private String status;

    @Column
    private String remarks;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private ZonedDateTime submittedAt;

    @LastModifiedDate
    @Column(name = "modified_at")
    private ZonedDateTime modifiedAt;

    @Column
    private Boolean isDeleted = false;

    @ManyToOne
    @JoinColumn(name = "loan_id", nullable = false)
    private Loan loan;

}
