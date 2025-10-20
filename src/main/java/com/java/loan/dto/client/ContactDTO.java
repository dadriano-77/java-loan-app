package com.java.loan.dto.client;

import com.java.loan.model.client.enums.ClientContactType;
import com.java.loan.model.client.enums.ClientMobileType;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ContactDTO {
    private Long id;
    private String contactDetails;
    private ClientContactType contactType;
    private ClientMobileType mobileType;
    @JsonProperty("isPrimary")
    private boolean isPrimary;
}
