package com.java.loan.dto.client.business;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BusinessRegistrationDTO {
    private Long id;
    private String registrationType;
    private LocalDate dateOfRegistration;
    private LocalDate expiryDate;
    private String registrationNumber;
}
