package com.java.loan.dto.client.individual.response;

import java.time.LocalDate;

public record IndividualClientSearchResultDTO(
        Long clientId,
        String internalClientId,
        String firstName,
        String middleName,
        String lastName,
        LocalDate dateOfBirth,
        String mobileNumber,
        String email,
        String governmentId
) {}