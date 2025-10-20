package com.java.loan.repository.client;


import com.java.loan.dto.client.ContactDTO;
import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface ContactRepository extends JpaRepository<Contact, Long> {

    List<Contact> findByClientLoan(ClientLoan client);

    @Query("""
      select new com.java.loan.dto.client.ContactDTO(
        c.id, c.contactDetails, c.contactType, c.mobileType, c.isPrimary
      )
      from Contact c
      where c.clientLoan.id = :clientId
      order by c.isPrimary desc, c.id asc
    """)
    List<ContactDTO> findAllDtoByClientId(Long clientId);
}
