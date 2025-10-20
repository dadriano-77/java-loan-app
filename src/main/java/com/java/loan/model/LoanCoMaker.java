package com.java.loan.model;

import com.java.loan.model.client.Address;
import com.java.loan.model.enums.EmploymentType;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.Date;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "loan_co_makers")
@Getter
@Setter
public class LoanCoMaker implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "middle_name")
    private String middleName;

    @Temporal(TemporalType.DATE)
    @Column(name = "date_of_birth")
    private Date dateOfBirth;

    @Column(name = "place_of_birth")
    private String placeOfBirth;

    @Column(name = "citizenship")
    private String citizenship;

    @Column(name = "tin_no")
    private String tinNo;

    @Column(name = "sss_no")
    private String sssNo;

    @Column(name = "other_id_no")
    private String otherIdNo;

    @Column(name = "mobile_no")
    private String mobileNo;

    @Column(name = "mobile_network")
    private String mobileNetwork;

    @Column(name = "office_no")
    private String officeNo;

    @Column(name = "email_address")
    private String emailAddress;

    @Column(name = "other_contact_no")
    private String otherContactNo;

    @Enumerated(EnumType.STRING)
    @Column(name = "employment_type", nullable = false)
    private EmploymentType employmentType;

    private String nameOfEmployment;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "employment_address_id", referencedColumnName = "id")
    private Address employmentAddress;

    @Column(name = "employment_tenure")
    private String employmentTenure;

    @Column(name = "other_source_of_income")
    private String otherSourceOfIncome;

    @Column(name = "other_source_of_income_tenure")
    private String otherSourceOfIncomeTenure;

    @Column(name = "gross_monthly_income")
    private Double grossMonthlyIncome;

    @Column(name = "other_monthly_income")
    private Double otherMonthlyIncome;

    @Column(name = "total_monthly_income")
    private Double totalMonthlyIncome;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id", referencedColumnName = "id")
    private Address address;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private ZonedDateTime updatedAt;


}
