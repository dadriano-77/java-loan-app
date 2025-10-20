package com.java.loan.repository;

import com.java.loan.dto.loan.YearReviewRow;
import com.java.loan.model.Loan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    Integer countByStatus(String status);

    @Query("SELECT COUNT(l) FROM Loan l WHERE LOWER(l.status) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Integer countByStatusContaining(@Param("keyword") String keyword);

    @Query("""
        SELECT l
        FROM Loan l
        JOIN l.loanType lt
        LEFT JOIN l.loanApproval lca
        WHERE (
            :searchTerm IS NULL OR :searchTerm = '' OR
            CAST(l.id AS string) LIKE %:searchTerm% OR
            LOWER(COALESCE(l.branchManagerApproval, '')) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR
            LOWER(lt.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR
            LOWER(l.status) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR
            ( :clientIdsEmpty = false AND l.clientId IN :clientIds )
        )
        AND (
            :filterByStatus IS NULL OR :filterByStatus = '' OR
            LOWER(l.status) LIKE LOWER(CONCAT('%', :filterByStatus, '%'))
        )
        AND (
            :filterByLoanType IS NULL OR :filterByLoanType = '' OR
            LOWER(lt.name) = LOWER(:filterByLoanType)
        )
        AND (
            :filterByBranchManager IS NULL OR :filterByBranchManager = '' OR
            LOWER(l.branchManagerApproval) = LOWER(:filterByBranchManager)
        )
    """)
    Page<Loan> searchLoans(
            @Param("searchTerm") String searchTerm,
            @Param("filterByStatus") String filterByStatus,
            @Param("filterByLoanType") String filterByLoanType,
            @Param("filterByBranchManager") String filterByBranchManager,
            @Param("clientIds") List<String> clientIds,
            @Param("clientIdsEmpty") boolean clientIdsEmpty,
            Pageable pageable
    );


    @Query("""
        SELECT
            YEAR(l.loanManagerApprovalDate) AS year,
            MONTH(l.loanManagerApprovalDate) AS month,
            SUM(la.approvedLoanAmount) AS totalApprovedAmount
        FROM Loan l
        JOIN l.loanApproval la
        WHERE
            l.loanManagerApprovalDate IS NOT NULL AND
            l.loanManagerApprovalDate >= :startDate
        GROUP BY
            YEAR(l.loanManagerApprovalDate), MONTH(l.loanManagerApprovalDate)
        ORDER BY
            year, month
    """)
    List<YearReviewRow> getLoanReviewByDateRange(
            @Param("startDate") LocalDateTime startDate
    );

}
