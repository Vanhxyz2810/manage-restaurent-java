package interfaces;

import java.io.IOException;

/**
 * Interface IDataSerializer
 * Định nghĩa các phương thức để lưu và đọc dữ liệu từ file
 * Hỗ trợ File I/O operations
 */
public interface IDataSerializer {
    
    /**
     * Lưu dữ liệu vào file
     * @param filename Tên file cần lưu
     * @throws IOException Nếu có lỗi khi ghi file
     */
    void saveToFile(String filename) throws IOException;
    
    /**
     * Đọc dữ liệu từ file
     * @param filename Tên file cần đọc
     * @throws IOException Nếu có lỗi khi đọc file
     * @throws ClassNotFoundException Nếu không tìm thấy class khi deserialize
     */
    void loadFromFile(String filename) throws IOException, ClassNotFoundException;
}

