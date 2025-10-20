package com.java.loan.model.client.individual;

import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.SocialMedia;
import com.java.loan.model.client.enums.ClientCivilStatus;
import com.java.loan.model.client.enums.ClientGender;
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
@Table(name = "ind_profiles")
@Getter
@Setter
public class IndividualClientProfile implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "middle_name", length = 100)
    private String middleName;

    @Column(name = "suffix", length = 100)
    private String suffix;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "place_of_birth")
    private String placeOfBirth;

    @Column(name = "citizenship", nullable = false, length = 100)
    private String citizenship;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false)
    private ClientGender gender;

    @Enumerated(EnumType.STRING)
    @Column(name = "civil_status", nullable = false)
    private ClientCivilStatus civilStatus;

    @Column(name = "number_of_dependents")
    private Integer numberOfDependents;

    @Column(name = "mother_maiden_name")
    private String motherMaidenName;

    @Column(name = "father_name")
    private String fatherName;

    @Embedded
    private SocialMedia socialMedia;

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
