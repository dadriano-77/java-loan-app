package com.java.loan.model;

import com.java.loan.model.client.Address;
import com.java.loan.model.enums.CollateralType;
import com.java.loan.model.enums.PropertyType;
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
@Table(name = "loan_collaterals")
@Getter
@Setter
public class LoanCollateral implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title_no")
    private String titleNo;

    @Enumerated(EnumType.STRING)
    @Column(name = "property_type", nullable = false)
    private PropertyType propertyType;

    @Enumerated(EnumType.STRING)
    @Column(name = "collateral_type", nullable = false)
    private CollateralType collateralType;

    @Column(name = "is_existing_liens")
    private Boolean isExistingLiens;

    @Column(name = "liens_details")
    private String liensDetails;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "property_address_id", referencedColumnName = "id")
    private Address propertyAddress;

    @Column(name = "registered_owner")
    private String registeredOwner;

    @Column(name = "no_of_owners")
    private Integer noOfOwners;

    @Column(name = "relation_to_owner")
    private String relationToOwner;

    @Column(name = "owner_civic_status")
    private String ownerCivicStatus;

    @Column(name = "owner_age")
    private String ownerAge;

    @Column(name = "owner_contact_no")
    private String ownerContactNo;

    @Column(name = "owner_tin_no")
    private String ownerTinNo;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "owner_address_id", referencedColumnName = "id")
    private Address ownerAddress;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private ZonedDateTime updatedAt;
}
