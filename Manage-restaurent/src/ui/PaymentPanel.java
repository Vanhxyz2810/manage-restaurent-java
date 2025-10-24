package ui;

import manager.*;
import model.*;
import model.Invoice.PaymentMethod;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * PaymentPanel - Panel thanh toán
 */
public class PaymentPanel extends JPanel {
    
    private OrderManager orderManager;
    private InvoiceManager invoiceManager;
    private TableManager tableManager;
    
    // UI Components
    private JTable tableOrders;
    private DefaultTableModel tableModel;
    private JTextArea txtOrderDetail;
    private ButtonGroup paymentMethodGroup;
    private JRadioButton rbCash, rbCard, rbTransfer;
    private JButton btnPay, btnRefresh;
    
    /**
     * Constructor
     */
    public PaymentPanel(OrderManager orderManager, InvoiceManager invoiceManager,
                       TableManager tableManager) {
        this.orderManager = orderManager;
        this.invoiceManager = invoiceManager;
        this.tableManager = tableManager;
        initializeUI();
    }
    
    /**
     * Khởi tạo giao diện
     */
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("THANH TOÁN");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        // Main panel
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        
        // Left panel - Danh sách orders
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.setBorder(BorderFactory.createTitledBorder("Orders chờ thanh toán"));
        
        String[] columns = {"Mã Order", "Bàn", "Tổng tiền", "Thời gian"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableOrders = new JTable(tableModel);
        tableOrders.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableOrders.setRowHeight(30);
        tableOrders.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                onOrderSelected();
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(tableOrders);
        leftPanel.add(scrollPane, BorderLayout.CENTER);
        
        mainPanel.add(leftPanel);
        
        // Right panel - Chi tiết và thanh toán
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        
        // Order detail
        JPanel detailPanel = new JPanel(new BorderLayout());
        detailPanel.setBorder(BorderFactory.createTitledBorder("Chi tiết order"));
        
        txtOrderDetail = new JTextArea();
        txtOrderDetail.setEditable(false);
        txtOrderDetail.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane detailScroll = new JScrollPane(txtOrderDetail);
        detailPanel.add(detailScroll, BorderLayout.CENTER);
        
        rightPanel.add(detailPanel, BorderLayout.CENTER);
        
        // Payment method panel
        JPanel paymentPanel = new JPanel(new BorderLayout(10, 10));
        paymentPanel.setBorder(BorderFactory.createTitledBorder("Phương thức thanh toán"));
        
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        
        rbCash = new JRadioButton("Tiền mặt", true);
        rbCard = new JRadioButton("Thẻ");
        rbTransfer = new JRadioButton("Chuyển khoản");
        
        paymentMethodGroup = new ButtonGroup();
        paymentMethodGroup.add(rbCash);
        paymentMethodGroup.add(rbCard);
        paymentMethodGroup.add(rbTransfer);
        
        radioPanel.add(rbCash);
        radioPanel.add(rbCard);
        radioPanel.add(rbTransfer);
        
        paymentPanel.add(radioPanel, BorderLayout.CENTER);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        btnPay = createButton("Thanh toán", new Color(46, 204, 113));
        btnPay.addActionListener(e -> onPay());
        buttonPanel.add(btnPay);
        
        paymentPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        rightPanel.add(paymentPanel, BorderLayout.SOUTH);
        
        mainPanel.add(rightPanel);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Bottom button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnRefresh = createButton("Làm mới", new Color(149, 165, 166));
        btnRefresh.addActionListener(e -> refresh());
        bottomPanel.add(btnRefresh);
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
        button.setPreferredSize(new Dimension(120, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    /**
     * Refresh panel
     */
    public void refresh() {
        tableModel.setRowCount(0);
        txtOrderDetail.setText("");
        
        ArrayList<Order> completedOrders = orderManager.getCompletedOrders();
        
        for (Order order : completedOrders) {
            // Kiểm tra đã thanh toán chưa
            if (invoiceManager.getInvoiceByOrderId(order.getOrderId()) == null) {
                Object[] row = {
                    order.getOrderId(),
                    order.getTableId(),
                    String.format("%.0f VNĐ", order.getTotalAmount()),
                    order.getOrderTime().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM HH:mm"))
                };
                tableModel.addRow(row);
            }
        }
    }
    
    /**
     * Xử lý khi chọn order
     */
    private void onOrderSelected() {
        int selectedRow = tableOrders.getSelectedRow();
        if (selectedRow < 0) {
            return;
        }
        
        String orderId = (String) tableModel.getValueAt(selectedRow, 0);
        Order order = orderManager.findById(orderId);
        
        if (order != null) {
            displayOrderDetail(order);
        }
    }
    
    /**
     * Hiển thị chi tiết order
     */
    private void displayOrderDetail(Order order) {
        StringBuilder sb = new StringBuilder();
        sb.append("=================================\n");
        sb.append(String.format("Order: %s\n", order.getOrderId()));
        sb.append(String.format("Bàn: %s\n", order.getTableId()));
        sb.append("=================================\n\n");
        
        for (OrderItem item : order.getItems()) {
            sb.append(String.format("%-20s x%d\n", 
                item.getDish().getName(), item.getQuantity()));
            sb.append(String.format("  %,.0f VNĐ x %d = %,.0f VNĐ\n\n",
                item.getDish().getPrice(), 
                item.getQuantity(),
                item.getSubtotal()));
        }
        
        sb.append("=================================\n");
        sb.append(String.format("TỔNG CỘNG: %,.0f VNĐ\n", order.getTotalAmount()));
        sb.append("=================================\n");
        
        txtOrderDetail.setText(sb.toString());
    }
    
    /**
     * Thanh toán
     */
    private void onPay() {
        int selectedRow = tableOrders.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, 
                "Vui lòng chọn order cần thanh toán!", 
                "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String orderId = (String) tableModel.getValueAt(selectedRow, 0);
        Order order = orderManager.findById(orderId);
        
        if (order == null) {
            JOptionPane.showMessageDialog(this, 
                "Không tìm thấy order!", 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Xác định phương thức thanh toán
        PaymentMethod paymentMethod = PaymentMethod.CASH;
        if (rbCard.isSelected()) {
            paymentMethod = PaymentMethod.CARD;
        } else if (rbTransfer.isSelected()) {
            paymentMethod = PaymentMethod.TRANSFER;
        }
        
        try {
            // Tạo hóa đơn
            Invoice invoice = invoiceManager.generateInvoice(order, paymentMethod);
            invoiceManager.save();
            
            // Giải phóng bàn
            tableManager.releaseTable(order.getTableId());
            tableManager.save();
            
            // Hiển thị hóa đơn
            JTextArea txtInvoice = new JTextArea(invoice.formatInvoice());
            txtInvoice.setEditable(false);
            txtInvoice.setFont(new Font("Monospaced", Font.PLAIN, 12));
            
            JOptionPane.showMessageDialog(this,
                new JScrollPane(txtInvoice),
                "Hóa đơn",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Refresh
            refresh();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Lỗi: " + e.getMessage(), 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}

