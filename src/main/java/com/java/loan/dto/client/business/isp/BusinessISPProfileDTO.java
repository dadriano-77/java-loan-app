package com.java.loan.dto.client.business.isp;

import com.java.loan.model.client.enums.ClientCivilStatus;
import com.java.loan.model.client.enums.ClientGender;
import com.java.loan.model.client.enums.business.BusinessISPSubType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BusinessISPProfileDTO {
    private Long id;
    private BusinessISPSubType clientSubType;
    private String firstName;
    private String middleName;
    private String lastName;
    private String suffix;
    private ClientCivilStatus civilStatus;
    private LocalDate dateOfBirth;
    private String placeOfBirth;
    private String citizenship;
    private ClientGender gender;
    private String motherMaidenName;
    private String clientId;
}
