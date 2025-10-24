package ui;

import manager.*;
import model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * OrderManagementPanel - Panel quản lý order
 */
public class OrderManagementPanel extends JPanel {
    
    private MenuManager menuManager;
    private TableManager tableManager;
    private OrderManager orderManager;
    
    // UI Components
    private JComboBox<String> cboTables;
    private JComboBox<Dish> cboDishes;
    private JSpinner spnQuantity;
    private JButton btnAddItem, btnRemoveItem, btnCompleteOrder, btnNewOrder;
    private JTable tableItems;
    private DefaultTableModel tableModel;
    private JLabel lblTotal, lblOrderInfo;
    
    private Order currentOrder = null;
    
    /**
     * Constructor
     */
    public OrderManagementPanel(MenuManager menuManager, TableManager tableManager, 
                               OrderManager orderManager) {
        this.menuManager = menuManager;
        this.tableManager = tableManager;
        this.orderManager = orderManager;
        initializeUI();
    }
    
    /**
     * Khởi tạo giao diện
     */
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("QUẢN LÝ ORDER");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        
        // Top panel - Chọn bàn và tạo order
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        topPanel.add(new JLabel("Chọn bàn:"));
        
        cboTables = new JComboBox<>();
        cboTables.setPreferredSize(new Dimension(150, 30));
        cboTables.addActionListener(e -> onTableSelected());
        topPanel.add(cboTables);
        
        btnNewOrder = createButton("Tạo Order mới", new Color(46, 204, 113));
        btnNewOrder.addActionListener(e -> onCreateNewOrder());
        topPanel.add(btnNewOrder);
        
        lblOrderInfo = new JLabel("Chọn bàn để bắt đầu");
        lblOrderInfo.setFont(new Font("Arial", Font.BOLD, 14));
        topPanel.add(lblOrderInfo);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        
        // Center panel - Thêm món và danh sách món
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        
        // Add item panel
        JPanel addItemPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        addItemPanel.setBorder(BorderFactory.createTitledBorder("Thêm món vào order"));
        
        addItemPanel.add(new JLabel("Món:"));
        cboDishes = new JComboBox<>();
        cboDishes.setPreferredSize(new Dimension(200, 30));
        addItemPanel.add(cboDishes);
        
        addItemPanel.add(new JLabel("Số lượng:"));
        spnQuantity = new JSpinner(new SpinnerNumberModel(1, 1, 99, 1));
        spnQuantity.setPreferredSize(new Dimension(60, 30));
        addItemPanel.add(spnQuantity);
        
        btnAddItem = createButton("Thêm", new Color(52, 152, 219));
        btnAddItem.addActionListener(e -> onAddItem());
        addItemPanel.add(btnAddItem);
        
        centerPanel.add(addItemPanel, BorderLayout.NORTH);
        
