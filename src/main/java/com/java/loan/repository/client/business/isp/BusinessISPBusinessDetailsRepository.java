package com.java.loan.repository.client.business.isp;


import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.business.isp.BusinessISPBusinessDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface BusinessISPBusinessDetailsRepository
        extends JpaRepository<BusinessISPBusinessDetails, Long> {

    Optional<BusinessISPBusinessDetails> findByClientLoan(ClientLoan clientLoan);
}
