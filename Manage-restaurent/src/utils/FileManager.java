package utils;

import java.io.*;
import java.util.ArrayList;
import java.util.Collection;

/**
 * Generic Class FileManager<T>
 * Quản lý việc lưu và đọc dữ liệu từ file
 * Sử dụng Binary Serialization
 * 
 * YÊU CẦU: T phải implements Serializable
 * 
 * @param <T> Kiểu dữ liệu cần lưu/đọc (phải extends Serializable)
 */
public class FileManager<T extends Serializable> {
    
    /**
     * Lưu một Collection vào file
     * Sử dụng ObjectOutputStream để serialize objects
     * 
     * @param data Collection chứa dữ liệu cần lưu
     * @param filename Tên file (đường dẫn)
     * @throws IOException Nếu có lỗi khi ghi file
     */
    public void saveToFile(Collection<T> data, String filename) throws IOException {
        // Tạo thư mục nếu chưa tồn tại
        File file = new File(filename);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }
        
        // Ghi dữ liệu vào file sử dụng ObjectOutputStream
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(filename))) {
            // Convert Collection thành ArrayList để dễ serialize
            oos.writeObject(new ArrayList<>(data));
        }
    }
    
    /**
     * Đọc dữ liệu từ file
     * Sử dụng ObjectInputStream để deserialize objects
     * 
     * @param filename Tên file (đường dẫn)
     * @return ArrayList chứa dữ liệu đã đọc
     * @throws IOException Nếu có lỗi khi đọc file
     * @throws ClassNotFoundException Nếu không tìm thấy class khi deserialize
     */
    @SuppressWarnings("unchecked")
    public ArrayList<T> loadFromFile(String filename) 
            throws IOException, ClassNotFoundException {
        // Kiểm tra file có tồn tại không
        File file = new File(filename);
        if (!file.exists()) {
            return new ArrayList<>(); // Trả về danh sách rỗng nếu file chưa tồn tại
        }
        
        // Đọc dữ liệu từ file sử dụng ObjectInputStream
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(filename))) {
            return (ArrayList<T>) ois.readObject();
        }
    }
    
    /**
     * Kiểm tra file có tồn tại không
     * @param filename Tên file cần kiểm tra
     * @return true nếu file tồn tại, false nếu không
     */
    public boolean fileExists(String filename) {
        return new File(filename).exists();
    }
    
    /**
     * Xóa file
     * @param filename Tên file cần xóa
     * @return true nếu xóa thành công, false nếu thất bại
     */
    public boolean deleteFile(String filename) {
        File file = new File(filename);
        return file.delete();
    }
    
    /**
     * Lấy kích thước file (bytes)
     * @param filename Tên file
     * @return Kích thước file, hoặc -1 nếu file không tồn tại
     */
    public long getFileSize(String filename) {
        File file = new File(filename);
        return file.exists() ? file.length() : -1;
    }
}

