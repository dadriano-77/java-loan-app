package com.java.loan.controller;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.java.hris.repository.EmployeeRepository;
import com.java.loan.dto.hris.UserProfileDTO;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final EmployeeRepository employeeRepository;

    public UserController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/me")
    public ResponseEntity<?> getUserInfo(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(jwt.getClaims());
    }

    @SuppressWarnings("unchecked")
    @GetMapping("/profile")
    public ResponseEntity<?> getUserProfile(@AuthenticationPrincipal Jwt jwt) {
        Map<String, Object> claims = jwt.getClaims();
        UserProfileDTO userProfile = UserProfileDTO
                .fromUser(employeeRepository.findByUserId(claims.get("sub").toString())
                        .orElseThrow(() -> new RuntimeException("User not found")));
        userProfile.setAuthorities((List<String>) claims.getOrDefault("authorities", List.of()));
        userProfile.setRole((String) claims.getOrDefault("role", "USER"));
        return ResponseEntity.ok(userProfile);
    }

    @GetMapping("/oauth2/token")
    public ResponseEntity<?> test(@RegisteredOAuth2AuthorizedClient OAuth2AuthorizedClient client) {
        ResponseCookie cookie = ResponseCookie.from("access_token", client.getAccessToken().getTokenValue())
                .httpOnly(true)
                .secure(true) // only over HTTPS in production
                .path("/")
                .maxAge(Duration.ofHours(1))
                .sameSite("Strict")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body("Access token set in cookie");
    }

}