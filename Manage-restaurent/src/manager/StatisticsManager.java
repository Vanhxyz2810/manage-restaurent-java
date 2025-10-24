package manager;

import model.Dish;
import model.Order;
import model.OrderItem;
import model.Invoice;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
// import java.util.List;
// import java.util.stream.Collectors;

/**
 * StatisticsManager - Quản lý thống kê
 * Tính toán các thống kê về doanh thu, món bán chạy, v.v.
 */
public class StatisticsManager {
    
    private MenuManager menuManager;
    private OrderManager orderManager;
    private InvoiceManager invoiceManager;
    
    /**
     * Constructor
     * @param menuManager MenuManager
     * @param orderManager OrderManager
     * @param invoiceManager InvoiceManager
     */
    public StatisticsManager(MenuManager menuManager, OrderManager orderManager, 
                            InvoiceManager invoiceManager) {
        this.menuManager = menuManager;
        this.orderManager = orderManager;
        this.invoiceManager = invoiceManager;
    }
    
    /**
     * Đếm số lần bán của từng món (từ các orders đã hoàn thành)
     * @return HashMap với key = dishId, value = số lần bán
     */
    public HashMap<String, Integer> getDishSalesCount() {
        HashMap<String, Integer> salesCount = new HashMap<>();
        
        // Lấy tất cả orders đã hoàn thành
        ArrayList<Order> completedOrders = orderManager.getCompletedOrders();
        
        // Đếm số lần bán của từng món
        for (Order order : completedOrders) {
            for (OrderItem item : order.getItems()) {
                String dishId = item.getDish().getDishId();
                int quantity = item.getQuantity();
                
                salesCount.put(dishId, salesCount.getOrDefault(dishId, 0) + quantity);
            }
        }
        
        return salesCount;
    }
    
    /**
     * Lấy số lần bán của một món cụ thể
     * @param dishId Mã món
     * @return Số lần bán
     */
    public int getDishSalesCount(String dishId) {
        HashMap<String, Integer> salesCount = getDishSalesCount();
        return salesCount.getOrDefault(dishId, 0);
    }
    
    /**
     * Lấy top N món bán chạy nhất
     * @param limit Số lượng món cần lấy
     * @return ArrayList chứa các món bán chạy (đã sắp xếp)
     */
    public ArrayList<DishSalesInfo> getTopSellingDishes(int limit) {
        HashMap<String, Integer> salesCount = getDishSalesCount();
        ArrayList<DishSalesInfo> dishSales = new ArrayList<>();
        
        // Tạo danh sách DishSalesInfo
        for (Map.Entry<String, Integer> entry : salesCount.entrySet()) {
            String dishId = entry.getKey();
            int count = entry.getValue();
            Dish dish = menuManager.findById(dishId);
            
            if (dish != null) {
                dishSales.add(new DishSalesInfo(dish, count));
            }
        }
        
        // Sắp xếp theo số lượng bán giảm dần
        dishSales.sort((a, b) -> Integer.compare(b.getSalesCount(), a.getSalesCount()));
        
        // Lấy top N
        if (limit > 0 && limit < dishSales.size()) {
            return new ArrayList<>(dishSales.subList(0, limit));
        }
        
        return dishSales;
    }
    
    /**
     * Tính doanh thu theo ngày
     * @param date Ngày
     * @return Doanh thu
     */
    public double getRevenueByDay(LocalDate date) {
        return invoiceManager.getRevenueByDate(date);
    }
    
    /**
     * Tính doanh thu theo tháng
     * @param month Tháng (1-12)
     * @param year Năm
     * @return Doanh thu
     */
    public double getRevenueByMonth(int month, int year) {
        return invoiceManager.getRevenueByMonth(month, year);
    }
    
    /**
     * Tính doanh thu theo khoảng thời gian
     * @param from Từ ngày
     * @param to Đến ngày
     * @return Doanh thu
     */
    public double getRevenueByDateRange(LocalDate from, LocalDate to) {
        ArrayList<Invoice> invoices = invoiceManager.getInvoicesByDateRange(from, to);
        return invoiceManager.calculateTotalRevenue(invoices);
    }
    
    /**
     * Tính doanh thu hôm nay
     * @return Doanh thu hôm nay
     */
    public double getTodayRevenue() {
        return getRevenueByDay(LocalDate.now());
    }
    
