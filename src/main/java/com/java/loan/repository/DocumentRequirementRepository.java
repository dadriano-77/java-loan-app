package com.java.loan.repository;

import com.java.loan.model.DocumentRequirement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRequirementRepository extends JpaRepository<DocumentRequirement, Long> {
}
