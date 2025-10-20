package com.java.loan.dto.client;

import com.java.loan.model.client.enums.SocialMediaPlatform;
import lombok.Data;

@Data
public class SocialMediaDTO {
    private SocialMediaPlatform platform;
    private String account;
}
