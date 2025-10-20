package com.java.loan.repository.client.business.cpc;


import com.java.loan.model.client.business.cpc.BusinessCPCAuthorizedRepresentative;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusinessCPCAuthorizedRepresentativesRepository
        extends JpaRepository<BusinessCPCAuthorizedRepresentative, Long> {
}
