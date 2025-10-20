package com.java.loan.controller;

import com.java.loan.dto.loan.CollateralReLoanDTO;
import com.java.loan.model.CollateralReLoan;
import com.java.loan.service.collateralreloan.CollateralReLoanService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping("/api/loans/collateral-re-loan/v1")
@RequiredArgsConstructor
@Slf4j
public class CollateralReLoanController {

    private final CollateralReLoanService collateralReLoanService;

    @PostMapping("/{loanId}")
    public ResponseEntity<CollateralReLoan> createCollateralReLoan(
            @PathVariable Long loanId,
            @RequestBody CollateralReLoan reLoan
    ) {
        log.info("Received request to save Collateral ReLoan for Loan ID: {}", loanId);
        CollateralReLoan saved = collateralReLoanService.saveCollateralReLoan(loanId, reLoan);
        log.info("Successfully saved Collateral ReLoan for Loan ID: {}", loanId);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{reLoanId}")
    public ResponseEntity<CollateralReLoanDTO> getCollateralReLoan(@PathVariable Long reLoanId) {
        log.info("Request to get Collateral ReLoan ID: {}", reLoanId);
        CollateralReLoanDTO reLoanDTO = collateralReLoanService.getCollateralReLoan(reLoanId);
        return ResponseEntity.ok(reLoanDTO);
    }

    @PutMapping("/{reLoanId}")
    public ResponseEntity<CollateralReLoanDTO> updateCollateralReLoan(
            @PathVariable Long reLoanId,
            @RequestBody CollateralReLoanDTO reLoanDTO
    ) {
        log.info("Request to update Collateral ReLoan ID: {}", reLoanId);
        CollateralReLoanDTO updated = collateralReLoanService.updateCollateralReLoanDetails(reLoanId, reLoanDTO);
        return ResponseEntity.ok(updated);
    }
}
