package com.java.loan.model.client;


import com.java.loan.model.client.enums.SocialMediaPlatform;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;

@Embeddable
@Getter
@Setter
public class SocialMedia implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Enumerated(EnumType.STRING)
    @Column(name = "social_media_platform", length = 50)
    private SocialMediaPlatform platform;

    @Column(name = "social_media_account")
    private String account;
}
