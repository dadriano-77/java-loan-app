package com.java.loan.dto.client;

import lombok.Data;

@Data
public class ReferralInfoDTO {
    private String referralCode;
    private String referredBy;
    private String relationship;
}
