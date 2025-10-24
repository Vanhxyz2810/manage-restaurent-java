package manager;

import model.Dish;
import interfaces.IManager;
import interfaces.ISearchable;
import interfaces.IDataSerializer;
import utils.FileManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * MenuManager - Quản lý thực đơn
 * Sử dụng HashMap<String, Dish> cho fast lookup (Collection Framework)
 * Implement các interfaces: IManager, ISearchable, IDataSerializer
 */
public class MenuManager implements IManager<Dish>, ISearchable<Dish>, IDataSerializer {
    
    // Collection Framework: HashMap để lưu trữ dishes
    private HashMap<String, Dish> dishes;
    
    // FileManager để xử lý File I/O
    private FileManager<Dish> fileManager;
    
    // File path mặc định
    private static final String DEFAULT_FILE = "data/dishes.dat";
    
    /**
     * Constructor
     */
    public MenuManager() {
        this.dishes = new HashMap<>();
        this.fileManager = new FileManager<>();
    }
    
    /**
     * Thêm món mới vào thực đơn
     * @param dish Món ăn cần thêm
     * @return true nếu thêm thành công, false nếu món đã tồn tại
     */
    @Override
    public boolean add(Dish dish) {
        if (dish == null || dish.getDishId() == null) {
            return false;
        }
        
        // Kiểm tra món đã tồn tại chưa
        if (dishes.containsKey(dish.getDishId())) {
            return false; // Món đã tồn tại
        }
        
        dishes.put(dish.getDishId(), dish);
        return true;
    }
    
    /**
     * Cập nhật thông tin món ăn
     * @param id Mã món cần cập nhật
     * @param dish Thông tin mới
     * @return true nếu cập nhật thành công, false nếu không tìm thấy
     */
    @Override
    public boolean update(String id, Dish dish) {
        if (id == null || dish == null) {
            return false;
        }
        
        if (!dishes.containsKey(id)) {
            return false; // Không tìm thấy món
        }
        
        dishes.put(id, dish);
        return true;
    }
    
    /**
     * Xóa món khỏi thực đơn
     * @param id Mã món cần xóa
     * @return true nếu xóa thành công, false nếu không tìm thấy
     */
    @Override
    public boolean delete(String id) {
        if (id == null) {
            return false;
        }
        
        return dishes.remove(id) != null;
    }
    
    /**
     * Tìm món theo ID
     * @param id Mã món cần tìm
     * @return Món ăn tìm được, hoặc null nếu không tìm thấy
     */
    @Override
    public Dish findById(String id) {
        return dishes.get(id);
    }
    
    /**
     * Lấy tất cả món ăn
     * @return ArrayList chứa tất cả món ăn
     */
    @Override
    public ArrayList<Dish> getAll() {
        return new ArrayList<>(dishes.values());
    }
    
    /**
     * Tìm kiếm món theo từ khóa (tìm trong tên món)
     * @param keyword Từ khóa cần tìm
     * @return ArrayList chứa các món tìm được
     */
    @Override
    public ArrayList<Dish> search(String keyword) {
        ArrayList<Dish> result = new ArrayList<>();
        
        if (keyword == null || keyword.trim().isEmpty()) {
            return result;
        }
        
        String lowerKeyword = keyword.toLowerCase().trim();
        
        for (Dish dish : dishes.values()) {
            if (dish.getName().toLowerCase().contains(lowerKeyword)) {
                result.add(dish);
            }
        }
        
        return result;
    }
    
    /**
     * Tìm kiếm món theo tên
     * @param name Tên món cần tìm
     * @return ArrayList chứa các món tìm được
     */
    public ArrayList<Dish> searchByName(String name) {
        return search(name);
    }
    
    /**
     * Tìm món theo loại (category)
     * @param category Loại món (Khai vị, Món chính, Tráng miệng, Đồ uống)
     * @return ArrayList chứa các món thuộc loại đó
     */
    public ArrayList<Dish> searchByCategory(String category) {
        ArrayList<Dish> result = new ArrayList<>();
        
        if (category == null || category.trim().isEmpty()) {
            return result;
        }
        
        String lowerCategory = category.toLowerCase().trim();
        
        for (Dish dish : dishes.values()) {
            if (dish.getCategory().toLowerCase().equals(lowerCategory)) {
                result.add(dish);
            }
        }
        
        return result;
    }
    
    /**
     * Lọc món theo khoảng giá
     * @param minPrice Giá tối thiểu
     * @param maxPrice Giá tối đa
     * @return ArrayList chứa các món trong khoảng giá
     */
    public ArrayList<Dish> filterByPriceRange(double minPrice, double maxPrice) {
        ArrayList<Dish> result = new ArrayList<>();
        
        for (Dish dish : dishes.values()) {
            double price = dish.getPrice();
            if (price >= minPrice && price <= maxPrice) {
                result.add(dish);
            }
        }
        
        return result;
    }
    
    /**
     * Đếm số lượng món trong thực đơn
     * @return Số lượng món
     */
    public int count() {
        return dishes.size();
    }
    
    /**
     * Kiểm tra thực đơn có trống không
     * @return true nếu trống
     */
    public boolean isEmpty() {
        return dishes.isEmpty();
    }
    
    /**
     * Xóa tất cả món
     */
    public void clear() {
        dishes.clear();
    }
    
    /**
     * Lưu dữ liệu vào file
     * @param filename Tên file
     * @throws IOException Nếu có lỗi khi ghi file
     */
    @Override
    public void saveToFile(String filename) throws IOException {
        fileManager.saveToFile(dishes.values(), filename);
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
        ArrayList<Dish> loadedDishes = fileManager.loadFromFile(filename);
        
        // Clear dữ liệu hiện tại và load dữ liệu mới
        dishes.clear();
        for (Dish dish : loadedDishes) {
            dishes.put(dish.getDishId(), dish);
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
     * Tạo ID tự động cho món mới
     * @return ID mới (D001, D002, ...)
     */
    public String generateNewId() {
        int maxId = 0;
        
        for (String id : dishes.keySet()) {
            if (id.startsWith("D")) {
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
        
        return String.format("D%03d", maxId + 1);
    }
}