        // Table items
        String[] columns = {"Món", "Số lượng", "Đơn giá", "Thành tiền"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableItems = new JTable(tableModel);
        tableItems.setRowHeight(30);
        tableItems.setFont(new Font("Arial", Font.PLAIN, 13));
        
        JScrollPane scrollPane = new JScrollPane(tableItems);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Bottom panel - Tổng tiền và buttons
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        
        lblTotal = new JLabel("Tổng cộng: 0 VNĐ");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 18));
        lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);
        bottomPanel.add(lblTotal, BorderLayout.NORTH);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        
        btnRemoveItem = createButton("Xóa món", new Color(231, 76, 60));
        btnRemoveItem.addActionListener(e -> onRemoveItem());
        buttonPanel.add(btnRemoveItem);
        
        btnCompleteOrder = createButton("Hoàn thành Order", new Color(46, 204, 113));
        btnCompleteOrder.addActionListener(e -> onCompleteOrder());
        buttonPanel.add(btnCompleteOrder);
        
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel, BorderLayout.CENTER);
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
        refreshTableComboBox();
        refreshDishComboBox();
        
        // Nếu đang có order, load lại view
        if (currentOrder != null) {
            loadOrderView(currentOrder);
        } else {
            clearOrderView();
        }
    }
    
    /**
     * Refresh danh sách bàn
     */
    private void refreshTableComboBox() {
        cboTables.removeAllItems();
        ArrayList<Table> tables = tableManager.getAll();
        
        for (Table table : tables) {
            cboTables.addItem(table.getTableId() + " - " + table.getStatus().getDisplayName());
        }
    }
    
    /**
     * Refresh danh sách món
     */
    private void refreshDishComboBox() {
        cboDishes.removeAllItems();
        ArrayList<Dish> dishes = menuManager.getAll();
        
        for (Dish dish : dishes) {
            cboDishes.addItem(dish);
        }
    }
    
    /**
     * Xử lý khi chọn bàn
     */
    private void onTableSelected() {
        if (cboTables.getSelectedItem() == null) {
            return;
        }
        
        String selected = (String) cboTables.getSelectedItem();
        String tableId = selected.split(" - ")[0];
        
        // Tìm order pending của bàn này
        currentOrder = orderManager.getPendingOrderByTable(tableId);
        
        if (currentOrder != null) {
            loadOrderView(currentOrder);
            lblOrderInfo.setText("Order: " + currentOrder.getOrderId());
        } else {
            clearOrderView();
            lblOrderInfo.setText("Bàn chưa có order - Nhấn 'Tạo Order mới'");
        }
    }
    
    /**
     * Tạo order mới
     */
    private void onCreateNewOrder() {
        if (cboTables.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn bàn!", 
                "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String selected = (String) cboTables.getSelectedItem();
        String tableId = selected.split(" - ")[0];
        
        // Kiểm tra bàn đã có order chưa
        if (orderManager.getPendingOrderByTable(tableId) != null) {
            JOptionPane.showMessageDialog(this, "Bàn này đã có order!", 
                "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            currentOrder = orderManager.createOrder(tableId);
            tableManager.occupyTable(tableId);
            
            orderManager.save();
            tableManager.save();
            
            loadOrderView(currentOrder);
            lblOrderInfo.setText("Order: " + currentOrder.getOrderId());
            
            JOptionPane.showMessageDialog(this, "Đã tạo order mới!", 
                "Thành công", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Thêm món vào order
     */
    private void onAddItem() {
        if (currentOrder == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng tạo order trước!", 
                "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Dish selectedDish = (Dish) cboDishes.getSelectedItem();
        if (selectedDish == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn món!", 
                "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int quantity = (Integer) spnQuantity.getValue();
        
        try {
            OrderItem item = new OrderItem(selectedDish, quantity);
            orderManager.addItemToOrder(currentOrder.getOrderId(), item);
            orderManager.save();
            
            loadOrderView(currentOrder);
            
            JOptionPane.showMessageDialog(this, "Đã thêm món!", 
                "Thành công", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Xóa món khỏi order
     */
    private void onRemoveItem() {
        if (currentOrder == null) {
            JOptionPane.showMessageDialog(this, "Không có order!", 
                "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int selectedRow = tableItems.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn món cần xóa!", 
                "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            OrderItem item = currentOrder.getItems().get(selectedRow);
            orderManager.removeItemFromOrder(currentOrder.getOrderId(), 
                item.getDish().getDishId());
            orderManager.save();
            
            loadOrderView(currentOrder);
            
            JOptionPane.showMessageDialog(this, "Đã xóa món!", 
                "Thành công", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Hoàn thành order
     */
    private void onCompleteOrder() {
        if (currentOrder == null || currentOrder.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Order trống!", 
                "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Hoàn thành order này?", "Xác nhận",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                orderManager.completeOrder(currentOrder.getOrderId());
                orderManager.save();
                
                clearOrderView();
                currentOrder = null;
                
                JOptionPane.showMessageDialog(this, 
                    "Order đã hoàn thành! Vui lòng chuyển sang Thanh toán.", 
                    "Thành công", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Load order view
     */
    private void loadOrderView(Order order) {
        tableModel.setRowCount(0);
        
        for (OrderItem item : order.getItems()) {
            Object[] row = {
                item.getDish().getName(),
                item.getQuantity(),
                String.format("%.0f", item.getDish().getPrice()),
                String.format("%.0f", item.getSubtotal())
            };
            tableModel.addRow(row);
        }
        
        lblTotal.setText(String.format("Tổng cộng: %.0f VNĐ", order.getTotalAmount()));
    }
    
    /**
     * Clear order view
     */
    private void clearOrderView() {
        tableModel.setRowCount(0);
        lblTotal.setText("Tổng cộng: 0 VNĐ");
    }
}

