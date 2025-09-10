package com.mlms.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mlms.model.Loan;
import com.mlms.model.Repayment;
import com.mlms.util.DBUtil;

public class ReportUtil {

    public static List<Loan> getLoansByStatus(String status) {
        List<Loan> loans = new ArrayList<>();
        String query = "SELECT * FROM LOAN WHERE status = ?";
        
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
             
            preparedStatement.setString(1, status);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            while (resultSet.next()) {
                Loan loan = new Loan();
                loan.setLoanId(resultSet.getInt("loan_id"));
                loan.setCustId(resultSet.getInt("cust_id"));
                loan.setAmount(resultSet.getDouble("amount"));
                loan.setInterestRate(resultSet.getDouble("interest_rate"));
                loan.setTermMonths(resultSet.getInt("term_months"));
                loan.setStatus(resultSet.getString("status"));
                loan.setStartDate(resultSet.getDate("start_date"));
                loan.setEndDate(resultSet.getDate("end_date"));
                loans.add(loan);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return loans;
    }

    public static List<Repayment> getRepaymentsByLoanId(int loanId) {
        List<Repayment> repayments = new ArrayList<>();
        String query = "SELECT * FROM REPAYMENT WHERE loan_id = ?";
        
        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
             
            preparedStatement.setInt(1, loanId);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            while (resultSet.next()) {
                Repayment repayment = new Repayment();
                repayment.setRepayId(resultSet.getInt("repay_id"));
                repayment.setLoanId(resultSet.getInt("loan_id"));
                repayment.setDueDate(resultSet.getDate("due_date"));
                repayment.setPaidDate(resultSet.getDate("paid_date"));
                repayment.setAmountDue(resultSet.getDouble("amount_due"));
                repayment.setAmountPaid(resultSet.getDouble("amount_paid"));
                repayment.setPenalty(resultSet.getDouble("penalty"));
                repayments.add(repayment);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return repayments;
    }
}