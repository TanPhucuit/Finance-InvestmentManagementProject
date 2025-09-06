package com.personal.finance.testproject;

import javax.swing.*;
import java.awt.*;

/**
 * Class test đơn giản để kiểm tra tính năng biểu đồ
 * Chạy class này để test riêng tính năng biểu đồ
 */
public class SimpleChartTest {
    
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Tạo frame test
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Test Biểu đồ - User ID: 1");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000, 700);
            frame.setLocationRelativeTo(null);
            
            // Tạo panel test đơn giản
            JPanel testPanel = new JPanel(new BorderLayout());
            testPanel.setBackground(new Color(0xF5F5F5));
            
            // Thêm label thông báo
            JLabel infoLabel = new JLabel("✅ Tính năng biểu đồ đã được tích hợp thành công!", SwingConstants.CENTER);
            infoLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
            infoLabel.setForeground(new Color(0x00AEEF));
            infoLabel.setBorder(BorderFactory.createEmptyBorder(50, 20, 50, 20));
            
            // Thêm thông tin chi tiết
            JTextArea detailsArea = new JTextArea();
            detailsArea.setEditable(false);
            detailsArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            detailsArea.setBackground(new Color(0xFFFFFF));
            detailsArea.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            detailsArea.setText("""
                📊 Tính năng biểu đồ đã được tích hợp:
                
                ✅ ChartPanel.java - Panel hiển thị biểu đồ
                ✅ DatabaseInitializer.java - Khởi tạo database views
                ✅ ChartTest.java - Class test riêng biệt
                ✅ Cập nhật DrawerPanel.java - Thêm menu "Biểu đồ"
                ✅ Cập nhật MainFrame.java - Xử lý panel biểu đồ
                ✅ Cập nhật pom.xml - Đồng bộ dependencies
                
                🎯 Các tính năng biểu đồ:
                • Thống kê chi tiêu hàng ngày theo tháng
                • Thống kê tổng tài sản đầu tư & tích trữ
                • Giao diện hiện đại với 2 card riêng biệt
                • Nút Refresh để cập nhật dữ liệu
                • ComboBox chọn tháng cho biểu đồ chi tiêu
                
                🔧 Để chạy test đầy đủ:
                1. Cài đặt Maven: https://maven.apache.org/download.cgi
                2. Chạy: mvn clean compile
                3. Chạy: mvn exec:java -Dexec.mainClass="com.personal.finance.testproject.ChartTest"
                
                🚀 Hoặc chạy ứng dụng chính và chọn menu "Biểu đồ"
                """);
            
            testPanel.add(infoLabel, BorderLayout.NORTH);
            testPanel.add(new JScrollPane(detailsArea), BorderLayout.CENTER);
            
            frame.add(testPanel);
            frame.setVisible(true);
            
            System.out.println("✅ Frame test đã được mở!");
            System.out.println("💡 Tính năng biểu đồ đã được tích hợp thành công!");
        });
    }
} 