package ui;

import manager.StatisticsManager;
import manager.StatisticsManager.DishSalesInfo;
import manager.StatisticsManager.DailyRevenueInfo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * StatisticsPanel - Panel thống kê
 */
public class StatisticsPanel extends JPanel {
    
    private StatisticsManager statisticsManager;
    
    // UI Components
    private JList<String> listTopDishes;
    private DefaultListModel<String> listModel;
    private JLabel lblTodayRevenue, lblMonthRevenue, lblAverageInvoice;
    private JTable tableDailyRevenue;
    private DefaultTableModel tableModel;
    private JButton btnRefresh, btnViewRange;
    
    /**
     * Constructor
     */
    public StatisticsPanel(StatisticsManager statisticsManager) {
        this.statisticsManager = statisticsManager;
        initializeUI();
    }
    
    /**
     * Khởi tạo giao diện
     */
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("THỐNG KÊ");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        // Main panel
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        
        // Left panel - Top dishes và revenue
        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        
        // Top dishes
        JPanel topDishesPanel = new JPanel(new BorderLayout());
        topDishesPanel.setBorder(BorderFactory.createTitledBorder("Top 10 Món Bán Chạy"));
        
        listModel = new DefaultListModel<>();
        listTopDishes = new JList<>(listModel);
        listTopDishes.setFont(new Font("Arial", Font.PLAIN, 13));
        
        JScrollPane scrollPane1 = new JScrollPane(listTopDishes);
        topDishesPanel.add(scrollPane1, BorderLayout.CENTER);
        
        leftPanel.add(topDishesPanel, BorderLayout.CENTER);
        
        // Revenue summary
        JPanel revenuePanel = new JPanel(new GridLayout(3, 1, 5, 5));
        revenuePanel.setBorder(BorderFactory.createTitledBorder("Doanh thu"));
        
        lblTodayRevenue = new JLabel("Hôm nay: 0 VNĐ");
        lblTodayRevenue.setFont(new Font("Arial", Font.BOLD, 14));
        revenuePanel.add(lblTodayRevenue);
        
        lblMonthRevenue = new JLabel("Tháng này: 0 VNĐ");
        lblMonthRevenue.setFont(new Font("Arial", Font.BOLD, 14));
        revenuePanel.add(lblMonthRevenue);
        
        lblAverageInvoice = new JLabel("Trung bình/HĐ: 0 VNĐ");
        lblAverageInvoice.setFont(new Font("Arial", Font.BOLD, 14));
        revenuePanel.add(lblAverageInvoice);
        
        leftPanel.add(revenuePanel, BorderLayout.SOUTH);
        
        mainPanel.add(leftPanel);
        
        // Right panel - Daily revenue
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Doanh thu theo ngày (7 ngày gần nhất)"));
        
