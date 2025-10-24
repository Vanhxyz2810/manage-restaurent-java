package interfaces;

import java.util.ArrayList;

/**
 * Generic Interface IManager<T>
 * Định nghĩa các phương thức cơ bản cho quản lý CRUD operations
 * Áp dụng Generic để có thể tái sử dụng cho nhiều loại đối tượng
 * 
 * @param <T> Kiểu dữ liệu của đối tượng cần quản lý
 */
public interface IManager<T> {
    
    /**
     * Thêm một item mới
     * @param item Item cần thêm
     * @return true nếu thêm thành công, false nếu thất bại
     */
    boolean add(T item);
    
    /**
     * Cập nhật một item đã tồn tại
     * @param id ID của item cần cập nhật
     * @param item Dữ liệu mới
     * @return true nếu cập nhật thành công, false nếu không tìm thấy
     */
    boolean update(String id, T item);
    
    /**
     * Xóa một item
     * @param id ID của item cần xóa
     * @return true nếu xóa thành công, false nếu không tìm thấy
     */
    boolean delete(String id);
    
    /**
     * Tìm item theo ID
     * @param id ID cần tìm
     * @return Item tìm được, hoặc null nếu không tìm thấy
     */
    T findById(String id);
    
    /**
     * Lấy tất cả items
     * @return ArrayList chứa tất cả items
     */
    ArrayList<T> getAll();
}

