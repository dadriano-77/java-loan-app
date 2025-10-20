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

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "loan_credit_advice")
@Getter
@Setter
public class LoanCreditAdvice implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, updatable = false)
    private Long id;

    @Column(name = "maximum_loan_amount")
    private Double maximumLoanAmount;

    @Column(name = "recommended_loan_amount")
    private Double recommendedLoanAmount;

    @Column(name = "recommended_term")
    private Long recommendedTerm;

    @Column(name = "brr_score")
    private String brrScore;

    @Column(name = "monthly_net_cash")
    private String monthlyNetCash;

    @Column(name = "advice_by")
    private String adviceBy;

    @Column(name = "collection_manager")
    private String collectionManager;

    @Column(name = "credit_advice_date")
    private LocalDateTime creditAdviceDate;

    @Column(name = "remarks")
    private String remarks;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private ZonedDateTime updatedAt;
}
