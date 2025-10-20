package com.java.loan.service.remote;

import com.java.loan.dto.hris.UserProfileDTO;
import com.java.loan.dto.loan.AuditTrailDTO;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AuditTrailServiceImpl implements AuditTrailService {

    private final WebClient client;

    private static final Logger log = LoggerFactory.getLogger(AuditTrailServiceImpl.class);

    @Value("${audit-trail-service.url}")
    private String auditServiceUrl;

    @Override
    public void postAuditTrail(AuditTrailDTO auditEvent) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Object principal = authentication.getPrincipal();

        if (principal instanceof OidcUser oidcUser) {
            UserProfileDTO userDto = UserProfileDTO.fromClaims(oidcUser.getUserInfo().getClaims());
            auditEvent.setUsername(userDto.getUsername());
        }

        client.post()
                .uri(auditServiceUrl)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Mono.just(auditEvent), AuditTrailDTO.class)
                .retrieve()
                .bodyToMono(AuditTrailDTO.class)
                .onErrorResume(ex -> {
                    log.error("Failed to log audit-trail: {} : {}", auditEvent.getEvent(), auditEvent.getDescription());
                    return Mono.empty();
                })
                .block();
    }
}
