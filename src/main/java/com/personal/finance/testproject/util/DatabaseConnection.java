package com.personal.finance.testproject.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Biến connection name chỉ để hiển thị hoặc quản lý trong ứng dụng
    private static final String CONNECTION_NAME = "ORACLEQLTC";

    // Thông tin kết nối Oracle
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/ORCL21PDB1"; // service name: orcl21
    private static final String USER = "TPUIT2";
    private static final String PASSWORD = "54321";

    private DatabaseConnection() {
        // Private constructor to prevent instantiation
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Oracle JDBC Driver not found", e);
        }
    }

    // Hàm lấy connection name (nếu cần hiển thị hoặc log)
    public static String getConnectionName() {
        return CONNECTION_NAME;
    }
}