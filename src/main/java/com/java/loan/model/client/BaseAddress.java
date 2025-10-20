package com.java.loan.model.client;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public class BaseAddress {

    @Column(name = "address_line", nullable = false)
    private String addressLine;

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

}
