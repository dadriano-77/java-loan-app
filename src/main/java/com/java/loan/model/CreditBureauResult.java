package com.java.loan.model;

import com.java.loan.model.enums.CreditBureauType;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "credit_bureau_results")
@Getter
@Setter
public class CreditBureauResult implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many credit bureau results per Loan
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_id", nullable = false)
    private Loan loan;

    @Enumerated(EnumType.STRING)
    @Column(name = "bureau_type", nullable = false, length = 20)
    private CreditBureauType bureauType; // Enum: CMAP, CIC, NFIS, etc.

    @Column(name = "file_url", nullable = false, length = 255)
    private String fileUrl; // S3 or storage location

    @Column(name = "result_date")
    private LocalDate resultDate;

}
