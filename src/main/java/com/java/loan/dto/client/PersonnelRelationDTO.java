package com.java.loan.dto.client;


import lombok.Data;

@Data
public class PersonnelRelationDTO {
    private Boolean isRelated;
    private String relationToPersonnel;
    private String personnelName;
}
