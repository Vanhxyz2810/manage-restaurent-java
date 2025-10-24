package interfaces;

import java.util.ArrayList;

/**
 * Generic Interface ISearchable<T>
 * Định nghĩa khả năng tìm kiếm cho các đối tượng
 * Áp dụng Generic để linh hoạt với nhiều loại dữ liệu
 * 
 * @param <T> Kiểu dữ liệu của đối tượng cần tìm kiếm
 */
public interface ISearchable<T> {
    
    /**
     * Tìm kiếm theo từ khóa
     * @param keyword Từ khóa cần tìm
     * @return ArrayList chứa các kết quả tìm được
     */
    ArrayList<T> search(String keyword);
}

