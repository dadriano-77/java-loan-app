package com.java.loan.dto.client.business.cpc;

import com.java.loan.model.client.enums.ClientGender;
import lombok.Data;

@Data
public class BusinessCPCAuthorizedRepresentativeDTO {
    private Long id;
    private String firstName;
    private String middleName;
    private String lastName;
    private String suffix;
    private String mobileNumber;
    private String landlineNumber;
    private String emailAddress;
    private ClientGender gender;
    private String governmentId;
}
