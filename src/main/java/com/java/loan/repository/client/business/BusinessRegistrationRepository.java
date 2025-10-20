package com.java.loan.repository.client.business;

import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.business.BusinessRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BusinessRegistrationRepository
        extends JpaRepository<BusinessRegistration, Long> {

    List<BusinessRegistration> findByClientLoan(ClientLoan client);

}
