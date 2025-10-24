package utils;

import manager.*;
import model.*;
import model.Table.TableStatus;
// import model.Invoice.PaymentMethod;

/**
 * SampleDataGenerator - Tạo dữ liệu mẫu cho hệ thống
 */
public class SampleDataGenerator {
    
    /**
     * Tạo dữ liệu mẫu cho thực đơn
     */
    public static void generateSampleDishes(MenuManager menuManager) {
        try {
            // Khai vị
            menuManager.add(new Dish("D001", "Gỏi cuốn", "Khai vị", 25000));
            menuManager.add(new Dish("D002", "Nem rán", "Khai vị", 30000));
            menuManager.add(new Dish("D003", "Chả giò", "Khai vị", 35000));
            
            // Món chính
            menuManager.add(new Dish("D004", "Phở bò", "Món chính", 50000));
            menuManager.add(new Dish("D005", "Phở gà", "Món chính", 45000));
            menuManager.add(new Dish("D006", "Bún chả", "Món chính", 45000));
            menuManager.add(new Dish("D007", "Cơm tấm", "Món chính", 40000));
            menuManager.add(new Dish("D008", "Bún bò Huế", "Món chính", 50000));
            menuManager.add(new Dish("D009", "Mì Quảng", "Món chính", 45000));
            menuManager.add(new Dish("D010", "Bánh mì thịt", "Món chính", 25000));
            
            // Tráng miệng
            menuManager.add(new Dish("D011", "Chè ba màu", "Tráng miệng", 20000));
            menuManager.add(new Dish("D012", "Bánh flan", "Tráng miệng", 15000));
            menuManager.add(new Dish("D013", "Trái cây", "Tráng miệng", 30000));
            
            // Đồ uống
            menuManager.add(new Dish("D014", "Trà đá", "Đồ uống", 5000));
            menuManager.add(new Dish("D015", "Nước ngọt", "Đồ uống", 15000));
            menuManager.add(new Dish("D016", "Cafe sữa đá", "Đồ uống", 20000));
            menuManager.add(new Dish("D017", "Cafe đen", "Đồ uống", 18000));
            menuManager.add(new Dish("D018", "Nước cam", "Đồ uống", 25000));
            menuManager.add(new Dish("D019", "Sinh tố", "Đồ uống", 30000));
            menuManager.add(new Dish("D020", "Trà sữa", "Đồ uống", 35000));
            
            menuManager.save();
            System.out.println("✅ Đã tạo " + menuManager.count() + " món ăn mẫu");
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi tạo dữ liệu món ăn: " + e.getMessage());
        }
    }
    
    /**
     * Tạo dữ liệu mẫu cho bàn ăn
     */
    public static void generateSampleTables(TableManager tableManager) {
        try {
            // Tạo 12 bàn với capacity khác nhau (chỉ thêm nếu chưa tồn tại)
            tableManager.add(new Table("T001", 2, TableStatus.AVAILABLE));
            tableManager.add(new Table("T002", 2, TableStatus.AVAILABLE));
            tableManager.add(new Table("T003", 4, TableStatus.AVAILABLE));
            tableManager.add(new Table("T004", 4, TableStatus.AVAILABLE));
            tableManager.add(new Table("T005", 4, TableStatus.AVAILABLE));
            tableManager.add(new Table("T006", 6, TableStatus.AVAILABLE));
            tableManager.add(new Table("T007", 6, TableStatus.AVAILABLE));
            tableManager.add(new Table("T008", 8, TableStatus.AVAILABLE));
            tableManager.add(new Table("T009", 4, TableStatus.AVAILABLE));
            tableManager.add(new Table("T010", 2, TableStatus.AVAILABLE));
            tableManager.add(new Table("T011", 4, TableStatus.AVAILABLE));
            tableManager.add(new Table("T012", 6, TableStatus.AVAILABLE));
            
            tableManager.save();
            System.out.println("✅ Đã tạo " + tableManager.count() + " bàn ăn mẫu");
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi tạo dữ liệu bàn ăn: " + e.getMessage());
        }
    }
    
    /**
     * Tạo tất cả dữ liệu mẫu
     */
    public static void generateAllSampleData(MenuManager menuManager, 
                                            TableManager tableManager) {
        System.out.println("🔄 Đang tạo dữ liệu mẫu...");
        generateSampleDishes(menuManager);
        generateSampleTables(tableManager);
        System.out.println("✅ Hoàn thành tạo dữ liệu mẫu!");
    }
    
    /**
     * Main method để chạy riêng tạo dữ liệu mẫu
     */
    public static void main(String[] args) {
        MenuManager menuManager = new MenuManager();
        TableManager tableManager = new TableManager();
        
        generateAllSampleData(menuManager, tableManager);
    }
}

