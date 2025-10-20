package com.java.loan.model.client.business;

import com.java.loan.model.client.ClientLoan;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.ZonedDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "business_existing_loans")
@Getter
@Setter
public class BusinessExistingLoans implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "financial_institution", nullable = false)
    private String financialInstitution;

    @Column(name = "loan_amount")
    private BigDecimal loanAmount;

    @Column(name = "date_granted")
    private String dateGranted;

    @Column(name = "maturity_date")
    private String maturityDate;

    @Column(name = "outstanding_balance")
    private BigDecimal outstandingBalance;

    @Column(name = "collaterals_offered")
    private String collateralsOffered;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "client_loan_id", referencedColumnName = "id", nullable = false)
    private ClientLoan clientLoan;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private ZonedDateTime updatedAt;
}
