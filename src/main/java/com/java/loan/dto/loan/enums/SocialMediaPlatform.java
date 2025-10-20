package com.java.loan.dto.loan.enums;

import lombok.Getter;

@Getter
public enum SocialMediaPlatform {
    FACEBOOK("FACEBOOK"),
    MESSENGER("MESSENGER"),
    INSTAGRAM("INSTAGRAM"),
    TIKTOK("TIKTOK"),
    OTHER("OTHER");

    private final String value;

    SocialMediaPlatform(String value) {
        this.value = value;
    }
}
