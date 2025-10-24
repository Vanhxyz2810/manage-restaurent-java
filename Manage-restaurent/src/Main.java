import ui.MainFrame;
import manager.*;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Main class - Entry point của ứng dụng
 */
public class Main {
    public static void main(String[] args) {
        // Thiết lập Look and Feel của hệ thống
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Khởi động GUI trên Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Khởi tạo các Manager
                MenuManager menuManager = new MenuManager();
                TableManager tableManager = new TableManager();
                OrderManager orderManager = new OrderManager();
                InvoiceManager invoiceManager = new InvoiceManager();
                StatisticsManager statisticsManager = new StatisticsManager(
                    menuManager, orderManager, invoiceManager
                );
                
                // Load dữ liệu từ file (nếu có)
                try {
                    menuManager.load();
                    tableManager.load();
                    orderManager.load();
                    invoiceManager.load();
                    System.out.println("Đã load dữ liệu từ file thành công!");
                } catch (Exception e) {
                    System.out.println("Không có dữ liệu cũ hoặc lỗi khi load: " + e.getMessage());
                    System.out.println("Bắt đầu với dữ liệu trống.");
                }
                
                // Tạo và hiển thị MainFrame
                MainFrame mainFrame = new MainFrame(
                    menuManager, tableManager, orderManager, 
                    invoiceManager, statisticsManager
                );
                mainFrame.setVisible(true);
                
            } catch (Exception e) {
                e.printStackTrace();
                System.err.println("Lỗi khi khởi động ứng dụng: " + e.getMessage());
            }
        });
    }
}

