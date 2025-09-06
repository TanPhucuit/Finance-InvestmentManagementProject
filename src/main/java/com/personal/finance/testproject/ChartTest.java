package com.personal.finance.testproject;

import com.personal.finance.testproject.ui.ChartPanel;
import com.personal.finance.testproject.util.DatabaseInitializer;
import javax.swing.*;
import java.awt.*;

/**
 * Class test để kiểm tra tính năng biểu đồ
 * Chạy class này để test riêng tính năng biểu đồ
 */
public class ChartTest {
    
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Khởi tạo database views
        System.out.println("🚀 Đang khởi tạo database views...");
        DatabaseInitializer.createChartViews();
        
        // Tạo frame test
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Test Biểu đồ - User ID: 1");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000, 700);
            frame.setLocationRelativeTo(null);
            
            // Tạo ChartPanel với UserID = 1 (thay đổi theo dữ liệu thực tế)
            ChartPanel chartPanel = new ChartPanel(1);
            
            frame.add(chartPanel);
            frame.setVisible(true);
            
            System.out.println("✅ Frame test đã được mở!");
            System.out.println("💡 Hướng dẫn:");
            System.out.println("   - Chuyển đổi giữa 2 tab để xem các loại biểu đồ");
            System.out.println("   - Nhấn Refresh để cập nhật dữ liệu");
            System.out.println("   - Đổi tháng trong tab chi tiêu để xem dữ liệu khác");
        });
    }
} 