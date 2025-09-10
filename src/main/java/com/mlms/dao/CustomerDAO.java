package com.mlms.dao;

import com.mlms.model.Customer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {
    private Connection connection;

    public CustomerDAO(Connection connection) {
        this.connection = connection;
    }

    public void createCustomer(Customer customer) throws SQLException {
        String sql = "INSERT INTO CUSTOMER (name, email, phone, income, credit_score) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setString(3, customer.getPhone());
            pstmt.setDouble(4, customer.getIncome());
            pstmt.setInt(5, customer.getCreditScore());
            pstmt.executeUpdate();
        }
    }

    public Customer readCustomer(int custId) throws SQLException {
        String sql = "SELECT * FROM CUSTOMER WHERE cust_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, custId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Customer(
                    rs.getInt("cust_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getDouble("income"),
                    rs.getInt("credit_score")
                );
            }
        }
        return null;
    }

    public List<Customer> readAllCustomers() throws SQLException {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM CUSTOMER";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                customers.add(new Customer(
                    rs.getInt("cust_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getDouble("income"),
                    rs.getInt("credit_score")
                ));
            }
        }
        return customers;
    }

    public void updateCustomer(Customer customer) throws SQLException {
        String sql = "UPDATE CUSTOMER SET name = ?, email = ?, phone = ?, income = ?, credit_score = ? WHERE cust_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setString(3, customer.getPhone());
            pstmt.setDouble(4, customer.getIncome());
            pstmt.setInt(5, customer.getCreditScore());
            pstmt.setInt(6, customer.getCustId());
            pstmt.executeUpdate();
        }
    }

    public void deleteCustomer(int custId) throws SQLException {
        String sql = "DELETE FROM CUSTOMER WHERE cust_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, custId);
            pstmt.executeUpdate();
        }
    }
}