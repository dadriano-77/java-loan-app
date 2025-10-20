package com.java.loan.model.client.individual;


import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.enums.individual.SpouseEmploymentType;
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
@Table(name = "ind_spouse_incomes")
@Getter
@Setter
public class IndividualClientSpouseIncomeDetails implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false, unique = true)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "employment_type")
    private SpouseEmploymentType employmentType;

    @Column(name = "employer_or_business_name")
    private String employerOrBusinessName;

    @Column(name = "employment_address")
    private String employmentAddress;

    @Column(name = "tenure")
    private String tenure;

    @Column(name = "other_source_of_income")
    private String otherSourceOfIncome;

    @Column(name = "other_tenure")
    private String otherTenure;

    @Column(name = "gross_monthly_income")
    private String grossMonthlyIncome;

    @Column(name = "other_monthly_income")
    private String otherMonthlyIncome;

    @Column(name = "total_monthly_income")
    private String totalMonthlyIncome;

    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "client_loan_id", referencedColumnName = "id", nullable = false)
    private ClientLoan clientLoan;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private ZonedDateTime updatedAt;
}
