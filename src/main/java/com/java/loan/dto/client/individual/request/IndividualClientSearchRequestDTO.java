package com.java.loan.dto.client.individual.request;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class IndividualClientSearchRequestDTO {
    private String firstName;
    private String lastName;
    private String middleName;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate birthday;

    private String mobileNumber;
    private String email;
    private String governmentId;
}
