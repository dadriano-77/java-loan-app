package com.java.loan.model;

import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "collateral_clearances")
@Getter
@Setter
public class CollateralClearance implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many clearances per loan, or OneToOne if only one per loan
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_id", nullable = false)
    private Loan loan;

    @Column(name = "application_id", nullable = false)
    private String applicationId;

    @Column(name = "loan_type", nullable = false)
    private String loanType;

    @Column(name = "loan_sub_type")
    private String loanSubType;

    @Column(name = "clearance_date")
    private LocalDate clearanceDate;

    @Column(name = "branch_manager")
    private String branchManager;

    @Column(name = "borrower")
    private String borrower;

    @Column(name = "owner_of_title")
    private String ownerOfTitle;

    @OneToMany(mappedBy = "collateralClearance", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CollateralDocument> documents = new ArrayList<>();


    @Column(name = "remarks")
    private String remarks;
}
