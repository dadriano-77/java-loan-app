package com.java.loan.dto.client.individual;

import com.java.loan.model.client.enums.individual.IndividualClientAddressType;
import com.java.loan.model.client.enums.individual.IndividualClientOwnership;
import lombok.Data;

@Data
public class IndividualClientAddressDTO {
    private Long id;
    private String addressLine;
    private String street;
    private String subdivision;
    private String barangay;
    private String cityMunicipality;
    private String province;
    private String region;
    private String zipCode;

    private IndividualClientAddressType addressType;
    private String lengthOfStay;
    private IndividualClientOwnership ownership;
}
