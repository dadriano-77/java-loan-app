package com.java.loan.model.client.business;

import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.enums.business.AccountOwnershipType;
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
@Table(name = "business_existing_deposit_accounts")
@Getter
@Setter
public class BusinessExistingDepositAccounts implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "financial_institution", nullable = false)
    private String financialInstitution;

    @Column(name = "account_type", nullable = false)
    private String accountType;

    @Column(name = "year_opened")
    private String yearOpened;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_ownership")
    private AccountOwnershipType accountOwnership;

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
