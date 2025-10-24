package manager;

import model.Order;
import model.Order.OrderStatus;
import model.OrderItem;
import interfaces.IManager;
import interfaces.IDataSerializer;
import utils.FileManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * OrderManager - Quản lý đơn hàng
 * Sử dụng HashMap<String, Order> cho fast lookup (Collection Framework)
 * Implement các interfaces: IManager, IDataSerializer
 */
public class OrderManager implements IManager<Order>, IDataSerializer {
    
    // Collection Framework: HashMap để lưu trữ orders
    private HashMap<String, Order> orders;
    
    // FileManager để xử lý File I/O
    private FileManager<Order> fileManager;
    
    // File path mặc định
    private static final String DEFAULT_FILE = "data/orders.dat";
    
    /**
     * Constructor
     */
    public OrderManager() {
        this.orders = new HashMap<>();
        this.fileManager = new FileManager<>();
    }
    
    /**
     * Thêm order mới
     * @param order Order cần thêm
     * @return true nếu thêm thành công, false nếu order đã tồn tại
     */
    @Override
    public boolean add(Order order) {
        if (order == null || order.getOrderId() == null) {
            return false;
        }
        
        if (orders.containsKey(order.getOrderId())) {
            return false; // Order đã tồn tại
        }
        
        orders.put(order.getOrderId(), order);
        return true;
    }
    
    /**
     * Cập nhật thông tin order
     * @param id Mã order cần cập nhật
     * @param order Thông tin mới
     * @return true nếu cập nhật thành công, false nếu không tìm thấy
     */
    @Override
    public boolean update(String id, Order order) {
        if (id == null || order == null) {
            return false;
        }
        
        if (!orders.containsKey(id)) {
            return false; // Không tìm thấy order
        }
        
        orders.put(id, order);
        return true;
    }
    
    /**
     * Xóa order
     * @param id Mã order cần xóa
     * @return true nếu xóa thành công, false nếu không tìm thấy
     */
    @Override
    public boolean delete(String id) {
        if (id == null) {
            return false;
        }
        
        return orders.remove(id) != null;
    }
    
    /**
     * Tìm order theo ID
     * @param id Mã order cần tìm
     * @return Order tìm được, hoặc null nếu không tìm thấy
     */
    @Override
    public Order findById(String id) {
        return orders.get(id);
    }
    
    /**
     * Lấy tất cả orders
     * @return ArrayList chứa tất cả orders
     */
    @Override
    public ArrayList<Order> getAll() {
        return new ArrayList<>(orders.values());
    }
    
    /**
     * Tạo order mới cho bàn
     * @param tableId Mã bàn
     * @return Order mới được tạo
     */
    public Order createOrder(String tableId) {
        String orderId = generateNewId();
        Order order = new Order(orderId, tableId);
        add(order);
        return order;
    }
    
    /**
     * Thêm món vào order
     * @param orderId Mã order
     * @param item OrderItem cần thêm
     * @return true nếu thành công, false nếu order không tồn tại
     */
    public boolean addItemToOrder(String orderId, OrderItem item) {
        Order order = orders.get(orderId);
        
        if (order == null) {
            return false; // Không tìm thấy order
        }
        
        order.addItem(item);
        return true;
    }
    
    /**
     * Xóa món khỏi order
     * @param orderId Mã order
     * @param dishId Mã món cần xóa
     * @return true nếu thành công, false nếu không tìm thấy
     */
    public boolean removeItemFromOrder(String orderId, String dishId) {
        Order order = orders.get(orderId);
        
        if (order == null) {
            return false; // Không tìm thấy order
        }
        
        return order.removeItem(dishId);
    }
    
    /**
     * Cập nhật số lượng món trong order
     * @param orderId Mã order
     * @param dishId Mã món
     * @param newQuantity Số lượng mới
     * @return true nếu thành công
     */
    public boolean updateItemQuantity(String orderId, String dishId, int newQuantity) {
        Order order = orders.get(orderId);
        
        if (order == null) {
            return false; // Không tìm thấy order
        }
        
        return order.updateItemQuantity(dishId, newQuantity);
    }
    
    /**
     * Hoàn thành order
     * @param orderId Mã order
     * @return true nếu thành công, false nếu không tìm thấy
     */
    public boolean completeOrder(String orderId) {
        Order order = orders.get(orderId);
        
        if (order == null) {
            return false; // Không tìm thấy order
        }
        
        order.complete();
        return true;
    }
    
