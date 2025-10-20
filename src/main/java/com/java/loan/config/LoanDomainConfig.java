package com.java.loan.config;

import java.time.ZonedDateTime;
import java.util.Optional;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.auditing.DateTimeProvider;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EntityScan("com.java.loan.model")
@EnableJpaAuditing(dateTimeProviderRef = "loanAuditingDateTimeProvider")
public class LoanDomainConfig {

    @Bean(name = "loanAuditingDateTimeProvider")
    public DateTimeProvider dateTimeProvider() {
        return () -> Optional.of(ZonedDateTime.now());
    }

}
