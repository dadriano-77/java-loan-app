package com.java.loan.repository.client.business;

import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.business.TopTradeReferences;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TopTradeReferencesRepository
        extends JpaRepository<TopTradeReferences, Long> {

    List<TopTradeReferences> findByClientLoan(ClientLoan clientLoan);

}
