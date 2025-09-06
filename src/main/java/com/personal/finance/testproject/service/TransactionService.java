package com.personal.finance.testproject.service;

import com.personal.finance.testproject.dao.TransactionDAO;
import com.personal.finance.testproject.dao.impl.TransactionDAOImpl;
import com.personal.finance.testproject.model.Transaction;
import com.personal.finance.testproject.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.math.BigDecimal;
import java.util.Date;

public class TransactionService {
    private final TransactionDAO transactionDAO;
    private final Connection connection;

    public TransactionService() throws SQLException {
        this.connection = DatabaseConnection.getConnection();
        this.transactionDAO = new TransactionDAOImpl(connection);
    }

    public void addBuyTransaction(int userId, String instId, BigDecimal amount, Date transDate, int incomeId) {
        try {
            transactionDAO.insertBuyTransaction(userId, instId, amount, transDate, incomeId);
        } catch (Exception e) {
            Throwable cause = e.getCause();
            String msg = e.getMessage();
            if (cause != null && cause.getMessage() != null) msg += ": " + cause.getMessage();
            throw new RuntimeException("Lỗi khi thêm giao dịch mua: " + msg, e);
        }
    }

    public void addSellTransaction(int userId, String instId, BigDecimal amount, Date transDate) {
        try {
            transactionDAO.insertSellTransaction(userId, instId, amount, transDate);
        } catch (Exception e) {
            Throwable cause = e.getCause();
            String msg = e.getMessage();
            if (cause != null && cause.getMessage() != null) msg += ": " + cause.getMessage();
            throw new RuntimeException("Lỗi khi thêm giao dịch bán: " + msg, e);
        }
    }

    public List<Transaction> getTransactionsByUserId(int userId) {
        return transactionDAO.findByUserId(userId);
    }

    public List<Transaction> getTransactionsByUserIdAndType(int userId, String type) {
        return transactionDAO.findByUserIdAndType(userId, type);
    }

    public List<Transaction> getTransactionsByDateRange(int userId, Date startDate, Date endDate) {
        return transactionDAO.findByUserIdAndDateRange(userId, startDate, endDate);
    }

    public BigDecimal getTotalBuyAmountByMonth(int userId, int month) {
        return transactionDAO.getTotalBuyAmountByMonth(userId, month);
    }

    public BigDecimal getTotalSellAmountByMonth(int userId, int month) {
        return transactionDAO.getTotalSellAmountByMonth(userId, month);
    }

    public BigDecimal getTotalProfitByMonth(int userId, int month) {
        return transactionDAO.getTotalProfitByMonth(userId, month);
    }

    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi đóng kết nối: " + e.getMessage(), e);
        }
    }
} 