package com.java.loan.controller;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginSuccessController {

    // check active profile
    @Value("${spring.profiles.active:}")
    private String activeProfile;

    @GetMapping("/login/success")
    public ResponseEntity<?> loginSuccess(@RegisteredOAuth2AuthorizedClient OAuth2AuthorizedClient client) {
        ResponseCookie cookie = ResponseCookie.from("access_token", client.getAccessToken().getTokenValue())
                .secure(true) // Only over HTTPS
                .path("/")
                .maxAge(Duration.ofHours(1))
                .sameSite("Lax") // or "None" if you're testing on HTTPS in local
                .build();

        String location = isDev() ? "https://bm-loan-app.local:3000" : "/dashboard";

        // Redirect with cookie set
        return ResponseEntity.status(302)
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .header(HttpHeaders.LOCATION, location)
                .build();
    }

    public boolean isDev() {
        return "dev".equalsIgnoreCase(activeProfile);
    }
}
