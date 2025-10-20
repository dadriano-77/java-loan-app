package com.java.loan.dto.hris;

import java.util.List;
import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserProfileDTO {
    private Long id;
    private String username;
    private String emailVerified;
    private String role;
    private String nickname;
    private String preferredUsername;
    private String givenName;
    private String middleName;
    private String familyName;

    private String manager;
    private String jobTitle;
    private String department;

    private List<String> authorities;

    public static UserProfileDTO fromClaims(Map<String, Object> claims) {
        UserProfileDTO dto = new UserProfileDTO();
        dto.setId(Long.valueOf(claims.get("id").toString()));
        dto.setUsername(claims.get("sub").toString());
        dto.setEmailVerified(String.valueOf(claims.get("email_verified")));
        dto.setRole((String) claims.get("role"));
        dto.setNickname((String) claims.get("nickname"));
        dto.setPreferredUsername((String) claims.get("preferred_username"));
        dto.setGivenName((String) claims.get("given_name"));
        dto.setMiddleName((String) claims.get("middle_name"));
        dto.setFamilyName((String) claims.get("family_name"));

        dto.setManager((String) claims.get("manager"));
        dto.setJobTitle((String) claims.get("jobTitle"));
        dto.setDepartment((String) claims.get("department"));

        // Handle authorities which might be a List
        Object authoritiesObj = claims.get("authorities");
        if (authoritiesObj instanceof List) {
            dto.setAuthorities((List<String>) authoritiesObj);
        }

        return dto;
    }

    public static UserProfileDTO fromUser(com.java.hris.model.User user) {
        UserProfileDTO dto = new UserProfileDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUserId());
        dto.setGivenName(user.getFirstName());
        dto.setMiddleName(user.getMiddlename() != null ? user.getMiddlename() : "");
        dto.setFamilyName(user.getLastName() != null ? user.getLastName() : "");
        dto.setNickname(user.getNickname() != null ? user.getNickname() : "");
        return dto;
    }

    public static UserProfileDTO sampleUserProfile() {
        UserProfileDTO dto = new UserProfileDTO();
        dto.setId(90L);
        dto.setUsername("25-8389");
        dto.setEmailVerified("true");
        dto.setRole("HR-ADMIN");
        dto.setNickname("Raffy");
        dto.setPreferredUsername("25-8389");
        dto.setGivenName("Rafael");
        dto.setMiddleName("");
        dto.setFamilyName("Lopez");
        dto.setAuthorities(List.of("CLIENT_MANAGEMENT_ACCESS"));
        return dto;
    }
}