        String[] columns = {"Ngày", "Số HĐ", "Doanh thu", "TB/HĐ"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableDailyRevenue = new JTable(tableModel);
        tableDailyRevenue.setRowHeight(30);
        tableDailyRevenue.setFont(new Font("Arial", Font.PLAIN, 13));
        tableDailyRevenue.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        JScrollPane scrollPane2 = new JScrollPane(tableDailyRevenue);
        rightPanel.add(scrollPane2, BorderLayout.CENTER);
        
        mainPanel.add(rightPanel);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Bottom panel - Buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        
        btnRefresh = createButton("Làm mới", new Color(52, 152, 219));
        btnRefresh.addActionListener(e -> refresh());
        bottomPanel.add(btnRefresh);
        
        btnViewRange = createButton("Xem theo khoảng", new Color(46, 204, 113));
        btnViewRange.addActionListener(e -> viewDateRange());
        bottomPanel.add(btnViewRange);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Tạo button
     */
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setPreferredSize(new Dimension(150, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    /**
     * Refresh panel
     */
    public void refresh() {
        refreshTopDishes();
        refreshRevenueSummary();
        refreshDailyRevenue();
    }
    
    /**
     * Refresh top dishes
     */
    private void refreshTopDishes() {
        listModel.clear();
        
        ArrayList<DishSalesInfo> topDishes = statisticsManager.getTopSellingDishes(10);
        
        if (topDishes.isEmpty()) {
            listModel.addElement("Chưa có dữ liệu");
        } else {
            int rank = 1;
            for (DishSalesInfo info : topDishes) {
                String item = String.format("%d. %s - Đã bán: %d - Doanh thu: %,.0f VNĐ",
                    rank++,
                    info.getDish().getName(),
                    info.getSalesCount(),
                    info.getRevenue());
                listModel.addElement(item);
            }
        }
    }
    
    /**
     * Refresh revenue summary
     */
    private void refreshRevenueSummary() {
        double todayRevenue = statisticsManager.getTodayRevenue();
        double monthRevenue = statisticsManager.getThisMonthRevenue();
        double avgInvoice = statisticsManager.getAverageInvoiceValue();
        
        lblTodayRevenue.setText(String.format("Hôm nay: %,.0f VNĐ", todayRevenue));
        lblMonthRevenue.setText(String.format("Tháng này: %,.0f VNĐ", monthRevenue));
        lblAverageInvoice.setText(String.format("Trung bình/HĐ: %,.0f VNĐ", avgInvoice));
    }
    
    /**
     * Refresh daily revenue (7 ngày gần nhất)
     */
    private void refreshDailyRevenue() {
        tableModel.setRowCount(0);
        
        LocalDate to = LocalDate.now();
        LocalDate from = to.minusDays(6);
        
        ArrayList<DailyRevenueInfo> stats = statisticsManager.getDailyRevenueStats(from, to);
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        for (DailyRevenueInfo info : stats) {
            Object[] row = {
                info.getDate().format(formatter),
                info.getInvoiceCount(),
                String.format("%,.0f VNĐ", info.getRevenue()),
                String.format("%,.0f VNĐ", info.getAverageValue())
            };
            tableModel.addRow(row);
        }
    }
    
    /**
     * Xem theo khoảng thời gian
     */
    private void viewDateRange() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        
        JTextField txtFrom = new JTextField(10);
        JTextField txtTo = new JTextField(10);
        
        txtFrom.setText(LocalDate.now().minusDays(30).toString());
        txtTo.setText(LocalDate.now().toString());
        
        panel.add(new JLabel("Từ ngày (yyyy-MM-dd):"));
        panel.add(txtFrom);
        panel.add(new JLabel("Đến ngày (yyyy-MM-dd):"));
        panel.add(txtTo);
        
        int result = JOptionPane.showConfirmDialog(
            this, panel, "Chọn khoảng thời gian",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );
        
        if (result == JOptionPane.OK_OPTION) {
            try {
                LocalDate from = LocalDate.parse(txtFrom.getText().trim());
                LocalDate to = LocalDate.parse(txtTo.getText().trim());
                
                if (from.isAfter(to)) {
                    JOptionPane.showMessageDialog(this,
                        "Ngày bắt đầu phải trước ngày kết thúc!",
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                displayDateRangeStats(from, to);
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                    "Định dạng ngày không đúng! Sử dụng yyyy-MM-dd",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Hiển thị thống kê theo khoảng thời gian
     */
    private void displayDateRangeStats(LocalDate from, LocalDate to) {
        tableModel.setRowCount(0);
        
        ArrayList<DailyRevenueInfo> stats = statisticsManager.getDailyRevenueStats(from, to);
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        double totalRevenue = 0;
        int totalInvoices = 0;
        
        for (DailyRevenueInfo info : stats) {
            Object[] row = {
                info.getDate().format(formatter),
                info.getInvoiceCount(),
                String.format("%,.0f VNĐ", info.getRevenue()),
                String.format("%,.0f VNĐ", info.getAverageValue())
            };
            tableModel.addRow(row);
            
            totalRevenue += info.getRevenue();
            totalInvoices += info.getInvoiceCount();
        }
        
        // Hiển thị tổng kết
        String summary = String.format(
            "Khoảng: %s đến %s\nTổng doanh thu: %,.0f VNĐ\nTổng hóa đơn: %d\nTrung bình/HĐ: %,.0f VNĐ",
            from.format(formatter),
            to.format(formatter),
            totalRevenue,
            totalInvoices,
            totalInvoices > 0 ? totalRevenue / totalInvoices : 0
        );
        
        JOptionPane.showMessageDialog(this,
            summary,
            "Tổng kết",
            JOptionPane.INFORMATION_MESSAGE);
    }
}

