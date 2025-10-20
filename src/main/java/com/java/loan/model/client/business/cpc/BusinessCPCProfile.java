package com.java.loan.model.client.business.cpc;


import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.enums.business.BusinessCPCSubType;
import com.java.loan.model.client.enums.business.FirmSize;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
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
@Table(name = "cpc_profiles")
@Getter
@Setter
public class BusinessCPCProfile implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false, unique = true)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "client_sub_type")
    @Enumerated(EnumType.STRING)
    private BusinessCPCSubType clientSubType;

    @Column(name = "business_name", nullable = false)
    private String businessName;

    @Column(name = "tin", nullable = false)
    private String tin;

    @Column(name = "years_of_operation")
    private Integer yearsOfOperation;

    @Column(name = "number_of_branches")
    private Integer numberOfBranches;

    @Column(name = "number_of_subsidiaries")
    private Integer numberOfSubsidiaries;

    @Column(name = "social_media")
    private String socialMedia;

    @Size(max = 255)
    @Column(name = "nature_of_business", length = 255)
    private String natureOfBusiness;

    @Column(name = "business_activity", length = 500)
    private String businessActivity;

    @Column(name = "is_majority_owned_by_female")
    private Boolean isMajorityOwnedByFemale;

    @Column(name = "is_female_led")
    private Boolean isFemaleLed;

    @Enumerated(EnumType.STRING)
    @Column(name = "firm_size")
    private FirmSize firmSize;

    @DecimalMin("0")
    @Column(name = "annual_sales")
    private BigDecimal annualSales;

    @Column(name = "full_time_employees")
    private Integer fullTimeEmployees;

    @Column(name = "part_time_employees")
    private Integer partTimeEmployees;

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
