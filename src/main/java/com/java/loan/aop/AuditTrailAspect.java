package com.java.loan.aop;

import com.java.loan.anotation.Auditable;
import com.java.loan.dto.loan.AuditTrailDTO;
import com.java.loan.service.remote.AuditTrailService;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Aspect
@Component
@RequiredArgsConstructor
public class AuditTrailAspect {

    private final AuditTrailService auditTrailService;

    @AfterReturning(pointcut = "@annotation(auditable)", returning = "result")
    public void logAudit(JoinPoint joinPoint, Auditable auditable, Object result) {
        String resourceId = extractId(result);

        AuditTrailDTO audit = AuditTrailDTO.builder()
                .resourceType(auditable.resourceType())
                .resourceId(resourceId)
                .event(auditable.event())
                .description(auditable.description())
                .build();

        auditTrailService.postAuditTrail(audit);
    }

    private String extractId(Object result) {
        if (result == null) return null;

        try {
            Method getId = result.getClass().getMethod("getId");
            Object id = getId.invoke(result);
            return id != null ? id.toString() : null;
        } catch (Exception e) {
            return null;
        }
    }
}
