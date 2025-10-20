package com.java.loan.model;

import com.java.loan.model.client.BaseAddress;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "collateral_re_loan")
@Getter
@Setter
public class CollateralReLoan extends BaseAddress implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "re_loan_date_time")
    private LocalDateTime reLoanDateTime;

    @Column(name = "appraiser_number")
    private String appraiserNumber;

    @Column(name = "cmap")
    private String cmap;

    @Column(name = "nfis")
    private String nfis;

    @Column(name = "branch_officer")
    private String branchOfficer;

    @Column(name = "borrower_first_name")
    private String borrowerFirstName;

    @Column(name = "borrower_last_name")
    private String borrowerLastName;

    @Column(name = "borrower_middle_name")
    private String borrowerMiddleName;

    @Column(name = "borrower_suffix")
    private String borrowerSuffix;

    @Column(name = "owner_of_title")
    private String ownerOfTitle;

    @Column(name = "property_area_in_square_meters")
    private String propertyAreaInSquareMeters;

    @Column(name = "name_collateral_document")
    private String nameCollateralDocument;

    @Column(name = "transfer_certificate_of_title")
    private String transferCertificateOfTitle;

    @Column(name = "tax_declaration_title_number")
    private String taxDeclarationTitleNumber;

    @Column(name = "spouse_valid_id_name")
    private String spouseValidIdName;

    @Column(name = "previous_appraisal_report_date")
    private LocalDate previousAppraisalReportDate;

    @Column(name = "remarks", length = 2000)
    private String remarks;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_id", nullable = false)
    private Loan loan;

}