    /**
     * Tính doanh thu tháng này
     * @return Doanh thu tháng này
     */
    public double getThisMonthRevenue() {
        LocalDate now = LocalDate.now();
        return getRevenueByMonth(now.getMonthValue(), now.getYear());
    }
    
    /**
     * Đếm số hóa đơn theo ngày
     * @param date Ngày
     * @return Số hóa đơn
     */
    public int getInvoiceCountByDay(LocalDate date) {
        return invoiceManager.getInvoicesByDate(date).size();
    }
    
    /**
     * Đếm số hóa đơn theo tháng
     * @param month Tháng
     * @param year Năm
     * @return Số hóa đơn
     */
    public int getInvoiceCountByMonth(int month, int year) {
        return invoiceManager.getInvoicesByMonth(month, year).size();
    }
    
    /**
     * Tính giá trị trung bình của hóa đơn
     * @return Giá trị trung bình
     */
    public double getAverageInvoiceValue() {
        ArrayList<Invoice> allInvoices = invoiceManager.getAll();
        if (allInvoices.isEmpty()) {
            return 0;
        }
        
        double total = invoiceManager.calculateTotalRevenue(allInvoices);
        return total / allInvoices.size();
    }
    
    /**
     * Lấy thống kê doanh thu theo từng ngày trong khoảng thời gian
     * @param from Từ ngày
     * @param to Đến ngày
     * @return ArrayList chứa thống kê theo ngày
     */
    public ArrayList<DailyRevenueInfo> getDailyRevenueStats(LocalDate from, LocalDate to) {
        ArrayList<DailyRevenueInfo> stats = new ArrayList<>();
        
        LocalDate current = from;
        while (!current.isAfter(to)) {
            double revenue = getRevenueByDay(current);
            int invoiceCount = getInvoiceCountByDay(current);
            stats.add(new DailyRevenueInfo(current, revenue, invoiceCount));
            current = current.plusDays(1);
        }
        
        return stats;
    }
    
    /**
     * Lấy món bán chậm nhất (ít bán nhất)
     * @param limit Số lượng món cần lấy
     * @return ArrayList chứa các món bán chậm
     */
    public ArrayList<DishSalesInfo> getSlowestSellingDishes(int limit) {
        ArrayList<DishSalesInfo> allDishes = getTopSellingDishes(Integer.MAX_VALUE);
        
        // Sắp xếp tăng dần (món bán ít nhất lên đầu)
        allDishes.sort((a, b) -> Integer.compare(a.getSalesCount(), b.getSalesCount()));
        
        if (limit > 0 && limit < allDishes.size()) {
            return new ArrayList<>(allDishes.subList(0, limit));
        }
        
        return allDishes;
    }
    
    /**
     * Inner class: Thông tin về doanh số bán món
     */
    public static class DishSalesInfo {
        private Dish dish;
        private int salesCount;
        
        public DishSalesInfo(Dish dish, int salesCount) {
            this.dish = dish;
            this.salesCount = salesCount;
        }
        
        public Dish getDish() {
            return dish;
        }
        
        public int getSalesCount() {
            return salesCount;
        }
        
        public double getRevenue() {
            return dish.getPrice() * salesCount;
        }
        
        @Override
        public String toString() {
            return String.format("%s - Đã bán: %d - Doanh thu: %.0f VNĐ", 
                               dish.getName(), salesCount, getRevenue());
        }
    }
    
    /**
     * Inner class: Thông tin doanh thu theo ngày
     */
    public static class DailyRevenueInfo {
        private LocalDate date;
        private double revenue;
        private int invoiceCount;
        
        public DailyRevenueInfo(LocalDate date, double revenue, int invoiceCount) {
            this.date = date;
            this.revenue = revenue;
            this.invoiceCount = invoiceCount;
        }
        
        public LocalDate getDate() {
            return date;
        }
        
        public double getRevenue() {
            return revenue;
        }
        
        public int getInvoiceCount() {
            return invoiceCount;
        }
        
        public double getAverageValue() {
            return invoiceCount > 0 ? revenue / invoiceCount : 0;
        }
        
        @Override
        public String toString() {
            return String.format("Ngày %s - Doanh thu: %.0f VNĐ - Số HĐ: %d - TB: %.0f VNĐ", 
                               date, revenue, invoiceCount, getAverageValue());
        }
    }
}

