package com.java.loan.dto.client.business.isp.request;

import com.java.loan.model.client.enums.ClientCivilStatus;
import com.java.loan.model.client.enums.ClientGender;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class BusinessISPSearchRequestDTO {
    private String firstName;
    private String middleName;
    private String lastName;
    private String suffix;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateOfBirth;
    private String placeOfBirth;
    private ClientGender gender;
    private ClientCivilStatus civilStatus;
    private String citizenship;
    private String motherMaidenName;
}
