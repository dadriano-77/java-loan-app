package com.java.loan.dto.client.individual;

import lombok.Data;

@Data
public class IndividualClientOtherReferenceDTO {
    private Long id;
    private String nameOfReference;
    private String relationship;
    private String profession;
    private String contactNumber;
}
