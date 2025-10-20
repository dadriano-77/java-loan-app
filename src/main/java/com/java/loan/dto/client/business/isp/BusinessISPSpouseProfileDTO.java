package com.java.loan.dto.client.business.isp;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BusinessISPSpouseProfileDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String middleName;
    private String suffix;
    private LocalDate dateOfBirth;
}
