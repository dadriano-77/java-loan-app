package com.java.loan.dto.client.business.isp;

import com.java.loan.model.client.enums.business.BusinessClientOwnership;
import lombok.Data;

@Data
public class BusinessISPHomeAddressDTO {
    private Long id;
    private String addressLine;
    private String street;
    private String subdivision;
    private String barangay;
    private String cityMunicipality;
    private String province;
    private String region;
    private String zipCode;
    private BusinessClientOwnership ownership;
    private String lengthOfStay;
}
