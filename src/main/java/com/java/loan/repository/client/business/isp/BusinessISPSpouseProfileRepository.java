package com.java.loan.repository.client.business.isp;

import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.business.isp.BusinessISPSpouseProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface BusinessISPSpouseProfileRepository
        extends JpaRepository<BusinessISPSpouseProfile, Long> {

    Optional<BusinessISPSpouseProfile> findByClientLoan(ClientLoan clientLoan);
}
