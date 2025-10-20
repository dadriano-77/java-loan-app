package com.java.loan.model.client.business.isp;


import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.enums.ClientCivilStatus;
import com.java.loan.model.client.enums.ClientGender;
import com.java.loan.model.client.enums.business.BusinessISPSubType;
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
@Table(name = "isp_profiles")
@Getter
@Setter
public class BusinessISPProfile implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false, unique = true)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "client_sub_type")
    @Enumerated(EnumType.STRING)
    private BusinessISPSubType clientSubType;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "middle_name", nullable = false, length = 100)
    private String middleName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "suffix", length = 100)
    private String suffix;

    @Enumerated(EnumType.STRING)
    @Column(name = "civil_status", nullable = false)
    private ClientCivilStatus civilStatus;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "place_of_birth")
    private String placeOfBirth;

    @Column(name = "citizenship", nullable = false, length = 100)
    private String citizenship;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false)
    private ClientGender gender;

    @Column(name = "mother_maiden_name")
    private String motherMaidenName;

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
