package com.java.loan.dto.client.business;

import com.java.loan.model.client.enums.business.ReferenceType;
import lombok.Data;

@Data
public class TopTradeReferencesDTO {
    private Long id;
    private ReferenceType referenceType;
    private String name;
    private String goodsOrServices;
    private String contactPerson;
    private String contactNumber;
}
