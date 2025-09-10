package com.mlms.service;

import com.mlms.dao.RepaymentDAO;
import com.mlms.model.Repayment;

import java.util.List;

public class RepaymentService {
    private final RepaymentDAO repaymentDAO;

    public RepaymentService() {
        this.repaymentDAO = new RepaymentDAO();
    }

    public void addRepayment(Repayment repayment) {
        repaymentDAO.createRepayment(repayment);
    }

    public List<Repayment> getRepaymentsByLoanId(int loanId) {
        return repaymentDAO.getRepaymentsByLoanId(loanId);
    }

    public void updateRepayment(Repayment repayment) {
        repaymentDAO.updateRepayment(repayment);
    }

    public void calculatePenalty(Repayment repayment) {
        // Implement penalty calculation logic here
        // Example: if payment is late, apply a penalty
    }
}