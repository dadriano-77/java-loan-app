package com.java.loan.repository.client.business.isp;


import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.business.isp.BusinessISPProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BusinessISPProfileRepository
        extends JpaRepository<BusinessISPProfile, Long> {

    Optional<BusinessISPProfile> findByClientLoan(ClientLoan client);
}
