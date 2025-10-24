package ui;

import manager.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * MainFrame - Cửa sổ chính của ứng dụng
 * Sử dụng BorderLayout với Menu bên trái và Content Panel bên phải
 */
public class MainFrame extends JFrame {
    
    // Managers
    private MenuManager menuManager;
    private TableManager tableManager;
    private OrderManager orderManager;
    private InvoiceManager invoiceManager;
    private StatisticsManager statisticsManager;
    
    // UI Components
    private JPanel menuPanel;           // Panel menu bên trái
    private JPanel contentPanel;        // Panel nội dung bên phải (CardLayout)
    private CardLayout cardLayout;
    
    // Các panel chức năng
    private MenuManagementPanel menuManagementPanel;
    private TableManagementPanel tableManagementPanel;
    private OrderManagementPanel orderManagementPanel;
    private PaymentPanel paymentPanel;
    private SearchPanel searchPanel;
    private StatisticsPanel statisticsPanel;
    
    /**
     * Constructor
     */
    public MainFrame(MenuManager menuManager, TableManager tableManager,
                    OrderManager orderManager, InvoiceManager invoiceManager,
                    StatisticsManager statisticsManager) {
        this.menuManager = menuManager;
        this.tableManager = tableManager;
        this.orderManager = orderManager;
        this.invoiceManager = invoiceManager;
        this.statisticsManager = statisticsManager;
        
        initializeUI();
    }
    
    /**
     * Khởi tạo giao diện
     */
    private void initializeUI() {
        // Thiết lập cửa sổ chính
        setTitle("Phần mềm Quản lý Nhà hàng");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Xử lý sự kiện đóng cửa sổ
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                onExit();
            }
        });
        
        // Layout chính: BorderLayout
        setLayout(new BorderLayout());
        
        // Tạo menu bên trái
        createMenuPanel();
        add(menuPanel, BorderLayout.WEST);
        
        // Tạo content panel với CardLayout
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        
        // Khởi tạo các panel chức năng
        menuManagementPanel = new MenuManagementPanel(menuManager);
        tableManagementPanel = new TableManagementPanel(tableManager);
        orderManagementPanel = new OrderManagementPanel(menuManager, tableManager, orderManager);
        paymentPanel = new PaymentPanel(orderManager, invoiceManager, tableManager);
        searchPanel = new SearchPanel(menuManager);
        statisticsPanel = new StatisticsPanel(statisticsManager);
        
        // Thêm các panel vào content panel
        contentPanel.add(menuManagementPanel, "MENU");
        contentPanel.add(tableManagementPanel, "TABLE");
        contentPanel.add(orderManagementPanel, "ORDER");
        contentPanel.add(paymentPanel, "PAYMENT");
        contentPanel.add(searchPanel, "SEARCH");
        contentPanel.add(statisticsPanel, "STATISTICS");
        
        add(contentPanel, BorderLayout.CENTER);
        
        // Hiển thị panel đầu tiên
        cardLayout.show(contentPanel, "MENU");
    }
    
    /**
     * Tạo menu panel bên trái
     */
    private void createMenuPanel() {
        menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setPreferredSize(new Dimension(200, 0));
        menuPanel.setBackground(new Color(52, 73, 94));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        
        // Logo/Title
        JLabel titleLabel = new JLabel("QUẢN LÝ NHÀ HÀNG");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        menuPanel.add(titleLabel);
        
        menuPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Các nút menu
        addMenuButton("Thực đơn", "MENU");
        addMenuButton("Bàn ăn", "TABLE");
        addMenuButton("Order", "ORDER");
        addMenuButton("Thanh toán", "PAYMENT");
        addMenuButton("Tìm kiếm", "SEARCH");
        addMenuButton("Thống kê", "STATISTICS");
        
        // Spacer
        menuPanel.add(Box.createVerticalGlue());
        
        // Nút thoát
        JButton exitButton = createStyledButton("Thoát", new Color(231, 76, 60));
        exitButton.addActionListener(e -> onExit());
        menuPanel.add(exitButton);
    }
    
    /**
     * Thêm nút menu
     */
    private void addMenuButton(String text, String panelName) {
        JButton button = createStyledButton(text, new Color(41, 128, 185));
        button.addActionListener(e -> {
            cardLayout.show(contentPanel, panelName);
            // Refresh panel khi chuyển
            refreshCurrentPanel(panelName);
        });
        menuPanel.add(button);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
    }
    
    /**
     * Tạo nút với style
     */
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(180, 40));
        button.setBackground(bgColor);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    /**
     * Refresh panel hiện tại
     */
    private void refreshCurrentPanel(String panelName) {
        switch (panelName) {
            case "MENU":
                menuManagementPanel.refreshTable();
                break;
            case "TABLE":
                tableManagementPanel.refreshTable();
                break;
            case "ORDER":
                orderManagementPanel.refresh();
                break;
            case "PAYMENT":
                paymentPanel.refresh();
                break;
            case "SEARCH":
                searchPanel.refresh();
                break;
            case "STATISTICS":
                statisticsPanel.refresh();
                break;
        }
    }
    
    /**
     * Xử lý khi thoát ứng dụng
     */
    private void onExit() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Bạn có muốn lưu dữ liệu trước khi thoát không?",
            "Xác nhận thoát",
            JOptionPane.YES_NO_CANCEL_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (choice == JOptionPane.YES_OPTION) {
            // Lưu dữ liệu
            try {
                menuManager.save();
                tableManager.save();
                orderManager.save();
                invoiceManager.save();
                JOptionPane.showMessageDialog(
                    this,
                    "Đã lưu dữ liệu thành công!",
                    "Thông báo",
                    JOptionPane.INFORMATION_MESSAGE
                );
                System.exit(0);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    this,
                    "Lỗi khi lưu dữ liệu: " + e.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        } else if (choice == JOptionPane.NO_OPTION) {
            // Thoát không lưu
            System.exit(0);
        }
        // CANCEL_OPTION: không làm gì cả
    }
}

