package com.personal.finance.testproject.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DashboardService {
    private final Connection connection;

    public DashboardService(Connection connection) {
        this.connection = connection;
    }

    public Map<String, Double> getFinancialSummary(int userId) throws Exception {
        Map<String, Double> summary = new HashMap<>();
        
        // Get total income
        String incomeQuery = "SELECT COALESCE(SUM(income_amount), 0) as total FROM INCOME WHERE UserID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(incomeQuery)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                summary.put("totalIncome", rs.getDouble("total"));
            }
        }

        // Get total expenses
        String expenseQuery = "SELECT COALESCE(SUM(trans_amount), 0) as total FROM TRANSACTION WHERE UserID = ? AND TypeID LIKE 'SP_%'";
        try (PreparedStatement stmt = connection.prepareStatement(expenseQuery)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                summary.put("totalExpenses", rs.getDouble("total"));
            }
        }

        // Get total savings
        String savingsQuery = "SELECT COALESCE(SUM(save_amount), 0) as total FROM SAVING WHERE UserID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(savingsQuery)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                summary.put("totalSavings", rs.getDouble("total"));
            }
        }

        // Get total investments
        String investmentQuery = "SELECT COALESCE(SUM(num_unit * buy_price), 0) as total FROM INVEST_STORAGE WHERE UserID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(investmentQuery)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                summary.put("totalInvestments", rs.getDouble("total"));
            }
        }

        return summary;
    }

    public List<Map<String, Object>> getRecentTransactions(int userId) throws Exception {
        List<Map<String, Object>> transactions = new ArrayList<>();
        
        String query = "SELECT t.TransID, t.trans_amount, t.trans_date, ty.type_description, t.TypeID " +
                      "FROM TRANSACTION t " +
                      "LEFT JOIN TYPE ty ON t.TypeID = ty.TypeID AND t.UserID = ty.UserID " +
                      "WHERE t.UserID = ? " +
                      "ORDER BY t.trans_date DESC FETCH FIRST 10 ROWS ONLY";

        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Map<String, Object> transaction = new HashMap<>();
                transaction.put("TransID", rs.getInt("TransID"));
                transaction.put("amount", rs.getDouble("trans_amount"));
                transaction.put("transaction_date", rs.getDate("trans_date"));
                transaction.put("type_description", rs.getString("type_description"));
                transaction.put("TypeID", rs.getString("TypeID"));
                transactions.add(transaction);
            }
        }

        return transactions;
    }
} 