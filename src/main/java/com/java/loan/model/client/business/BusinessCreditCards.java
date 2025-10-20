package com.java.loan.model.client.business;

import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.enums.business.CreditCardOwnershipType;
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
@Table(name = "business_existing_credit_cards")
@Getter
@Setter
public class BusinessCreditCards implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "financial_institution", nullable = false)
    private String financialInstitution;

    @Column(name = "credit_limit")
    private BigDecimal creditLimit;

    @Column(name = "outstanding_balance")
    private BigDecimal outstandingBalance;

    @Enumerated(EnumType.STRING)
    @Column(name = "ownership_type")
    private CreditCardOwnershipType ownershipType;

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
