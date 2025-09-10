package com.mlms.controller;

import com.mlms.model.Repayment;
import com.mlms.service.RepaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/repayments")
public class RepaymentController {

    @Autowired
    private RepaymentService repaymentService;

    @PostMapping
    public ResponseEntity<Repayment> makeRepayment(@RequestBody Repayment repayment) {
        Repayment createdRepayment = repaymentService.makeRepayment(repayment);
        return ResponseEntity.ok(createdRepayment);
    }

    @GetMapping("/{loanId}")
    public ResponseEntity<List<Repayment>> getRepaymentSchedule(@PathVariable Long loanId) {
        List<Repayment> repayments = repaymentService.getRepaymentSchedule(loanId);
        return ResponseEntity.ok(repayments);
    }

    @PutMapping("/{repayId}")
    public ResponseEntity<Repayment> updateRepayment(@PathVariable Long repayId, @RequestBody Repayment repayment) {
        Repayment updatedRepayment = repaymentService.updateRepayment(repayId, repayment);
        return ResponseEntity.ok(updatedRepayment);
    }
}