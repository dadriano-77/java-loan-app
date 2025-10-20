package com.java.loan.repository.client.business;

import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.business.BusinessExistingLoans;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface BusinessExistingLoansRepository
        extends JpaRepository<BusinessExistingLoans, Long> {

    List<BusinessExistingLoans> findByClientLoan(ClientLoan client);

}
