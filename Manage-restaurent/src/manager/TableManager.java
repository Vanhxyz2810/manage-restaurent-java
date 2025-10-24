package manager;

import model.Table;
// import model.Table.TableStatus;
import interfaces.IManager;
import interfaces.IDataSerializer;
import utils.FileManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * TableManager - Quản lý bàn ăn
 * Sử dụng HashMap<String, Table> cho fast lookup (Collection Framework)
 * Implement các interfaces: IManager, IDataSerializer
 */
public class TableManager implements IManager<Table>, IDataSerializer {
    
    // Collection Framework: HashMap để lưu trữ tables
    private HashMap<String, Table> tables;
    
    // FileManager để xử lý File I/O
    private FileManager<Table> fileManager;
    
    // File path mặc định
    private static final String DEFAULT_FILE = "data/tables.dat";
    
    /**
     * Constructor
     */
    public TableManager() {
        this.tables = new HashMap<>();
        this.fileManager = new FileManager<>();
    }
    
    /**
     * Thêm bàn mới
     * @param table Bàn cần thêm
     * @return true nếu thêm thành công, false nếu bàn đã tồn tại
     */
    @Override
    public boolean add(Table table) {
        if (table == null || table.getTableId() == null) {
            return false;
        }
        
        if (tables.containsKey(table.getTableId())) {
            return false; // Bàn đã tồn tại
        }
        
        tables.put(table.getTableId(), table);
        return true;
    }
    
    /**
     * Cập nhật thông tin bàn
     * @param id Mã bàn cần cập nhật
     * @param table Thông tin mới
     * @return true nếu cập nhật thành công, false nếu không tìm thấy
     */
    @Override
    public boolean update(String id, Table table) {
        if (id == null || table == null) {
            return false;
        }
        
        if (!tables.containsKey(id)) {
            return false; // Không tìm thấy bàn
        }
        
        tables.put(id, table);
        return true;
    }
    
    /**
     * Xóa bàn
     * @param id Mã bàn cần xóa
     * @return true nếu xóa thành công, false nếu không tìm thấy
     */
    @Override
    public boolean delete(String id) {
        if (id == null) {
            return false;
        }
        
        return tables.remove(id) != null;
    }
    
    /**
     * Tìm bàn theo ID
     * @param id Mã bàn cần tìm
     * @return Bàn tìm được, hoặc null nếu không tìm thấy
     */
    @Override
    public Table findById(String id) {
        return tables.get(id);
    }
    
    /**
     * Lấy tất cả bàn
     * @return ArrayList chứa tất cả bàn
     */
    @Override
    public ArrayList<Table> getAll() {
        return new ArrayList<>(tables.values());
    }
    
    /**
     * Lấy danh sách bàn trống
     * @return ArrayList chứa các bàn trống
     */
    public ArrayList<Table> getAvailableTables() {
        ArrayList<Table> result = new ArrayList<>();
        
        for (Table table : tables.values()) {
            if (table.isAvailable()) {
                result.add(table);
            }
        }
        
        return result;
    }
    
    /**
     * Lấy danh sách bàn đang phục vụ
     * @return ArrayList chứa các bàn đang phục vụ
     */
    public ArrayList<Table> getOccupiedTables() {
        ArrayList<Table> result = new ArrayList<>();
        
        for (Table table : tables.values()) {
            if (!table.isAvailable()) {
                result.add(table);
            }
        }
        
        return result;
    }
    
    /**
     * Đặt bàn (chuyển sang trạng thái OCCUPIED)
     * @param tableId Mã bàn
     * @return true nếu thành công, false nếu bàn không tồn tại hoặc đang bận
     */
    public boolean occupyTable(String tableId) {
        Table table = tables.get(tableId);
        
        if (table == null) {
            return false; // Không tìm thấy bàn
        }
        
        if (!table.isAvailable()) {
            return false; // Bàn đang bận
        }
        
        table.occupy();
        return true;
    }
    
    /**
     * Giải phóng bàn (chuyển về trạng thái AVAILABLE)
     * @param tableId Mã bàn
     * @return true nếu thành công, false nếu bàn không tồn tại
     */
    public boolean releaseTable(String tableId) {
        Table table = tables.get(tableId);
        
        if (table == null) {
            return false; // Không tìm thấy bàn
        }
        
        table.release();
        return true;
    }
    
    /**
     * Kiểm tra bàn có trống không
     * @param tableId Mã bàn
     * @return true nếu bàn trống, false nếu bàn bận hoặc không tồn tại
     */
    public boolean isTableAvailable(String tableId) {
        Table table = tables.get(tableId);
        return table != null && table.isAvailable();
    }
    
    /**
     * Lọc bàn theo số chỗ ngồi
     * @param capacity Số chỗ ngồi
     * @return ArrayList chứa các bàn có số chỗ ngồi phù hợp
     */
    public ArrayList<Table> filterByCapacity(int capacity) {
        ArrayList<Table> result = new ArrayList<>();
        
        for (Table table : tables.values()) {
            if (table.getCapacity() >= capacity) {
                result.add(table);
            }
        }
        
        return result;
    }
    
    /**
     * Đếm số lượng bàn
     * @return Số lượng bàn
     */
    public int count() {
        return tables.size();
    }
    
    /**
     * Đếm số bàn trống
     * @return Số bàn trống
     */
    public int countAvailable() {
        return getAvailableTables().size();
    }
    
    /**
     * Đếm số bàn đang phục vụ
     * @return Số bàn đang phục vụ
     */
    public int countOccupied() {
        return getOccupiedTables().size();
    }
    
    /**
     * Lưu dữ liệu vào file
     * @param filename Tên file
     * @throws IOException Nếu có lỗi khi ghi file
     */
    @Override
    public void saveToFile(String filename) throws IOException {
        fileManager.saveToFile(tables.values(), filename);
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
        ArrayList<Table> loadedTables = fileManager.loadFromFile(filename);
        
        // Clear dữ liệu hiện tại và load dữ liệu mới
        tables.clear();
        for (Table table : loadedTables) {
            tables.put(table.getTableId(), table);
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
     * Tạo ID tự động cho bàn mới
     * @return ID mới (T001, T002, ...)
     */
    public String generateNewId() {
        int maxId = 0;
        
        for (String id : tables.keySet()) {
            if (id.startsWith("T")) {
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
        
        return String.format("T%03d", maxId + 1);
    }
}

