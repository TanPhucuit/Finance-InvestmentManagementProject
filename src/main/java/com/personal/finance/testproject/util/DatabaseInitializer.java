package com.personal.finance.testproject.util;

import java.sql.*;

/**
 * Utility class để khởi tạo các database views cần thiết cho biểu đồ
 */
public class DatabaseInitializer {
    
    /**
     * Tạo các database views cần thiết cho biểu đồ
     */
    public static void createChartViews() {
        try (Connection connection = DatabaseConnection.getConnection()) {
            createAccountBalanceView(connection);
            System.out.println("✅ Đã tạo thành công các database views cho biểu đồ");
        } catch (SQLException e) {
            System.err.println("❌ Lỗi khi tạo database views: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Tạo view ACCOUNT_BALANCE để tính toán tổng tài sản đầu tư & tích trữ
     */
    private static void createAccountBalanceView(Connection connection) throws SQLException {
        String createViewSQL = """
            CREATE OR REPLACE VIEW ACCOUNT_BALANCE AS
            SELECT 
                UserID,
                TO_CHAR(trans_date, 'MM') as ab_month,
                SUM(CASE 
                    WHEN TypeID IN ('InSt_Buy', 'Saving_deposit', 'Investment_deposit') 
                    THEN trans_amount 
                    WHEN TypeID IN ('InSt_Sell', 'Saving_withdraw', 'Investment_withdraw') 
                    THEN -trans_amount 
                    ELSE 0 
                END) as total_invest_property
            FROM TRANSACTION 
            WHERE TypeID IN ('InSt_Buy', 'InSt_Sell', 'Saving_deposit', 'Saving_withdraw', 'Investment_deposit', 'Investment_withdraw')
            GROUP BY UserID, TO_CHAR(trans_date, 'MM')
            ORDER BY UserID, TO_CHAR(trans_date, 'MM')
            """;
            
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createViewSQL);
            System.out.println("✅ Đã tạo view ACCOUNT_BALANCE");
        } catch (SQLException e) {
            // View có thể đã tồn tại, bỏ qua lỗi
            System.out.println("ℹ️ View ACCOUNT_BALANCE có thể đã tồn tại hoặc có lỗi: " + e.getMessage());
        }
    }
} 