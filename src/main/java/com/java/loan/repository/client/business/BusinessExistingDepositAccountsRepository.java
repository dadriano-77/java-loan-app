package com.java.loan.repository.client.business;

import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.business.BusinessExistingDepositAccounts;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface BusinessExistingDepositAccountsRepository
        extends JpaRepository<BusinessExistingDepositAccounts, Long>{

    List<BusinessExistingDepositAccounts> findByClientLoan(ClientLoan client);


}
