package com.mlms.controller;

import com.mlms.model.Loan;
import com.mlms.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;

    @PostMapping("/apply")
    public ResponseEntity<Loan> applyForLoan(@RequestBody Loan loan) {
        Loan createdLoan = loanService.applyForLoan(loan);
        return ResponseEntity.ok(createdLoan);
    }

    @GetMapping("/{custId}")
    public ResponseEntity<List<Loan>> getLoansByCustomerId(@PathVariable Long custId) {
        List<Loan> loans = loanService.getLoansByCustomerId(custId);
        return ResponseEntity.ok(loans);
    }

    @PutMapping("/approve/{loanId}")
    public ResponseEntity<Loan> approveLoan(@PathVariable Long loanId) {
        Loan approvedLoan = loanService.approveLoan(loanId);
        return ResponseEntity.ok(approvedLoan);
    }

    @GetMapping("/status/{loanId}")
    public ResponseEntity<Loan> checkLoanStatus(@PathVariable Long loanId) {
        Loan loan = loanService.getLoanById(loanId);
        return ResponseEntity.ok(loan);
    }
}