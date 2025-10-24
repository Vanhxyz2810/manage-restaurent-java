package ui;

import manager.TableManager;
import model.Table;
import model.Table.TableStatus;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * TableManagementPanel - Panel quản lý bàn ăn
 * Hiển thị các bàn dưới dạng grid
 */
public class TableManagementPanel extends JPanel {
    
    private TableManager tableManager;
    
    // UI Components
    private JPanel tableGridPanel;
    private JButton btnRefresh;
    
    /**
     * Constructor
     */
    public TableManagementPanel(TableManager tableManager) {
        this.tableManager = tableManager;
        initializeUI();
        refreshTable();
    }
    
    /**
     * Khởi tạo giao diện
     */
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("QUẢN LÝ BÀN ĂN");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        
        btnRefresh = createButton("Làm mới", new Color(149, 165, 166));
        btnRefresh.addActionListener(e -> refreshTable());
        
        JButton btnAddTable = createButton("Thêm bàn", new Color(46, 204, 113));
        btnAddTable.addActionListener(e -> onAddTable());
        
        buttonPanel.add(btnAddTable);
        buttonPanel.add(btnRefresh);
        
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Table grid panel
        tableGridPanel = new JPanel();
        tableGridPanel.setLayout(new GridLayout(0, 4, 15, 15)); // 4 cột
        
        JScrollPane scrollPane = new JScrollPane(tableGridPanel);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    /**
     * Tạo button với style
     */
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setPreferredSize(new Dimension(120, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    /**
     * Refresh hiển thị bàn
     */
    public void refreshTable() {
        tableGridPanel.removeAll();
        
        ArrayList<Table> tables = tableManager.getAll();
        
        for (Table table : tables) {
            JPanel tableCard = createTableCard(table);
            tableGridPanel.add(tableCard);
        }
        
        // Info panel
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        infoPanel.setBackground(Color.WHITE);
        
        JLabel infoLabel = new JLabel(
            String.format("<html><center>Tổng: %d bàn<br>Trống: %d<br>Bận: %d</center></html>",
            tableManager.count(),
            tableManager.countAvailable(),
            tableManager.countOccupied())
        );
        infoLabel.setFont(new Font("Arial", Font.BOLD, 14));
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        infoPanel.add(infoLabel, BorderLayout.CENTER);
        
        tableGridPanel.add(infoPanel);
        
        tableGridPanel.revalidate();
        tableGridPanel.repaint();
    }
    
    /**
     * Tạo card cho mỗi bàn
     */
    private JPanel createTableCard(Table table) {
        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(150, 120));
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Màu nền theo trạng thái
        if (table.isAvailable()) {
            card.setBackground(new Color(46, 204, 113)); // Xanh lá - Trống
        } else {
            card.setBackground(new Color(231, 76, 60)); // Đỏ - Đang phục vụ
        }
        
        // Thông tin bàn
        JLabel infoLabel = new JLabel(
            String.format("<html><center><b>%s</b><br>%d chỗ<br>%s</center></html>",
            table.getTableId(),
            table.getCapacity(),
            table.getStatus().getDisplayName())
        );
        infoLabel.setForeground(Color.WHITE);
        infoLabel.setFont(new Font("Arial", Font.BOLD, 14));
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        card.add(infoLabel, BorderLayout.CENTER);
        
        // Click event
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                onTableClick(table);
            }
            
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
            }
        });
        
        return card;
    }
    
    /**
     * Xử lý khi click vào bàn
     */
    private void onTableClick(Table table) {
        String[] options = {"Xem chi tiết", "Đổi trạng thái", "Xóa bàn", "Hủy"};
        
        int choice = JOptionPane.showOptionDialog(
            this,
            "Bàn: " + table.getTableId() + "\nTrạng thái: " + table.getStatus().getDisplayName(),
            "Thao tác với bàn",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );
        
        switch (choice) {
            case 0: // Xem chi tiết
                showTableDetail(table);
                break;
            case 1: // Đổi trạng thái
                toggleTableStatus(table);
                break;
            case 2: // Xóa bàn
                deleteTable(table);
                break;
        }
    }
    
    /**
     * Hiển thị chi tiết bàn
     */
    private void showTableDetail(Table table) {
        String message = String.format(
            "Mã bàn: %s\nSố chỗ: %d\nTrạng thái: %s",
            table.getTableId(),
            table.getCapacity(),
            table.getStatus().getDisplayName()
        );
        
        JOptionPane.showMessageDialog(
            this, message, "Chi tiết bàn", 
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Đổi trạng thái bàn
     */
    private void toggleTableStatus(Table table) {
        try {
            if (table.isAvailable()) {
                tableManager.occupyTable(table.getTableId());
            } else {
                tableManager.releaseTable(table.getTableId());
            }
            
            tableManager.save();
            refreshTable();
            
            JOptionPane.showMessageDialog(
                this, "Đã đổi trạng thái bàn!", 
                "Thành công", JOptionPane.INFORMATION_MESSAGE
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this, "Lỗi: " + e.getMessage(), 
                "Lỗi", JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    /**
     * Xóa bàn
     */
    private void deleteTable(Table table) {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc muốn xóa bàn " + table.getTableId() + "?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                tableManager.delete(table.getTableId());
                tableManager.save();
                refreshTable();
                
                JOptionPane.showMessageDialog(
                    this, "Đã xóa bàn!", 
                    "Thành công", JOptionPane.INFORMATION_MESSAGE
                );
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    this, "Lỗi: " + e.getMessage(), 
                    "Lỗi", JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
    
    /**
     * Thêm bàn mới
     */
    private void onAddTable() {
        JTextField txtCapacity = new JTextField(10);
        
        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));
        panel.add(new JLabel("Số chỗ ngồi:"));
        panel.add(txtCapacity);
        
        int result = JOptionPane.showConfirmDialog(
            this, panel, "Thêm bàn mới", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );
        
        if (result == JOptionPane.OK_OPTION) {
            try {
                int capacity = Integer.parseInt(txtCapacity.getText().trim());
                
                if (capacity <= 0) {
                    JOptionPane.showMessageDialog(this, 
                        "Số chỗ ngồi phải lớn hơn 0!", 
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                String tableId = tableManager.generateNewId();
                Table table = new Table(tableId, capacity, TableStatus.AVAILABLE);
                
                if (tableManager.add(table)) {
                    tableManager.save();
                    refreshTable();
                    JOptionPane.showMessageDialog(this, 
                        "Thêm bàn thành công!", 
                        "Thành công", JOptionPane.INFORMATION_MESSAGE);
                }
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, 
                    "Số chỗ ngồi phải là số!", 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, 
                    "Lỗi: " + e.getMessage(), 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

