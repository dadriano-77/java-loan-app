package com.java.loan.dto.client;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuditTrailDTO {
    private Long id;
    private String resourceType;
    private String resourceId;
    private String event;
    private String description;
    private String username;
}
