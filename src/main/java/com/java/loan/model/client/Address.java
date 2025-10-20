package com.java.loan.model.client;

import com.java.loan.model.enums.AddressOwnership;
import com.java.loan.model.enums.AddressType;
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
@Table(name = "addresses")
@Getter
@Setter
public class Address implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "house_no")
    private String houseNo;

    @Column(name = "street")
    private String street;

    @Column(name = "subdivision")
    private String subdivision;

    @Column(name = "barangay")
    private String barangay;

    @Column(name = "city_municipality")
    private String cityMunicipality;

    @Column(name = "province")
    private String province;

    @Column(name = "region")
    private String region;

    @Column(name = "zip_code")
    private String zipCode;

    @Column(name = "length_of_stay")
    private String lengthOfStay;

    @Enumerated(EnumType.STRING)
    @Column(name = "address_type", nullable = false)
    private AddressType addressType;

    @Enumerated(EnumType.STRING)
    @Column(name = "address_ownership", nullable = false)
    private AddressOwnership addressOwnership;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private ZonedDateTime updatedAt;
}
