package com.java.loan.repository.client.business;

import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.business.BusinessCreditCards;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface BusinessCreditCardsRepository extends JpaRepository<BusinessCreditCards, Long> {

    List<BusinessCreditCards> findByClientLoan(ClientLoan client);


}
