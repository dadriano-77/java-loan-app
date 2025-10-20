package com.java.loan.controller;

import com.java.loan.dto.loan.request.LoanDetailsViewDTO;
import com.java.loan.service.loanclientdetails.LoanClientDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loans/details/v1")
@RequiredArgsConstructor
public class LoanClientDetailsController {

    private final LoanClientDetailsService loanClientDetailsService;

    @GetMapping("/{loanId}")
    public ResponseEntity<LoanDetailsViewDTO> getDetails(@PathVariable Long loanId) {
        return ResponseEntity.ok(loanClientDetailsService.getLoanDetails(loanId));
    }
}
