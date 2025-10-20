package com.java.loan.controller;

import com.java.loan.model.LoanType;
import com.java.loan.service.loantype.LoanTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/v1/loan-type")
@RequiredArgsConstructor
public class LoanTypeController {

    private final LoanTypeService loanTypeService;


    @PostMapping("/create")
    public ResponseEntity<LoanType> createLoanType(@RequestBody LoanType loanType) {
        return ResponseEntity.ok(loanTypeService.createLoanType(loanType));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<LoanType> updateLoanType(@RequestBody LoanType loanType, @PathVariable Long id) {
        return ResponseEntity.ok(loanTypeService.updateLoanType(loanType, id));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<LoanType> getLoanTypeById(@PathVariable Long id) {
        return ResponseEntity.ok(loanTypeService.getLoanTypeById(id));
    }

    @GetMapping("/get/all")
    public ResponseEntity<List<LoanType>> getAllLoanTypes() {
        return ResponseEntity.ok(loanTypeService.getAllLoanTypes());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteLoanType(@PathVariable Long id) {
        loanTypeService.deleteLoanType(id);
        return ResponseEntity.noContent().build();
    }
}
