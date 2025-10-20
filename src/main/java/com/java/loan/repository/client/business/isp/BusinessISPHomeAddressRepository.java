package com.java.loan.repository.client.business.isp;


import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.business.isp.BusinessISPHomeAddress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BusinessISPHomeAddressRepository
        extends JpaRepository<BusinessISPHomeAddress, Long> {

    Optional<BusinessISPHomeAddress> findByClientLoan(ClientLoan clientLoan);
}
