package com.java.loan.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "loans")
@Getter
@Setter
public class Loan implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "loan_type_id", nullable = false)
    private LoanType loanType;

    @Column(name = "loan_purpose")
    private String loanPurpose;

    @Column(name = "loan_facility")
    private String loanFacility;

    @Column(name = "proposed_frequency_payment")
    private String proposedFrequencyPayment;

    @Column(name = "type_of_loan")
    private String typeOfLoan;

    @Column(name = "secured_type_of_loan")
    private String securedTypeOfLoan;

    @Column(name = "loan_amount")
    private Double loanAmount;

    @Column(name = "loan_term")
    private Long loanTerm;

    @Column(name = "estimated_expenditure")
    private String estimatedExpenditure;

    @Column(name = "amount_monthly_basis")
    private Double amountMonthlyBasis;

    @Column(name = "application_type")
    private String applicationType;

    @Column(name = "housing_loan_type")
    private String housingLoanType;

    @Column(name = "branch_manager_approval")
    private String branchManagerApproval;

    @Column(name = "branch_manager_approval_date")
    private LocalDateTime branchManagerApprovalDate;

    @Column(name = "loan_manager_approval")
    private String loanManagerApproval;

    @Column(name = "status")
    private String status;

    @Column(name = "loan_manager_approval_date")
    private LocalDateTime loanManagerApprovalDate;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private ZonedDateTime updatedAt;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "credit_advice_id", referencedColumnName = "id")
    private LoanCreditAdvice loanCreditAdvice;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "loan_approval_id", referencedColumnName = "id")
    private LoanApproval loanApproval;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "loan_collateral_id", referencedColumnName = "id")
    private LoanCollateral loanCollateral;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "loan_co_maker_id", referencedColumnName = "id")
    private LoanCoMaker loanCoMaker;

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<LoanGuarantor> loanGuarantorList = new ArrayList<>();

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<LoanCreditHistory> loanCreditHistoryList = new ArrayList<>();

    private String clientId;

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Attachment> attachments = new ArrayList<>();

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<SubmittedRequirements> submittedRequirements = new ArrayList<>();

}
