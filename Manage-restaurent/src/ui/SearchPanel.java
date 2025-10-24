package ui;

import manager.MenuManager;
import model.Dish;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * SearchPanel - Panel tìm kiếm món ăn
 */
public class SearchPanel extends JPanel {
    
    private MenuManager menuManager;
    
    // UI Components
    private JTextField txtSearchName;
    private JComboBox<String> cboCategory;
    private JButton btnSearchName, btnSearchCategory, btnShowAll;
    private JTable table;
    private DefaultTableModel tableModel;
    
    /**
     * Constructor
     */
    public SearchPanel(MenuManager menuManager) {
        this.menuManager = menuManager;
        initializeUI();
    }
    
    /**
     * Khởi tạo giao diện
     */
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("TÌM KIẾM MÓN ĂN");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        // Search panel
        JPanel searchPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Tìm kiếm"));
        
        // Search by name
        JPanel namePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        namePanel.add(new JLabel("Tên món:"));
        txtSearchName = new JTextField(30);
        namePanel.add(txtSearchName);
        btnSearchName = createButton("Tìm", new Color(52, 152, 219));
        btnSearchName.addActionListener(e -> searchByName());
        namePanel.add(btnSearchName);
        searchPanel.add(namePanel);
        
        // Search by category
        JPanel categoryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        categoryPanel.add(new JLabel("Loại món:"));
        cboCategory = new JComboBox<>(
            new String[]{"Tất cả", "Khai vị", "Món chính", "Tráng miệng", "Đồ uống"}
        );
        cboCategory.setPreferredSize(new Dimension(200, 30));
        categoryPanel.add(cboCategory);
        btnSearchCategory = createButton("Tìm", new Color(52, 152, 219));
        btnSearchCategory.addActionListener(e -> searchByCategory());
        categoryPanel.add(btnSearchCategory);
        searchPanel.add(categoryPanel);
        
        // Show all
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        btnShowAll = createButton("Hiển thị tất cả", new Color(149, 165, 166));
        btnShowAll.addActionListener(e -> showAll());
        actionPanel.add(btnShowAll);
        searchPanel.add(actionPanel);
        
        add(searchPanel, BorderLayout.NORTH);
        
        // Result table
        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.setBorder(BorderFactory.createTitledBorder("Kết quả"));
        
        String[] columns = {"Mã món", "Tên món", "Loại", "Giá (VNĐ)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        JScrollPane scrollPane = new JScrollPane(table);
        resultPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(resultPanel, BorderLayout.CENTER);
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
        button.setPreferredSize(new Dimension(150, 30));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    /**
     * Refresh panel
     */
    public void refresh() {
        showAll();
    }
    
    /**
     * Hiển thị danh sách món
     */
    private void displayDishes(ArrayList<Dish> dishes) {
        tableModel.setRowCount(0);
        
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
     * Tìm theo tên
     */
    private void searchByName() {
        String keyword = txtSearchName.getText().trim();
        
        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Vui lòng nhập từ khóa!", 
                "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        ArrayList<Dish> results = menuManager.searchByName(keyword);
        displayDishes(results);
        
        JOptionPane.showMessageDialog(this, 
            "Tìm thấy " + results.size() + " kết quả", 
            "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Tìm theo loại
     */
    private void searchByCategory() {
        String category = (String) cboCategory.getSelectedItem();
        
        if ("Tất cả".equals(category)) {
            showAll();
            return;
        }
        
        ArrayList<Dish> results = menuManager.searchByCategory(category);
        displayDishes(results);
        
        JOptionPane.showMessageDialog(this, 
            "Tìm thấy " + results.size() + " kết quả", 
            "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Hiển thị tất cả
     */
    private void showAll() {
        ArrayList<Dish> allDishes = menuManager.getAll();
        displayDishes(allDishes);
    }
}

