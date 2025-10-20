package com.java.loan.model;

import com.java.loan.model.enums.CreditHistoryStatus;
import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.ZonedDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "loan_credit_history")
@Getter
@Setter
public class LoanCreditHistory implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "credit_status", nullable = false)
    private CreditHistoryStatus creditStatus;

    @Column(name = "institution_name", length = 100)
    private String institutionName;

    @Column(name = "kind_of_loan", length = 50)
    private String kindOfLoan;

    @Column(length = 50)
    private String status;

    @Column
    private Long term;

    @Column(name = "grant_date")
    private LocalDate grantDate;

    @Column
    private Double amount;

    @Column(name = "monthly_payment")
    private Double monthlyPayment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_id", nullable = false)
    @JsonBackReference
    private Loan loan;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private ZonedDateTime updatedAt;
}
