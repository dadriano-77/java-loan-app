package com.java.loan.repository.client.business;

import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.business.BusinessAddress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BusinessAddressRepository extends JpaRepository<BusinessAddress, Long> {


    Optional<BusinessAddress> findByClientLoan(ClientLoan clientLoan);
}
