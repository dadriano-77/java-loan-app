package com.java.loan.repository.client.business.cpc;


import com.java.loan.model.client.business.cpc.BusinessCPCProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface BusinessCPCProfileRepository
        extends JpaRepository<BusinessCPCProfile, Long> {

}
