package com.java.loan.model.client.individual;

import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.enums.individual.IndividualClientIndustryType;
import com.java.loan.model.client.enums.individual.IndividualClientSourceOfIncomeType;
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
@Table(name = "ind_incomes")
@Getter
@Setter
public class IndividualClientIncomeDetails implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "nature_of_business")
    private IndividualClientIndustryType natureOfBusiness;

    @Enumerated(EnumType.STRING)
    @Column(name = "source_of_income")
    private IndividualClientSourceOfIncomeType sourceOfIncome;

    @Column(name = "business_ownership_percentage")
    private String businessOwnershipPercentage;

    @Column(name = "employer_or_business_name")
    private String employerOrBusinessName;

    @Column(name = "tenure")
    private String tenure;

    @Column(name = "position")
    private String position;

    @Column(name = "employment_address")
    private String employmentAddress;

    @Column(name = "other_source_of_income")
    private String otherSourceOfIncome;

    @Column(name = "other_tenure")
    private String otherTenure;

    @Column(name = "main_monthly_income")
    private String mainMonthlyIncome;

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
