package com.java.loan.controller;

import com.java.loan.dto.client.request.NewClientLoanRequestDTO;
import com.java.loan.dto.loan.DecoupledLoanTableDTO;
import com.java.loan.dto.loan.LoanSummaryDTO;
import com.java.loan.dto.loan.YearReviewDTO;
import com.java.loan.dto.loan.enums.SortDirection;
import com.java.loan.dto.loan.enums.SortField;
import com.java.loan.dto.loan.request.LoanTableRequest;
import com.java.loan.model.Loan;
import com.java.loan.service.loan.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/v1/loan")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping("/create")
    public ResponseEntity<Loan> createLoan(@RequestBody Loan loan) {
        return ResponseEntity.ok(loanService.createLoan(loan));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Loan> updateLoan(@PathVariable Long id, @RequestBody Loan loan) {
        return ResponseEntity.ok(loanService.updateLoan(id, loan));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Loan> getLoanById(@PathVariable Long id) {
        return ResponseEntity.ok(loanService.getLoanById(id));
    }

    @PostMapping("/save-as-draft")
    public ResponseEntity<Loan> saveAsDraft(@RequestBody Loan loan){
        return ResponseEntity.ok(loanService.saveAsDraft(loan));
    }

    @GetMapping("/loans")
    public ResponseEntity<Page<DecoupledLoanTableDTO>> getAllLoans(
            Pageable pageable,
            @RequestParam(value = "search", required = false) String search,
            @RequestParam(value = "filterByStatus", required = false) String filterByStatus,
            @RequestParam(value = "filterByLoanType", required = false) String filterByLoanType,
            @RequestParam(value = "filterByBranchManager",required = false) String filterByBranchManager,
            @RequestParam(value = "sortedField", required = false) SortField sortField,
            @RequestParam(value = "sortDirection",required = false) SortDirection sortDirection) {
        return ResponseEntity.ok(loanService.getAllLoans(LoanTableRequest.builder()
                .pageable(pageable)
                .searchTerm(search)
                .filterByStatus(filterByStatus)
                .filterByLoanType(filterByLoanType)
                .filterByBranchManager(filterByBranchManager)
                .sortField(sortField)
                .sortBy(sortDirection)
                .build()
                ));
    }

    @GetMapping("/summary")
    public ResponseEntity<LoanSummaryDTO> getLoanSummary() {
        return ResponseEntity.ok(loanService.getLoanSummary());
    }

    @GetMapping("/year-review")
    public ResponseEntity<List<YearReviewDTO>> getLoansYearReview() {
        return ResponseEntity.ok(loanService.getYearReview());
    }
    @GetMapping("/year-review/increment")
    public ResponseEntity<Integer> getYearReviewIncrement() {
        return ResponseEntity.ok(loanService.getChartIncrement());
    }
    @PutMapping("/year-review/increment/{increment}")
    public ResponseEntity<Void> updateYearReviewIncrement(@PathVariable Integer increment) {
        loanService.updateChartIncrement(increment);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/loan-form/submit")
    public ResponseEntity<Loan> submitLoan(@RequestBody Loan loan) {
        return ResponseEntity.ok(loanService.submitLoan(loan));
    }

    @PostMapping("/client-loan-form/submit")
    public ResponseEntity<Loan> submitClientLoan(@RequestBody NewClientLoanRequestDTO requestDTO) {
        return ResponseEntity.ok(loanService.submitLoanWithNewClient(requestDTO.getClientId(), requestDTO));
    }
}
