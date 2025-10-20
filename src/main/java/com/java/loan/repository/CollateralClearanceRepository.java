package com.java.loan.repository;

import com.java.loan.model.CollateralClearance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CollateralClearanceRepository extends JpaRepository<CollateralClearance, Long> {

    @Query("SELECT c FROM CollateralClearance c LEFT JOIN FETCH c.documents WHERE c.loan.id = :loanId")
    List<CollateralClearance> findByLoanId(@Param("loanId") Long loanId);

}
