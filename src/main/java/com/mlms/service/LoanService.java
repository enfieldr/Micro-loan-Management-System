package com.mlms.service;

import com.mlms.dao.LoanDAO;
import com.mlms.model.Loan;
import com.mlms.model.Customer;
import java.util.List;

public class LoanService {
    private LoanDAO loanDAO;

    public LoanService() {
        this.loanDAO = new LoanDAO();
    }

    public Loan applyForLoan(Customer customer, double amount, double interestRate, int termMonths) {
        Loan loan = new Loan();
        loan.setCustId(customer.getCustId());
        loan.setAmount(amount);
        loan.setInterestRate(interestRate);
        loan.setTermMonths(termMonths);
        loan.setStatus("PENDING");
        loanDAO.createLoan(loan);
        return loan;
    }

    public Loan approveLoan(int loanId) {
        Loan loan = loanDAO.getLoanById(loanId);
        if (loan != null && "PENDING".equals(loan.getStatus())) {
            loan.setStatus("APPROVED");
            loanDAO.updateLoan(loan);
        }
        return loan;
    }

    public List<Loan> getLoansByCustomerId(int customerId) {
        return loanDAO.getLoansByCustomerId(customerId);
    }

    public void generateRepaymentSchedule(Loan loan) {
        // Logic to generate repayment schedule based on loan details
    }
}