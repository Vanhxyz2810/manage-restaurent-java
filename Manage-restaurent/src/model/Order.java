package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Objects;

/**
 * Class Order - Đại diện cho một đơn hàng
 * Sử dụng Collection Framework: ArrayList<OrderItem>
 */
public class Order implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Private fields (Encapsulation)
    private String orderId;                    // Mã order (VD: O001, O002)
    private String tableId;                    // Mã bàn
    private LocalDateTime orderTime;           // Thời gian đặt order
    private ArrayList<OrderItem> items;        // Danh sách món ăn (Collection Framework)
    private OrderStatus status;                // Trạng thái order
    
    /**
     * Enum cho trạng thái order
     */
    public enum OrderStatus {
        PENDING("Đang xử lý"),       // Order đang được xử lý
        COMPLETED("Hoàn thành");     // Order đã hoàn thành
        
        private final String displayName;
        
        OrderStatus(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
    
    /**
     * Constructor mặc định
     */
    public Order() {
        this.items = new ArrayList<>();
        this.status = OrderStatus.PENDING;
        this.orderTime = LocalDateTime.now();
    }
    
    /**
     * Constructor với tham số
     * @param orderId Mã order
     * @param tableId Mã bàn
     */
    public Order(String orderId, String tableId) {
        this.orderId = orderId;
        this.tableId = tableId;
        this.items = new ArrayList<>();
        this.status = OrderStatus.PENDING;
        this.orderTime = LocalDateTime.now();
    }
    
    /**
     * Constructor đầy đủ
     */
    public Order(String orderId, String tableId, LocalDateTime orderTime, OrderStatus status) {
        this.orderId = orderId;
        this.tableId = tableId;
        this.orderTime = orderTime;
        this.items = new ArrayList<>();
        this.status = status;
    }
    
    // Getters và Setters
    
    public String getOrderId() {
        return orderId;
    }
    
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    
    public String getTableId() {
        return tableId;
    }
    
    public void setTableId(String tableId) {
        this.tableId = tableId;
    }
    
    public LocalDateTime getOrderTime() {
        return orderTime;
    }
    
    public void setOrderTime(LocalDateTime orderTime) {
        this.orderTime = orderTime;
    }
    
    public ArrayList<OrderItem> getItems() {
        return items;
    }
    
    public void setItems(ArrayList<OrderItem> items) {
        this.items = items;
    }
    
    public OrderStatus getStatus() {
        return status;
    }
    
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
    
    /**
     * Thêm món vào order
     * @param item OrderItem cần thêm
     */
    public void addItem(OrderItem item) {
        // Kiểm tra xem món đã có trong order chưa
        for (OrderItem existingItem : items) {
            if (existingItem.getDish().equals(item.getDish())) {
                // Nếu có rồi thì tăng số lượng
                existingItem.increaseQuantity(item.getQuantity());
                return;
            }
        }
        // Nếu chưa có thì thêm mới
        items.add(item);
    }
    
    /**
     * Xóa món khỏi order
     * @param dishId Mã món cần xóa
     * @return true nếu xóa thành công, false nếu không tìm thấy
     */
    public boolean removeItem(String dishId) {
        return items.removeIf(item -> item.getDish().getDishId().equals(dishId));
    }
    
    /**
     * Cập nhật số lượng của một món
     * @param dishId Mã món
     * @param newQuantity Số lượng mới
     * @return true nếu cập nhật thành công
     */
    public boolean updateItemQuantity(String dishId, int newQuantity) {
        for (OrderItem item : items) {
            if (item.getDish().getDishId().equals(dishId)) {
                item.setQuantity(newQuantity);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Tính tổng tiền của order
     * @return Tổng tiền
     */
    public double getTotalAmount() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }
    
    /**
     * Đếm số lượng món trong order
     * @return Số lượng món khác nhau
     */
    public int getItemCount() {
        return items.size();
    }
    
    /**
     * Đếm tổng số lượng món (tính cả số lượng)
     * @return Tổng số lượng
     */
    public int getTotalQuantity() {
        int total = 0;
        for (OrderItem item : items) {
            total += item.getQuantity();
        }
        return total;
    }
    
    /**
     * Hoàn thành order
     */
    public void complete() {
        this.status = OrderStatus.COMPLETED;
    }
    
    /**
     * Kiểm tra order có trống không
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }
    
    /**
     * Xóa tất cả món trong order
     */
    public void clear() {
        items.clear();
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format("Order[ID=%s, Table=%s, Time=%s, Items=%d, Total=%.0f VNĐ, Status=%s]", 
                           orderId, tableId, orderTime.format(formatter), 
                           getItemCount(), getTotalAmount(), status.getDisplayName());
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(orderId, order.orderId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(orderId);
    }
}

