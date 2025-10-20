package com.java.loan.repository;

import com.java.loan.model.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AttachmentRepository extends JpaRepository<Attachment, Long> {
    List<Attachment> findByLoanId(Long loanId);
    Optional<Attachment> findByIdAndLoanId(Long id, Long loanId);
    long countByLoanIdAndItemCodeAndIsDeletedFalse(Long loanId, String itemCode);
    long countByLoanIdAndGroupCodeAndIsDeletedFalse(Long loanId, String groupCode);

}

