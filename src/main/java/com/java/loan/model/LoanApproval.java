package com.java.loan.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.time.ZonedDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "loan_approvals")
@Getter
@Setter
public class LoanApproval implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    @Column(name = "approved_loan_amount")
    private Double approvedLoanAmount;

    @Column(name = "term")
    private Long term;

    @Column(name = "interest_rate")
    private Double interestRate;

    @Column(name = "monthly_amortization")
    private Double monthlyAmortization;

    @Column(name = "mode_of_payment")
    private String modeOfPayment;

    @Column(name = "fire_insurance")
    private String fireInsurance;

    @Column(name = "title_no")
    private String titleNo;

    @Column(name = "approval_remarks")
    private String approvalRemarks;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private ZonedDateTime updatedAt;
}