    /**
     * Lấy danh sách orders đang xử lý (PENDING)
     * @return ArrayList chứa các orders đang xử lý
     */
    public ArrayList<Order> getPendingOrders() {
        ArrayList<Order> result = new ArrayList<>();
        
        for (Order order : orders.values()) {
            if (order.getStatus() == OrderStatus.PENDING) {
                result.add(order);
            }
        }
        
        return result;
    }
    
    /**
     * Lấy danh sách orders đã hoàn thành (COMPLETED)
     * @return ArrayList chứa các orders đã hoàn thành
     */
    public ArrayList<Order> getCompletedOrders() {
        ArrayList<Order> result = new ArrayList<>();
        
        for (Order order : orders.values()) {
            if (order.getStatus() == OrderStatus.COMPLETED) {
                result.add(order);
            }
        }
        
        return result;
    }
    
    /**
     * Lấy danh sách orders theo bàn
     * @param tableId Mã bàn
     * @return ArrayList chứa các orders của bàn đó
     */
    public ArrayList<Order> getOrdersByTable(String tableId) {
        ArrayList<Order> result = new ArrayList<>();
        
        for (Order order : orders.values()) {
            if (order.getTableId().equals(tableId)) {
                result.add(order);
            }
        }
        
        return result;
    }
    
    /**
     * Lấy order PENDING của một bàn (bàn chỉ có 1 order pending tại 1 thời điểm)
     * @param tableId Mã bàn
     * @return Order đang pending, hoặc null nếu không có
     */
    public Order getPendingOrderByTable(String tableId) {
        for (Order order : orders.values()) {
            if (order.getTableId().equals(tableId) && 
                order.getStatus() == OrderStatus.PENDING) {
                return order;
            }
        }
        return null;
    }
    
    /**
     * Đếm số lượng orders
     * @return Số lượng orders
     */
    public int count() {
        return orders.size();
    }
    
    /**
     * Đếm số orders đang xử lý
     * @return Số orders pending
     */
    public int countPending() {
        return getPendingOrders().size();
    }
    
    /**
     * Đếm số orders đã hoàn thành
     * @return Số orders completed
     */
    public int countCompleted() {
        return getCompletedOrders().size();
    }
    
    /**
     * Lưu dữ liệu vào file
     * @param filename Tên file
     * @throws IOException Nếu có lỗi khi ghi file
     */
    @Override
    public void saveToFile(String filename) throws IOException {
        fileManager.saveToFile(orders.values(), filename);
    }
    
    /**
     * Lưu dữ liệu vào file mặc định
     * @throws IOException Nếu có lỗi khi ghi file
     */
    public void save() throws IOException {
        saveToFile(DEFAULT_FILE);
    }
    
    /**
     * Đọc dữ liệu từ file
     * @param filename Tên file
     * @throws IOException Nếu có lỗi khi đọc file
     * @throws ClassNotFoundException Nếu không tìm thấy class
     */
    @Override
    public void loadFromFile(String filename) throws IOException, ClassNotFoundException {
        ArrayList<Order> loadedOrders = fileManager.loadFromFile(filename);
        
        // Clear dữ liệu hiện tại và load dữ liệu mới
        orders.clear();
        for (Order order : loadedOrders) {
            orders.put(order.getOrderId(), order);
        }
    }
    
    /**
     * Đọc dữ liệu từ file mặc định
     * @throws IOException Nếu có lỗi khi đọc file
     * @throws ClassNotFoundException Nếu không tìm thấy class
     */
    public void load() throws IOException, ClassNotFoundException {
        loadFromFile(DEFAULT_FILE);
    }
    
    /**
     * Tạo ID tự động cho order mới
     * @return ID mới (O001, O002, ...)
     */
    public String generateNewId() {
        int maxId = 0;
        
        for (String id : orders.keySet()) {
            if (id.startsWith("O")) {
                try {
                    int num = Integer.parseInt(id.substring(1));
                    if (num > maxId) {
                        maxId = num;
                    }
                } catch (NumberFormatException e) {
                    // Bỏ qua ID không đúng định dạng
                }
            }
        }
        
        return String.format("O%03d", maxId + 1);
    }
}

