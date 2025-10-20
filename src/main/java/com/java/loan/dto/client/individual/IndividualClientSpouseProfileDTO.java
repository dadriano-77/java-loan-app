package com.java.loan.dto.client.individual;

import lombok.Data;

import java.time.LocalDate;

@Data
public class IndividualClientSpouseProfileDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String middleName;
    private String suffix;
    private LocalDate dateOfBirth;
    private String placeOfBirth;
    private String citizenship;
    private String tinNumber;
    private String sssNumber;
    private String otherIds;
    private String mobileNumber;
    private String mobileType;
    private String officePhone;
    private String email;
    private String otherContact;
}
