package com.java.loan.repository.client;

import com.java.loan.model.client.ClientLoan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientLoanRepository extends JpaRepository<ClientLoan, Long> {

    Optional<ClientLoan> findByClientId(String clientId);
}
