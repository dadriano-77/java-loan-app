package com.java.loan.controller;

import com.java.loan.dto.loan.CollateralClearanceDTO;
import com.java.loan.service.collateralclearance.CollateralClearanceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/loans/collateral-clearances/v1")
@RequiredArgsConstructor
@Slf4j
public class CollateralClearanceController {

    private final CollateralClearanceService service;

    @PostMapping("{loanId}")
    public ResponseEntity<CollateralClearanceDTO> saveClearance(
            @PathVariable Long loanId,
            @RequestBody CollateralClearanceDTO clearance) {
        log.info("Received request to save CollateralClearance for Loan ID: {}", loanId);
        CollateralClearanceDTO saved = service.saveClearance(loanId, clearance);
        log.info("Successfully saved CollateralClearance with ID: {} for Loan ID: {}", saved.getId(), loanId);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("{loanId}")
    public ResponseEntity<List<CollateralClearanceDTO>> getClearances(@PathVariable Long loanId) {
        log.info("Received request to get all CollateralClearances for Loan ID: {}", loanId);
        List<CollateralClearanceDTO> list = service.getClearancesByLoanId(loanId);
        log.info("Returning {} CollateralClearance(s) for Loan ID: {}", list.size(), loanId);
        return ResponseEntity.ok(list);
    }

    @GetMapping
    public ResponseEntity<List<CollateralClearanceDTO>> getAllClearances() {
        log.info("Received request to get all CollateralClearances (system-wide)");
        List<CollateralClearanceDTO> list = service.getAllClearances();
        log.info("Returning {} CollateralClearance(s) in total", list.size());
        return ResponseEntity.ok(list);
    }
}
