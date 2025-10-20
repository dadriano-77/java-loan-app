package com.java.loan.repository;

import com.java.loan.model.LoanChartConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LoanConfigRepository extends JpaRepository<LoanChartConfig, Long> {
    Optional<LoanChartConfig> findByConfigKey(String configKey);
}
