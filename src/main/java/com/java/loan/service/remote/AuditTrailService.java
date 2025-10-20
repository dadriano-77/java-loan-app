package com.java.loan.service.remote;

import com.java.loan.dto.loan.AuditTrailDTO;

public interface AuditTrailService {

    void postAuditTrail(AuditTrailDTO auditEvent);
}
