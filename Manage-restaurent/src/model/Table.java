package model;

import java.io.Serializable;
import java.util.Objects;

/**
 * Class Table - Đại diện cho một bàn ăn trong nhà hàng
 * Áp dụng Encapsulation
 */
public class Table implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Private fields (Encapsulation)
    private String tableId;       // Mã bàn (VD: T001, T002)
    private int capacity;         // Số chỗ ngồi
    private TableStatus status;   // Trạng thái bàn
    
    /**
     * Enum cho trạng thái bàn
     */
    public enum TableStatus {
        AVAILABLE("Trống"),       // Bàn trống
        OCCUPIED("Đang phục vụ"); // Bàn đang có khách
        
        private final String displayName;
        
        TableStatus(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
    
    /**
     * Constructor mặc định
     */
    public Table() {
        this.status = TableStatus.AVAILABLE;
    }
    
    /**
     * Constructor với đầy đủ tham số
     * @param tableId Mã bàn
     * @param capacity Số chỗ ngồi
     * @param status Trạng thái
     */
    public Table(String tableId, int capacity, TableStatus status) {
        this.tableId = tableId;
        this.capacity = capacity;
        this.status = status;
    }
    
    /**
     * Constructor với mặc định status = AVAILABLE
     */
    public Table(String tableId, int capacity) {
        this.tableId = tableId;
        this.capacity = capacity;
        this.status = TableStatus.AVAILABLE;
    }
    
    // Getters và Setters
    
    public String getTableId() {
        return tableId;
    }
    
    public void setTableId(String tableId) {
        this.tableId = tableId;
    }
    
    public int getCapacity() {
        return capacity;
    }
    
    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Số chỗ ngồi phải lớn hơn 0");
        }
        this.capacity = capacity;
    }
    
    public TableStatus getStatus() {
        return status;
    }
    
    public void setStatus(TableStatus status) {
        this.status = status;
    }
    
    /**
     * Kiểm tra bàn có trống không
     */
    public boolean isAvailable() {
        return status == TableStatus.AVAILABLE;
    }
    
    /**
     * Đặt bàn (chuyển sang trạng thái OCCUPIED)
     */
    public void occupy() {
        this.status = TableStatus.OCCUPIED;
    }
    
    /**
     * Giải phóng bàn (chuyển về trạng thái AVAILABLE)
     */
    public void release() {
        this.status = TableStatus.AVAILABLE;
    }
    
    @Override
    public String toString() {
        return String.format("Table[ID=%s, Capacity=%d, Status=%s]", 
                           tableId, capacity, status.getDisplayName());
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Table table = (Table) o;
        return Objects.equals(tableId, table.tableId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(tableId);
    }
}

