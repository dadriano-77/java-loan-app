package com.java.loan.model.client;

import com.java.loan.model.client.enums.ClientContactType;
import com.java.loan.model.client.enums.ClientMobileType;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serial;
import java.io.Serializable;
import java.time.ZonedDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "client_contacts")
@Getter
@Setter
public class Contact implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "contact_details", nullable = false)
    private String contactDetails;

    @Enumerated(EnumType.STRING)
    @Column(name = "contact_type", nullable = false)
    private ClientContactType contactType;

    @Column(name = "mobile_type")
    private ClientMobileType mobileType;

    @Column(name = "is_primary", nullable = false)
    private boolean isPrimary;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "client_loan_id", referencedColumnName = "id", nullable = false)
    private ClientLoan clientLoan;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private ZonedDateTime updatedAt;
}
