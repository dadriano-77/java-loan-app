package com.java.loan.repository.client;


import com.java.loan.dto.client.GovernmentIdDTO;
import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.GovernmentId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface GovernmentIdRepository extends JpaRepository<GovernmentId, Long> {


    List<GovernmentId> findByClientLoan(ClientLoan client);

    @Query("""
      select new com.java.loan.dto.client.GovernmentIdDTO(
        g.id, g.idType, g.idNumber, g.expiryDate, g.isPrimary
      )
      from GovernmentId g
      where g.clientLoan.clientId = :clientId
      order by g.isPrimary desc, g.id asc
    """)
    List<GovernmentIdDTO> findAllDtoByClientId(String clientId);
}
