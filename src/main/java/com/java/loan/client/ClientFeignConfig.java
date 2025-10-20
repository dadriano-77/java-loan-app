package com.java.loan.client;

import feign.Logger;
import feign.Request;
import feign.RequestInterceptor;
import feign.Retryer;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import static java.util.concurrent.TimeUnit.SECONDS;

public class ClientFeignConfig {

    @Bean
    public RequestInterceptor authForwardingInterceptor() {
        return template -> {
            var attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attrs != null) {
                HttpServletRequest req = attrs.getRequest();
                String auth = req.getHeader("Authorization");
                if (auth != null && !auth.isBlank()) template.header("Authorization", auth);
                String corr = req.getHeader("X-Correlation-Id");
                if (corr != null) template.header("X-Correlation-Id", corr);
            }
        };
    }

    @SuppressWarnings("java:S1874")
    @Bean
    public Request.Options feignOptions() {
        return new Request.Options(3_000, 8_000); // connect, read
    }

    @Bean
    public Retryer retryer() {
        return new Retryer.Default(200, SECONDS.toMillis(2), 3);
    }

    @Bean
    Logger.Level feignLoggerLevel() {
        return Logger.Level.BASIC;
    }
}
