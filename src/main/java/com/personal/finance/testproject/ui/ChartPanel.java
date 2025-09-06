package com.personal.finance.testproject.ui;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.*;

public class ChartPanel extends JPanel {
    private final int userId;
    private Connection connection;
    private JComboBox<String> monthComboBox;
    private JButton refreshInvestBtn, refreshSpendingBtn;
    private JPanel card1, card2;
    private org.jfree.chart.ChartPanel spendingChartPanel, investChartPanel;
    private JLabel spendingTitle, investTitle;
    private static final Color CARD_BG = Color.WHITE;
    private static final Color ACCENT = new Color(0x2196F3);
    private static final Color MAIN_BG = new Color(0xF5F5F5);
    private static final Color TITLE_COLOR = new Color(0x00AEEF);

    public ChartPanel(int userId) {
        this.userId = userId;
        try {
            this.connection = com.personal.finance.testproject.util.DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Không thể kết nối database: " + e.getMessage(),
                "Lỗi kết nối",
                JOptionPane.ERROR_MESSAGE);
        }
        setLayout(new GridBagLayout());
        setBackground(MAIN_BG);
        initCards();
        loadSpendingChart();
        loadInvestChart();
    }

    private void initCards() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 0.5;

        // Card 1: Thống kê chi tiêu hàng ngày
        card1 = new JPanel(new BorderLayout());
        card1.setBackground(CARD_BG);
        card1.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0xD3D3D3), 1, true),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        spendingTitle = new JLabel("Thống kê chi tiêu hàng ngày", SwingConstants.LEFT);
        spendingTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        spendingTitle.setForeground(TITLE_COLOR);
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(CARD_BG);
        topPanel.add(spendingTitle, BorderLayout.WEST);
        JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        controlsPanel.setBackground(CARD_BG);
        monthComboBox = new JComboBox<>(getMonthList());
        monthComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        monthComboBox.setSelectedItem("1");
        monthComboBox.addActionListener(e -> loadSpendingChart());
        refreshSpendingBtn = new JButton("🔄 Refresh");
        refreshSpendingBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        refreshSpendingBtn.setBackground(ACCENT);
        refreshSpendingBtn.setForeground(Color.WHITE);
        refreshSpendingBtn.setFocusPainted(false);
        refreshSpendingBtn.setBorderPainted(false);
        refreshSpendingBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshSpendingBtn.addActionListener(e -> loadSpendingChart());
        controlsPanel.add(new JLabel("Chọn tháng:"));
        controlsPanel.add(monthComboBox);
        controlsPanel.add(refreshSpendingBtn);
        topPanel.add(controlsPanel, BorderLayout.EAST);
        card1.add(topPanel, BorderLayout.NORTH);
        spendingChartPanel = new org.jfree.chart.ChartPanel(null);
        card1.add(spendingChartPanel, BorderLayout.CENTER);
        add(card1, gbc);

        // Card 2: Thống kê tổng tài sản đầu tư & tích trữ
        gbc.gridy = 1;
        card2 = new JPanel(new BorderLayout());
        card2.setBackground(CARD_BG);
        card2.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0xD3D3D3), 1, true),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        investTitle = new JLabel("Thống kê tổng tài sản đầu tư & tích trữ", SwingConstants.LEFT);
        investTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        investTitle.setForeground(TITLE_COLOR);
        JPanel investTopPanel = new JPanel(new BorderLayout());
        investTopPanel.setBackground(CARD_BG);
        investTopPanel.add(investTitle, BorderLayout.WEST);
        refreshInvestBtn = new JButton("🔄 Refresh");
        refreshInvestBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        refreshInvestBtn.setBackground(ACCENT);
        refreshInvestBtn.setForeground(Color.WHITE);
        refreshInvestBtn.setFocusPainted(false);
        refreshInvestBtn.setBorderPainted(false);
        refreshInvestBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshInvestBtn.addActionListener(e -> loadInvestChart());
        investTopPanel.add(refreshInvestBtn, BorderLayout.EAST);
        card2.add(investTopPanel, BorderLayout.NORTH);
        investChartPanel = new org.jfree.chart.ChartPanel(null);
        card2.add(investChartPanel, BorderLayout.CENTER);
        add(card2, gbc);
    }

    private String[] getMonthList() {
        String[] months = new String[12];
        for (int i = 1; i <= 12; i++) {
            months[i-1] = String.valueOf(i);
        }
        return months;
    }

    private void loadSpendingChart() {
        if (connection == null) {
            spendingChartPanel.setChart(null);
            spendingChartPanel.repaint();
            return;
        }
        try {
            String selectedMonth = (String) monthComboBox.getSelectedItem();
            String sql = "SELECT EXTRACT(DAY FROM trans_date) as day_of_month, " +
                    "SUM(trans_amount) as total_daily_spending " +
                    "FROM TRANSACTION " +
                    "WHERE UserID = ? AND EXTRACT(MONTH FROM trans_date) = ? " +
                    "AND TypeID NOT IN ('InSt_Buy', 'InSt_Sell', 'Loan_pay', 'Loan_fee_pay') " +
                    "GROUP BY EXTRACT(DAY FROM trans_date) " +
                    "ORDER BY day_of_month";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setString(2, selectedMonth);
            ResultSet rs = stmt.executeQuery();
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            boolean hasData = false;
            while (rs.next()) {
                int day = rs.getInt("day_of_month");
                BigDecimal amount = rs.getBigDecimal("total_daily_spending");
                if (amount != null && amount.compareTo(BigDecimal.ZERO) > 0) {
                    dataset.addValue(amount, "Chi tiêu", String.valueOf(day));
                    hasData = true;
                }
            }
            JFreeChart chart;
            if (hasData) {
                chart = ChartFactory.createBarChart(
                        "Chi tiêu theo ngày trong tháng " + selectedMonth,
                        "Ngày",
                        "Số tiền (VND)",
                        dataset,
                        PlotOrientation.VERTICAL,
                        false, true, false);
                CategoryPlot plot = chart.getCategoryPlot();
                BarRenderer renderer = (BarRenderer) plot.getRenderer();
                renderer.setSeriesPaint(0, new Color(0x00AEEF));
                plot.setBackgroundPaint(Color.WHITE);
                plot.setRangeGridlinePaint(new Color(0xD3D3D3));
            } else {
                chart = ChartFactory.createBarChart(
                        "Không có dữ liệu chi tiêu cho tháng " + selectedMonth,
                        "Ngày", "Số tiền (VND)", new DefaultCategoryDataset(),
                        PlotOrientation.VERTICAL, false, true, false);
            }
            spendingChartPanel.setChart(chart);
        } catch (SQLException e) {
            spendingChartPanel.setChart(null);
        }
    }

    private void loadInvestChart() {
        if (connection == null) {
            investChartPanel.setChart(null);
            investChartPanel.repaint();
            return;
        }
        try {
            String sql = "SELECT ab_month, total_invest_property FROM ACCOUNT_BALANCE WHERE UserID = ? AND total_invest_property IS NOT NULL ORDER BY TO_NUMBER(ab_month)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            boolean hasData = false;
            while (rs.next()) {
                String month = rs.getString("ab_month");
                BigDecimal amount = rs.getBigDecimal("total_invest_property");
                if (amount != null && amount.compareTo(BigDecimal.ZERO) > 0) {
                    dataset.addValue(amount, "Tài sản đầu tư", month);
                    hasData = true;
                }
            }
            JFreeChart chart;
            if (hasData) {
                chart = ChartFactory.createBarChart(
                        "Tổng tài sản đầu tư & tích trữ theo tháng",
                        "Tháng",
                        "Số tiền (VND)",
                        dataset,
                        PlotOrientation.VERTICAL,
                        false, true, false);
                CategoryPlot plot = chart.getCategoryPlot();
                BarRenderer renderer = (BarRenderer) plot.getRenderer();
                renderer.setSeriesPaint(0, new Color(0x4CAF50));
                plot.setBackgroundPaint(Color.WHITE);
                plot.setRangeGridlinePaint(new Color(0xD3D3D3));
            } else {
                chart = ChartFactory.createBarChart(
                        "Không có dữ liệu tài sản đầu tư",
                        "Tháng", "Số tiền (VND)", new DefaultCategoryDataset(),
                        PlotOrientation.VERTICAL, false, true, false);
            }
            investChartPanel.setChart(chart);
        } catch (SQLException e) {
            investChartPanel.setChart(null);
        }
    }

    public void dispose() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
} 