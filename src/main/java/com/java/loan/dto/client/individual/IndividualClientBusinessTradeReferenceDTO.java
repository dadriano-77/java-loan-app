package com.java.loan.dto.client.individual;

import com.java.loan.model.client.enums.individual.IndividualClientTradeType;
import lombok.Data;

@Data
public class IndividualClientBusinessTradeReferenceDTO {
    private Long id;
    private IndividualClientTradeType tradeType;
    private String companyName;
    private String contactPerson;
    private String position;
    private String contactNumber;
}
