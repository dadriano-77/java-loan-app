package com.java.loan.dto.client.individual;

import com.java.loan.dto.client.*;
import com.java.loan.model.client.enums.ClientCivilStatus;
import com.java.loan.model.client.enums.ClientGender;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class IndividualClientProfileDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String middleName;
    private String suffix;
    private LocalDate dateOfBirth;
    private String placeOfBirth;
    private String citizenship;
    private ClientGender gender;
    private ClientCivilStatus civilStatus;
    private Integer numberOfDependents;
    private String motherMaidenName;
    private String fatherName;

    private SocialMediaDTO socialMedia;
    private ReferralInfoDTO referralInfo;
    private PersonnelRelationDTO personnelRelation;
    private List<ContactDTO> contacts;
    private List<IndividualClientAddressDTO> addresses;
    private IndividualClientSpouseProfileDTO spouseProfile;
    private IndividualClientIncomeDetailsDTO incomeDetails;
    private IndividualClientSpouseIncomeDetailsDTO spouseIncomeDetails;
    private List<GovernmentIdDTO> governmentIds;
    private List<IndividualClientBusinessTradeReferenceDTO> tradeReferences;
    private List<IndividualClientOtherReferenceDTO> otherReferences;

}
