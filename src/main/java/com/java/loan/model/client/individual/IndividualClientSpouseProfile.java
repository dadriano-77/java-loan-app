package com.java.loan.model.client.individual;


import com.java.loan.model.client.BaseSpouseProfile;
import com.java.loan.model.client.ClientLoan;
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
@Table(name = "ind_spouse")
@Getter
@Setter
public class IndividualClientSpouseProfile extends BaseSpouseProfile implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "place_of_birth")
    private String placeOfBirth;

    @Column(name = "citizenship")
    private String citizenship;

    @Column(name = "tin_number")
    private String tinNumber;

    @Column(name = "sss_number")
    private String sssNumber;

    @Column(name = "other_ids")
    private String otherIds;

    @Column(name = "mobile_Number")
    private String mobileNumber;

    @Column(name = "mobile_type")
    private String mobileType;

    @Column(name = "office_phone")
    private String officePhone;

    @Column(name = "email")
    private String email;

    @Column(name = "other_contact")
    private String otherContact;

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
