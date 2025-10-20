package com.java.loan.model.client.business.isp;

import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.enums.business.FirmSize;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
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
@Table(name = "isp_business_details")
@Getter
@Setter
public class BusinessISPBusinessDetails implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, unique = true, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "trade_name",nullable = false)
    private String tradeName;

    @Column(name = "years_of_operation")
    private Integer yearsOfOperation;

    @Column(name = "number_of_branches")
    private Integer numberOfBranches;

    @Column(name = "social_media")
    private String socialMedia;

    @Column(name = "has_female_manager")
    private Boolean hasFemaleManager;

    @Column(name = "has_female_head_officer")
    private Boolean hasFemaleHeadOfficer;

    @Size(max = 255)
    @Column(name = "nature_of_business")
    private String natureOfBusiness;

    @Column(name = "business_activity", length = 500)
    private String businessActivity;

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
