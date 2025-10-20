package com.java.loan.model;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "collateral_documents")
@Getter
@Setter
public class CollateralDocument implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "collateral_clearance_id", nullable = false)
    private CollateralClearance collateralClearance;

    @Column(name = "document_type", nullable = false)
    private String documentType;

    @Column(name = "file_url")
    private String fileUrl;

    @Column(name = "date_submitted")
    private LocalDate dateSubmitted;

    @Column(name = "remarks")
    private String remarks;
}
