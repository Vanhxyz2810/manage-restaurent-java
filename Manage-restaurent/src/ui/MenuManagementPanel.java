package ui;

import manager.MenuManager;
import model.Dish;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * MenuManagementPanel - Panel quản lý thực đơn
 */
public class MenuManagementPanel extends JPanel {
    
    private MenuManager menuManager;
    
    // UI Components
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnAdd, btnEdit, btnDelete, btnRefresh;
    
    /**
     * Constructor
     */
    public MenuManagementPanel(MenuManager menuManager) {
        this.menuManager = menuManager;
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
        JLabel titleLabel = new JLabel("QUẢN LÝ THỰC ĐƠN");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        
        btnAdd = createButton("Thêm món", new Color(46, 204, 113));
        btnEdit = createButton("Sửa", new Color(52, 152, 219));
        btnDelete = createButton("Xóa", new Color(231, 76, 60));
        btnRefresh = createButton("Làm mới", new Color(149, 165, 166));
        
        btnAdd.addActionListener(e -> onAdd());
        btnEdit.addActionListener(e -> onEdit());
        btnDelete.addActionListener(e -> onDelete());
        btnRefresh.addActionListener(e -> refreshTable());
        
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);
        
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Table
        String[] columns = {"Mã món", "Tên món", "Loại", "Giá (VNĐ)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho chỉnh sửa trực tiếp
            }
        };
        
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        
        JScrollPane scrollPane = new JScrollPane(table);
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
     * Refresh bảng dữ liệu
     */
    public void refreshTable() {
        tableModel.setRowCount(0); // Xóa tất cả dòng
        
        ArrayList<Dish> dishes = menuManager.getAll();
        for (Dish dish : dishes) {
            Object[] row = {
                dish.getDishId(),
                dish.getName(),
                dish.getCategory(),
                String.format("%.0f", dish.getPrice())
            };
            tableModel.addRow(row);
        }
    }
    
    /**
     * Thêm món mới
     */
    private void onAdd() {
        JTextField txtName = new JTextField(20);
        JComboBox<String> cboCategory = new JComboBox<>(
            new String[]{"Khai vị", "Món chính", "Tráng miệng", "Đồ uống"}
        );
        JTextField txtPrice = new JTextField(20);
        
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("Tên món:"));
        panel.add(txtName);
        panel.add(new JLabel("Loại:"));
        panel.add(cboCategory);
        panel.add(new JLabel("Giá:"));
        panel.add(txtPrice);
        
        int result = JOptionPane.showConfirmDialog(
            this, panel, "Thêm món mới", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );
        
        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = txtName.getText().trim();
                String category = (String) cboCategory.getSelectedItem();
                double price = Double.parseDouble(txtPrice.getText().trim());
                
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, 
                        "Tên món không được để trống!", 
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (price < 0) {
                    JOptionPane.showMessageDialog(this, 
                        "Giá không được âm!", 
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                String dishId = menuManager.generateNewId();
                Dish dish = new Dish(dishId, name, category, price);
                
                if (menuManager.add(dish)) {
                    menuManager.save();
                    refreshTable();
                    JOptionPane.showMessageDialog(this, 
                        "Thêm món thành công!", 
                        "Thành công", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "Không thể thêm món!", 
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, 
                    "Giá phải là số!", 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, 
                    "Lỗi: " + e.getMessage(), 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Sửa món
     */
    private void onEdit() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, 
                "Vui lòng chọn món cần sửa!", 
                "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String dishId = (String) tableModel.getValueAt(selectedRow, 0);
        Dish dish = menuManager.findById(dishId);
        
        if (dish == null) {
            JOptionPane.showMessageDialog(this, 
                "Không tìm thấy món!", 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JTextField txtName = new JTextField(dish.getName(), 20);
        JComboBox<String> cboCategory = new JComboBox<>(
            new String[]{"Khai vị", "Món chính", "Tráng miệng", "Đồ uống"}
        );
        cboCategory.setSelectedItem(dish.getCategory());
        JTextField txtPrice = new JTextField(String.valueOf(dish.getPrice()), 20);
        
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("Tên món:"));
        panel.add(txtName);
        panel.add(new JLabel("Loại:"));
        panel.add(cboCategory);
        panel.add(new JLabel("Giá:"));
        panel.add(txtPrice);
        
        int result = JOptionPane.showConfirmDialog(
            this, panel, "Sửa món", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );
        
        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = txtName.getText().trim();
                String category = (String) cboCategory.getSelectedItem();
                double price = Double.parseDouble(txtPrice.getText().trim());
                
                dish.setName(name);
                dish.setCategory(category);
                dish.setPrice(price);
                
                if (menuManager.update(dishId, dish)) {
                    menuManager.save();
                    refreshTable();
                    JOptionPane.showMessageDialog(this, 
                        "Cập nhật món thành công!", 
                        "Thành công", JOptionPane.INFORMATION_MESSAGE);
                }
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, 
                    "Lỗi: " + e.getMessage(), 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Xóa món
     */
    private void onDelete() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, 
                "Vui lòng chọn món cần xóa!", 
                "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String dishId = (String) tableModel.getValueAt(selectedRow, 0);
        String dishName = (String) tableModel.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc muốn xóa món \"" + dishName + "\"?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (menuManager.delete(dishId)) {
                    menuManager.save();
                    refreshTable();
                    JOptionPane.showMessageDialog(this, 
                        "Xóa món thành công!", 
                        "Thành công", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, 
                    "Lỗi: " + e.getMessage(), 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

