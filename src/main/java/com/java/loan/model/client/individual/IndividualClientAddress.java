package com.java.loan.model.client.individual;

import com.java.loan.model.client.BaseAddress;
import com.java.loan.model.client.ClientLoan;
import com.java.loan.model.client.enums.individual.IndividualClientAddressType;
import com.java.loan.model.client.enums.individual.IndividualClientOwnership;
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
@Table(name = "ind_address")
@Getter
@Setter
public class IndividualClientAddress extends BaseAddress implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "address_type")
    private IndividualClientAddressType addressType;

    @Column(name = "length_of_stay")
    private String lengthOfStay;

    @Enumerated(EnumType.STRING)
    @Column(name = "ownership")
    private IndividualClientOwnership ownership;

    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "client_loan_id", referencedColumnName = "id", nullable = false)
    private ClientLoan clientLoan;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private ZonedDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private ZonedDateTime updatedAt;
}
