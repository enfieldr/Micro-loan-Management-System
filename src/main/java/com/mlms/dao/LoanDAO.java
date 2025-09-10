package com.mlms.dao;

import com.mlms.model.Loan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanDAO {
    private Connection connection;

    public LoanDAO(Connection connection) {
        this.connection = connection;
    }

    public void createLoan(Loan loan) throws SQLException {
        String sql = "INSERT INTO LOAN (cust_id, amount, interest_rate, term_months, status, start_date, end_date) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, loan.getCustId());
            pstmt.setDouble(2, loan.getAmount());
            pstmt.setDouble(3, loan.getInterestRate());
            pstmt.setInt(4, loan.getTermMonths());
            pstmt.setString(5, loan.getStatus());
            pstmt.setDate(6, Date.valueOf(loan.getStartDate()));
            pstmt.setDate(7, Date.valueOf(loan.getEndDate()));
            pstmt.executeUpdate();
        }
    }

    public Loan getLoan(int loanId) throws SQLException {
        String sql = "SELECT * FROM LOAN WHERE loan_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, loanId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Loan(
                    rs.getInt("loan_id"),
                    rs.getInt("cust_id"),
                    rs.getDouble("amount"),
                    rs.getDouble("interest_rate"),
                    rs.getInt("term_months"),
                    rs.getString("status"),
                    rs.getDate("start_date").toLocalDate(),
                    rs.getDate("end_date").toLocalDate()
                );
            }
        }
        return null;
    }

    public List<Loan> getAllLoans() throws SQLException {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT * FROM LOAN";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                loans.add(new Loan(
                    rs.getInt("loan_id"),
                    rs.getInt("cust_id"),
                    rs.getDouble("amount"),
                    rs.getDouble("interest_rate"),
                    rs.getInt("term_months"),
                    rs.getString("status"),
                    rs.getDate("start_date").toLocalDate(),
                    rs.getDate("end_date").toLocalDate()
                ));
            }
        }
        return loans;
    }

    public void updateLoan(Loan loan) throws SQLException {
        String sql = "UPDATE LOAN SET cust_id = ?, amount = ?, interest_rate = ?, term_months = ?, status = ?, start_date = ?, end_date = ? WHERE loan_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, loan.getCustId());
            pstmt.setDouble(2, loan.getAmount());
            pstmt.setDouble(3, loan.getInterestRate());
            pstmt.setInt(4, loan.getTermMonths());
            pstmt.setString(5, loan.getStatus());
            pstmt.setDate(6, Date.valueOf(loan.getStartDate()));
            pstmt.setDate(7, Date.valueOf(loan.getEndDate()));
            pstmt.setInt(8, loan.getLoanId());
            pstmt.executeUpdate();
        }
    }

    public void deleteLoan(int loanId) throws SQLException {
        String sql = "DELETE FROM LOAN WHERE loan_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, loanId);
            pstmt.executeUpdate();
        }
    }
}