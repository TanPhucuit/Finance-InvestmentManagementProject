package com.personal.finance.testproject.test;

import com.personal.finance.testproject.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseTest {
    public static void main(String[] args) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            System.out.println("Kết nối database thành công!");
            
            // Test truy vấn INCOME
            System.out.println("\n=== Test truy vấn INCOME ===");
            String sql = "SELECT IncomeID, income_name, ic_month, remain_income FROM INCOME WHERE UserID = 1";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println("IncomeID: " + rs.getInt("IncomeID") + 
                                 ", Name: " + rs.getString("income_name") + 
                                 ", Month: " + rs.getString("ic_month") + 
                                 ", Remain: " + rs.getBigDecimal("remain_income"));
            }
            
            // Test truy vấn SAVING
            System.out.println("\n=== Test truy vấn SAVING ===");
            sql = "SELECT SaveID, save_name, remain_save FROM SAVING WHERE UserID = 1";
            stmt = connection.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println("SaveID: " + rs.getInt("SaveID") + 
                                 ", Name: " + rs.getString("save_name") + 
                                 ", Remain: " + rs.getBigDecimal("remain_save"));
            }
            
            // Test truy vấn TYPE
            System.out.println("\n=== Test truy vấn TYPE ===");
            sql = "SELECT TypeID, type_description FROM TYPE WHERE UserID = 1";
            stmt = connection.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println("TypeID: " + rs.getString("TypeID") + 
                                 ", Description: " + rs.getString("type_description"));
            }
            
            connection.close();
            System.out.println("\nTest hoàn thành!");
            
        } catch (SQLException e) {
            System.err.println("Lỗi database: " + e.getMessage());
            e.printStackTrace();
        }
    }
} 