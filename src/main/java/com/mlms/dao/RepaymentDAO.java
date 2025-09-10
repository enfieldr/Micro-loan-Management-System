package com.mlms.dao;

import com.mlms.model.Repayment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepaymentDAO {
    private Connection connection;

    public RepaymentDAO(Connection connection) {
        this.connection = connection;
    }

    public void createRepayment(Repayment repayment) throws SQLException {
        String sql = "INSERT INTO REPAYMENT (loan_id, due_date, paid_date, amount_due, amount_paid, penalty) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, repayment.getLoanId());
            pstmt.setDate(2, repayment.getDueDate());
            pstmt.setDate(3, repayment.getPaidDate());
            pstmt.setDouble(4, repayment.getAmountDue());
            pstmt.setDouble(5, repayment.getAmountPaid());
            pstmt.setDouble(6, repayment.getPenalty());
            pstmt.executeUpdate();
        }
    }

    public Repayment getRepayment(int repayId) throws SQLException {
        String sql = "SELECT * FROM REPAYMENT WHERE repay_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, repayId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Repayment(
                    rs.getInt("repay_id"),
                    rs.getInt("loan_id"),
                    rs.getDate("due_date"),
                    rs.getDate("paid_date"),
                    rs.getDouble("amount_due"),
                    rs.getDouble("amount_paid"),
                    rs.getDouble("penalty")
                );
            }
        }
        return null;
    }

    public List<Repayment> getAllRepayments() throws SQLException {
        List<Repayment> repayments = new ArrayList<>();
        String sql = "SELECT * FROM REPAYMENT";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                repayments.add(new Repayment(
                    rs.getInt("repay_id"),
                    rs.getInt("loan_id"),
                    rs.getDate("due_date"),
                    rs.getDate("paid_date"),
                    rs.getDouble("amount_due"),
                    rs.getDouble("amount_paid"),
                    rs.getDouble("penalty")
                ));
            }
        }
        return repayments;
    }

    public void updateRepayment(Repayment repayment) throws SQLException {
        String sql = "UPDATE REPAYMENT SET loan_id = ?, due_date = ?, paid_date = ?, amount_due = ?, amount_paid = ?, penalty = ? WHERE repay_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, repayment.getLoanId());
            pstmt.setDate(2, repayment.getDueDate());
            pstmt.setDate(3, repayment.getPaidDate());
            pstmt.setDouble(4, repayment.getAmountDue());
            pstmt.setDouble(5, repayment.getAmountPaid());
            pstmt.setDouble(6, repayment.getPenalty());
            pstmt.setInt(7, repayment.getRepayId());
            pstmt.executeUpdate();
        }
    }

    public void deleteRepayment(int repayId) throws SQLException {
        String sql = "DELETE FROM REPAYMENT WHERE repay_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, repayId);
            pstmt.executeUpdate();
        }
    }
}