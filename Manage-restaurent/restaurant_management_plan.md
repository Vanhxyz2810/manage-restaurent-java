# KIẾN TRÚC VÀ KẾ HOẠCH PHẦN MỀM QUẢN LÝ NHÀ HÀNG

## 1. TỔNG QUAN DỰ ÁN

### Mục tiêu
Xây dựng phần mềm quản lý nhà hàng với đầy đủ chức năng quản lý thực đơn, bàn ăn, order và hóa đơn, tìm kiếm và thống kê.

### Yêu cầu kỹ thuật bắt buộc
- ✅ Encapsulation (Đóng gói)
- ✅ Interface
- ✅ Generic Class
- ✅ Collection Framework (HashMap, ArrayList)
- ✅ File I/O (Text hoặc Binary)

---

## 2. KIẾN TRÚC TỔNG THỂ

### 2.1 Mô hình phân lớp (Layered Architecture)

```
┌─────────────────────────────────────┐
│     PRESENTATION LAYER (GUI)        │
│  - Java Swing Components            │
│  - JFrame, JPanel, JTable           │
│  - Event Listeners                  │
└─────────────────────────────────────┘
              ↕
┌─────────────────────────────────────┐
│     BUSINESS LOGIC LAYER            │
│  - RestaurantManager                │
│  - MenuManager                      │
│  - TableManager                     │
│  - OrderManager                     │
│  - StatisticsManager                │
└─────────────────────────────────────┘
              ↕
┌─────────────────────────────────────┐
│     DATA ACCESS LAYER               │
│  - FileManager<T> (Generic)         │
│  - DataSerializer Interface         │
└─────────────────────────────────────┘
              ↕
┌─────────────────────────────────────┐
│     DATA STORAGE                    │
│  - dishes.dat                       │
│  - tables.dat                       │
│  - orders.dat                       │
│  - invoices.dat                     │
└─────────────────────────────────────┘
```

---

## 3. THIẾT KẾ CHI TIẾT CÁC THÀNH PHẦN

### 3.1 MODEL LAYER (Encapsulation)

#### 3.1.1 Class Dish (Món ăn)
```java
public class Dish implements Serializable {
    // Private fields (Encapsulation)
    private String dishId;        // Mã món
    private String name;          // Tên món
    private String category;      // Loại món (Khai vị, Món chính, Tráng miệng, Đồ uống)
    private double price;         // Giá
    
    // Constructor, Getters, Setters
    // toString(), equals(), hashCode()
}
```

#### 3.1.2 Class Table (Bàn ăn)
```java
public class Table implements Serializable {
    private String tableId;       // Mã bàn
    private int capacity;         // Số chỗ ngồi
    private TableStatus status;   // Trạng thái (enum)
    
    // Enum cho trạng thái
    public enum TableStatus {
        AVAILABLE,    // Trống
        OCCUPIED      // Đang phục vụ
    }
}
```

#### 3.1.3 Class OrderItem (Món trong order)
```java
public class OrderItem implements Serializable {
    private Dish dish;            // Món ăn
    private int quantity;         // Số lượng
    
    // Method tính tổng tiền
    public double getSubtotal() {
        return dish.getPrice() * quantity;
    }
}
```

#### 3.1.4 Class Order (Đơn hàng)
```java
public class Order implements Serializable {
    private String orderId;       // Mã order
    private String tableId;       // Mã bàn
    private LocalDateTime orderTime; // Thời gian
    private ArrayList<OrderItem> items; // Danh sách món
    private OrderStatus status;   // Trạng thái
    
    public enum OrderStatus {
        PENDING,      // Đang xử lý
        COMPLETED     // Hoàn thành
    }
    
    // Method tính tổng tiền order
    public double getTotalAmount();
}
```

#### 3.1.5 Class Invoice (Hóa đơn)
```java
public class Invoice implements Serializable {
    private String invoiceId;     // Mã hóa đơn
    private String orderId;       // Mã order
    private LocalDateTime paymentTime; // Thời gian thanh toán
    private double totalAmount;   // Tổng tiền
    private PaymentMethod paymentMethod; // Hình thức thanh toán
    
    public enum PaymentMethod {
        CASH,         // Tiền mặt
        CARD,         // Thẻ
        TRANSFER      // Chuyển khoản
    }
}
```

---

### 3.2 INTERFACE LAYER

#### 3.2.1 Interface IManager<T> (Generic Interface)
```java
public interface IManager<T> {
    boolean add(T item);
    boolean update(String id, T item);
    boolean delete(String id);
    T findById(String id);
    ArrayList<T> getAll();
}
```

#### 3.2.2 Interface ISearchable<T>
```java
public interface ISearchable<T> {
    ArrayList<T> search(String keyword);
}
```

#### 3.2.3 Interface IDataSerializer
```java
public interface IDataSerializer {
    void saveToFile(String filename) throws IOException;
    void loadFromFile(String filename) throws IOException, ClassNotFoundException;
}
```

---

### 3.3 MANAGER LAYER (Business Logic)

#### 3.3.1 MenuManager
```java
public class MenuManager implements IManager<Dish>, ISearchable<Dish>, IDataSerializer {
    // Collection Framework
    private HashMap<String, Dish> dishes;  // Key: dishId, Value: Dish
    
    // Implementations
    - add(Dish dish)
    - update(String dishId, Dish dish)
    - delete(String dishId)
    - findById(String dishId)
    - getAll()
    - searchByName(String name)
    - searchByCategory(String category)
    - saveToFile() / loadFromFile()
}
```

#### 3.3.2 TableManager
```java
public class TableManager implements IManager<Table>, IDataSerializer {
    private HashMap<String, Table> tables;
    
    // Additional methods
    - getAvailableTables()
    - occupyTable(String tableId)
    - releaseTable(String tableId)
}
```

#### 3.3.3 OrderManager
```java
public class OrderManager implements IManager<Order>, IDataSerializer {
    private HashMap<String, Order> orders;
    
    // Additional methods
    - createOrder(String tableId)
    - addItemToOrder(String orderId, OrderItem item)
    - removeItemFromOrder(String orderId, String dishId)
    - completeOrder(String orderId)
    - getPendingOrders()
}
```

#### 3.3.4 InvoiceManager
```java
public class InvoiceManager implements IManager<Invoice>, IDataSerializer {
    private ArrayList<Invoice> invoices;
    
    // Additional methods
    - generateInvoice(Order order, PaymentMethod method)
    - getInvoicesByDate(LocalDate date)
    - getInvoicesByMonth(int month, int year)
}
```

#### 3.3.5 StatisticsManager
```java
public class StatisticsManager {
    private MenuManager menuManager;
    private InvoiceManager invoiceManager;
    
    // Statistics methods
    - getTopSellingDishes(int limit)
    - getRevenueByDay(LocalDate date)
    - getRevenueByMonth(int month, int year)
    - getRevenueByDateRange(LocalDate from, LocalDate to)
    - getDishSalesCount(String dishId)
}
```

---

### 3.4 GENERIC CLASS (FileManager)

```java
public class FileManager<T extends Serializable> {
    // Generic method để lưu bất kỳ Collection nào
    public void saveToFile(Collection<T> data, String filename) throws IOException {
        // Binary serialization
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(filename))) {
            oos.writeObject(new ArrayList<>(data));
        }
    }
    
    // Generic method để đọc dữ liệu
    public ArrayList<T> loadFromFile(String filename) 
            throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(filename))) {
            return (ArrayList<T>) ois.readObject();
        }
    }
}
```

---

## 4. KẾ HOẠCH THỰC HIỆN

### PHASE 1: Xây dựng nền tảng (3-4 ngày)

#### Bước 1.1: Tạo cấu trúc project
```
restaurant-management/
├── src/
│   ├── model/
│   │   ├── Dish.java
│   │   ├── Table.java
│   │   ├── OrderItem.java
│   │   ├── Order.java
│   │   └── Invoice.java
│   ├── interfaces/
│   │   ├── IManager.java
│   │   ├── ISearchable.java
│   │   └── IDataSerializer.java
│   ├── manager/
│   │   ├── MenuManager.java
│   │   ├── TableManager.java
│   │   ├── OrderManager.java
│   │   ├── InvoiceManager.java
│   │   └── StatisticsManager.java
│   ├── utils/
│   │   ├── FileManager.java
│   │   ├── InputValidator.java
│   │   └── DateTimeUtil.java
│   ├── ui/
│   │   └── ConsoleUI.java
│   └── Main.java
├── data/
│   ├── dishes.dat
│   ├── tables.dat
│   ├── orders.dat
│   └── invoices.dat
└── README.md
```

#### Bước 1.2: Implement Model Classes
- [ ] Tạo class Dish với đầy đủ encapsulation
- [ ] Tạo class Table với enum TableStatus
- [ ] Tạo class OrderItem
- [ ] Tạo class Order với ArrayList<OrderItem>
- [ ] Tạo class Invoice
- [ ] Implement Serializable cho tất cả model classes

#### Bước 1.3: Implement Interfaces
- [ ] Tạo IManager<T> generic interface
- [ ] Tạo ISearchable<T> interface
- [ ] Tạo IDataSerializer interface

---

### PHASE 2: Business Logic Layer (4-5 ngày)

#### Bước 2.1: MenuManager
- [ ] Implement IManager<Dish>
- [ ] Implement ISearchable<Dish>
- [ ] Sử dụng HashMap<String, Dish> để lưu trữ
- [ ] Implement CRUD operations
- [ ] Implement search by name và category
- [ ] Implement file I/O

#### Bước 2.2: TableManager
- [ ] Implement IManager<Table>
- [ ] Sử dụng HashMap<String, Table>
- [ ] Quản lý trạng thái bàn
- [ ] Implement file I/O

#### Bước 2.3: OrderManager
- [ ] Implement IManager<Order>
- [ ] Sử dụng HashMap<String, Order>
- [ ] Quản lý items trong order
- [ ] Tính tổng tiền order
- [ ] Implement file I/O

#### Bước 2.4: InvoiceManager
- [ ] Implement IManager<Invoice>
- [ ] Sử dụng ArrayList<Invoice>
- [ ] Generate invoice từ order
- [ ] Quản lý payment methods
- [ ] Implement file I/O

#### Bước 2.5: StatisticsManager
- [ ] Thống kê món bán chạy
- [ ] Thống kê doanh thu theo ngày
- [ ] Thống kê doanh thu theo tháng
- [ ] Tính toán từ data của InvoiceManager và OrderManager

---

### PHASE 3: Generic và File I/O (2-3 ngày)

#### Bước 3.1: FileManager<T> Generic Class
- [ ] Tạo generic class FileManager<T extends Serializable>
- [ ] Implement saveToFile() method
- [ ] Implement loadFromFile() method
- [ ] Test với các loại dữ liệu khác nhau

#### Bước 3.2: Integrate File I/O
- [ ] Tích hợp FileManager vào các Manager classes
- [ ] Auto-save khi thêm/sửa/xóa
- [ ] Auto-load khi khởi động ứng dụng
- [ ] Xử lý exceptions

---

### PHASE 4: User Interface - Java Swing GUI (4-5 ngày)

#### Bước 4.1: Main Window (JFrame)
```
┌─────────────────────────────────────────────────┐
│  Phần mềm Quản lý Nhà hàng            [_][□][X] │
├─────────────────────────────────────────────────┤
│ ┌─────────────┐ ┌───────────────────────────┐  │
│ │  MENU       │ │                           │  │
│ │             │ │                           │  │
│ │ Thực đơn    │ │      CONTENT PANEL        │  │
│ │ Bàn ăn      │ │   (Hiển thị các panel     │  │
│ │ Order       │ │    tương ứng với menu)    │  │
│ │ Thanh toán  │ │                           │  │
│ │ Tìm kiếm    │ │                           │  │
│ │ Thống kê    │ │                           │  │
│ └─────────────┘ └───────────────────────────┘  │
└─────────────────────────────────────────────────┘
```

**Components:**
- `MainFrame extends JFrame`: Cửa sổ chính
- `MenuPanel extends JPanel`: Menu bên trái (JList hoặc JButton)
- `ContentPanel extends JPanel`: CardLayout để switch giữa các panels

#### Bước 4.2: Menu Management Panel
```
┌───────────────────────────────────────────────┐
│  QUẢN LÝ THỰC ĐƠN                             │
├───────────────────────────────────────────────┤
│  [Thêm món] [Sửa] [Xóa] [Làm mới]            │
├───────────────────────────────────────────────┤
│  ┌─────────────────────────────────────────┐ │
│  │ Mã món | Tên món    | Loại | Giá       │ │
│  │ ─────────────────────────────────────── │ │
│  │ D001   | Phở bò     | MC   | 50,000    │ │
│  │ D002   | Bún chả    | MC   | 45,000    │ │
│  │ D003   | Trà đá     | DU   | 5,000     │ │
│  │ ...    | ...        | ...  | ...       │ │
│  └─────────────────────────────────────────┘ │
└───────────────────────────────────────────────┘
```

**Components:**
- `MenuManagementPanel extends JPanel`
- `JTable` với `DefaultTableModel` để hiển thị danh sách món
- `JButton`: Thêm, Sửa, Xóa, Làm mới
- `AddDishDialog extends JDialog`: Form nhập thông tin món mới
- `EditDishDialog extends JDialog`: Form sửa thông tin món

#### Bước 4.3: Table Management Panel
```
┌───────────────────────────────────────────────┐
│  QUẢN LÝ BÀN ĂN                               │
├───────────────────────────────────────────────┤
│  [Làm mới]                                    │
├───────────────────────────────────────────────┤
│  ┌───────┐ ┌───────┐ ┌───────┐ ┌───────┐    │
│  │ BÀN 1 │ │ BÀN 2 │ │ BÀN 3 │ │ BÀN 4 │    │
│  │ 4 chỗ │ │ 2 chỗ │ │ 6 chỗ │ │ 4 chỗ │    │
│  │ TRỐNG │ │ PHỤC  │ │ TRỐNG │ │ PHỤC  │    │
│  │       │ │  VỤ   │ │       │ │  VỤ   │    │
│  └───────┘ └───────┘ └───────┘ └───────┘    │
│                                               │
│  ┌───────┐ ┌───────┐ ┌───────┐ ┌───────┐    │
│  │ BÀN 5 │ │ BÀN 6 │ │ BÀN 7 │ │ BÀN 8 │    │
│  │ ...   │ │ ...   │ │ ...   │ │ ...   │    │
│  └───────┘ └───────┘ └───────┘ └───────┘    │
└───────────────────────────────────────────────┘
```

**Components:**
- `TableManagementPanel extends JPanel` với `GridLayout`
- Mỗi bàn là một `TableButton extends JButton`
- Màu khác nhau cho trạng thái: Xanh (trống), Đỏ (đang phục vụ)
- Click để xem chi tiết / tạo order

#### Bước 4.4: Order Management Panel
```
┌───────────────────────────────────────────────┐
│  QUẢN LÝ ORDER - BÀN: T001                    │
├───────────────────────────────────────────────┤
│  Chọn món:                                    │
│  ┌─────────────────────┐ [Thêm vào order]    │
│  │ Phở bò - 50,000đ    │                     │
│  │ Bún chả - 45,000đ   │                     │
│  │ ...                 │                     │
│  └─────────────────────┘                     │
│                                               │
│  Món đã gọi:                                  │
│  ┌────────────────────────────────────────┐  │
│  │ Món ăn     | SL | Đơn giá | Thành tiền │  │
│  │ ──────────────────────────────────────  │  │
│  │ Phở bò     | 2  | 50,000  | 100,000    │  │
│  │ Trà đá     | 3  | 5,000   | 15,000     │  │
│  └────────────────────────────────────────┘  │
│                                               │
│  Tổng cộng: 115,000đ                          │
│  [Xóa món] [Hoàn thành order]                 │
└───────────────────────────────────────────────┘
```

**Components:**
- `OrderManagementPanel extends JPanel`
- `JComboBox<Dish>` hoặc `JList<Dish>`: Chọn món từ menu
- `JSpinner`: Nhập số lượng
- `JTable`: Hiển thị items trong order
- `JLabel`: Tổng tiền (tự động update)
- `JButton`: Thêm, Xóa, Hoàn thành

#### Bước 4.5: Payment Panel
```
┌───────────────────────────────────────────────┐
│  THANH TOÁN                                   │
├───────────────────────────────────────────────┤
│  Chọn order cần thanh toán:                   │
│  ┌────────────────────────────────────────┐  │
│  │ Mã Order | Bàn  | Tổng tiền | Thời gian│  │
│  │ ────────────────────────────────────────│  │
│  │ O001     | T001 | 115,000   | 12:30    │  │
│  │ O002     | T005 | 250,000   | 13:15    │  │
│  └────────────────────────────────────────┘  │
│                                               │
│  Chi tiết order: [Hiển thị khi chọn]         │
│  ┌────────────────────────────────────────┐  │
│  │ Phở bò x2 = 100,000đ                   │  │
│  │ Trà đá x3 = 15,000đ                    │  │
│  │ ───────────────────────                │  │
│  │ Tổng: 115,000đ                         │  │
│  └────────────────────────────────────────┘  │
│                                               │
│  Phương thức thanh toán:                      │
│  ⚪ Tiền mặt  ⚪ Thẻ  ⚪ Chuyển khoản          │
│                                               │
│  [In hóa đơn] [Thanh toán]                    │
└───────────────────────────────────────────────┘
```

**Components:**
- `PaymentPanel extends JPanel`
- `JTable`: Danh sách orders chờ thanh toán
- `JTextArea`: Hiển thị chi tiết order
- `ButtonGroup` + `JRadioButton`: Chọn phương thức thanh toán
- `JButton`: In hóa đơn, Thanh toán

#### Bước 4.6: Search Panel
```
┌───────────────────────────────────────────────┐
│  TÌM KIẾM                                     │
├───────────────────────────────────────────────┤
│  Tìm kiếm món ăn:                             │
│  Tên món: [_________________] [Tìm]           │
│  Loại:    [Tất cả ▼]          [Tìm]           │
│                                               │
│  Kết quả:                                     │
│  ┌─────────────────────────────────────────┐ │
│  │ Mã món | Tên món    | Loại | Giá       │ │
│  │ ─────────────────────────────────────── │ │
│  │ D001   | Phở bò     | MC   | 50,000    │ │
│  │ D015   | Phở gà     | MC   | 45,000    │ │
│  └─────────────────────────────────────────┘ │
└───────────────────────────────────────────────┘
```

**Components:**
- `SearchPanel extends JPanel`
- `JTextField`: Tìm theo tên
- `JComboBox`: Tìm theo loại
- `JButton`: Nút tìm kiếm
- `JTable`: Hiển thị kết quả

#### Bước 4.7: Statistics Panel
```
┌───────────────────────────────────────────────┐
│  THỐNG KÊ                                     │
├───────────────────────────────────────────────┤
│  ┌──────────────────┐ ┌──────────────────┐   │
│  │ TOP MÓN BÁN CHẠY │ │ DOANH THU        │   │
│  ├──────────────────┤ ├──────────────────┤   │
│  │ 1. Phở bò: 45    │ │ Hôm nay:         │   │
│  │ 2. Bún chả: 32   │ │  1,500,000đ      │   │
│  │ 3. Cơm tấm: 28   │ │                  │   │
│  │ 4. Trà đá: 25    │ │ Tháng này:       │   │
│  │ 5. Cafe: 20      │ │  45,000,000đ     │   │
│  └──────────────────┘ └──────────────────┘   │
│                                               │
│  Doanh thu theo ngày:                         │
│  Từ: [__/__/____] Đến: [__/__/____] [Xem]    │
│  ┌─────────────────────────────────────────┐ │
│  │ Ngày       | Số hóa đơn | Doanh thu    │ │
│  │ ──────────────────────────────────────  │ │
│  │ 23/10/2025 | 25         | 1,500,000    │ │
│  └─────────────────────────────────────────┘ │
└───────────────────────────────────────────────┘
```

**Components:**
- `StatisticsPanel extends JPanel`
- `JList`: Top món bán chạy
- `JLabel`: Hiển thị doanh thu
- `JDateChooser` hoặc `JTextField`: Chọn khoảng thời gian
- `JTable`: Doanh thu theo ngày

#### Bước 4.8: Dialog Classes

**AddDishDialog:**
```java
public class AddDishDialog extends JDialog {
    private JTextField txtDishId;
    private JTextField txtName;
    private JComboBox<String> cboCategory;
    private JTextField txtPrice;
    private JButton btnSave, btnCancel;
}
```

**EditDishDialog:**
```java
public class EditDishDialog extends JDialog {
    // Tương tự AddDishDialog nhưng có sẵn dữ liệu
}
```

**InvoiceDialog:**
```java
public class InvoiceDialog extends JDialog {
    private JTextArea txtInvoiceContent;
    private JButton btnPrint, btnClose;
}
```

#### Bước 4.9: Implementation Checklist
- [ ] Tạo MainFrame với MenuBar/Sidebar
- [ ] Implement CardLayout để switch panels
- [ ] Tạo MenuManagementPanel với JTable
- [ ] Tạo TableManagementPanel với GridLayout
- [ ] Tạo OrderManagementPanel
- [ ] Tạo PaymentPanel
- [ ] Tạo SearchPanel
- [ ] Tạo StatisticsPanel
- [ ] Tạo các Dialog forms
- [ ] Add ActionListeners cho buttons
- [ ] Add TableSelectionListener cho JTables
- [ ] Implement validation cho input fields
- [ ] Add icons cho buttons (optional)
- [ ] Implement refresh data methods

#### Bước 4.10: Event Handling
```java
// Example: Button click event
btnAddDish.addActionListener(e -> {
    AddDishDialog dialog = new AddDishDialog(mainFrame);
    dialog.setVisible(true);
    if (dialog.isConfirmed()) {
        Dish newDish = dialog.getDish();
        menuManager.add(newDish);
        refreshTable();
        JOptionPane.showMessageDialog(this, 
            "Thêm món thành công!", 
            "Thông báo", 
            JOptionPane.INFORMATION_MESSAGE);
    }
});

// Example: Table selection event
tableList.addListSelectionListener(e -> {
    if (!e.getValueIsAdjusting()) {
        int selectedRow = tableList.getSelectedRow();
        if (selectedRow >= 0) {
            String dishId = (String) tableModel.getValueAt(selectedRow, 0);
            Dish dish = menuManager.findById(dishId);
            // Display details...
        }
    }
});
```

---

### PHASE 5: Testing và Hoàn thiện (2-3 ngày)

#### Bước 5.1: Unit Testing
- [ ] Test CRUD operations của từng Manager
- [ ] Test search functions
- [ ] Test statistics calculations
- [ ] Test file I/O operations

#### Bước 5.2: Integration Testing
- [ ] Test workflow: Tạo order → Thêm món → Thanh toán
- [ ] Test data persistence (save/load)
- [ ] Test edge cases

#### Bước 5.3: Sample Data
- [ ] Tạo dữ liệu mẫu cho dishes
- [ ] Tạo dữ liệu mẫu cho tables
- [ ] Tạo một số orders và invoices mẫu

#### Bước 5.4: Documentation
- [ ] Comment đầy đủ cho các class
- [ ] Viết README.md hướng dẫn sử dụng
- [ ] Document các design patterns đã sử dụng

---

## 5. CHECKLIST YÊU CẦU KỸ THUẬT

### ✅ Encapsulation
- [ ] Tất cả fields trong model classes là private
- [ ] Có getter/setter methods
- [ ] Validation trong setter methods

### ✅ Interface
- [ ] IManager<T> interface
- [ ] ISearchable<T> interface
- [ ] IDataSerializer interface
- [ ] Các Manager classes implement interfaces

### ✅ Generic Class
- [ ] FileManager<T extends Serializable>
- [ ] Generic methods trong interfaces (IManager<T>)

### ✅ Collection Framework
- [ ] HashMap<String, Dish> trong MenuManager
- [ ] HashMap<String, Table> trong TableManager
- [ ] HashMap<String, Order> trong OrderManager
- [ ] ArrayList<Invoice> trong InvoiceManager
- [ ] ArrayList<OrderItem> trong Order class

### ✅ File I/O
- [ ] Save dữ liệu ra file binary (.dat)
- [ ] Load dữ liệu từ file
- [ ] Sử dụng Serialization
- [ ] Handle IOException và ClassNotFoundException

---

## 6. DEMO SCENARIOS (Để test)

### Scenario 1: Tạo order mới
1. Xem danh sách bàn trống
2. Chọn bàn để tạo order
3. Thêm món ăn vào order
4. Xem tổng tiền
5. Hoàn thành order

### Scenario 2: Thanh toán
1. Chọn order đã hoàn thành
2. Chọn phương thức thanh toán
3. In hóa đơn
4. Bàn chuyển về trạng thái trống

### Scenario 3: Thống kê
1. Xem top 5 món bán chạy
2. Xem doanh thu hôm nay
3. Xem doanh thu tháng này

---

## 7. LƯU Ý QUAN TRỌNG

### Code Quality
- Đặt tên biến, method có ý nghĩa
- Comment đầy đủ
- Xử lý exceptions properly
- Follow Java naming conventions

### Design Patterns được sử dụng
- **Singleton Pattern**: Có thể áp dụng cho các Manager classes
- **Factory Pattern**: Có thể dùng để tạo objects
- **Repository Pattern**: Manager classes hoạt động như repositories

### Best Practices
- Không hardcode giá trị
- Sử dụng constants cho các giá trị cố định
- Separate concerns (UI, Business Logic, Data Access)
- DRY (Don't Repeat Yourself)

---

## 8. TIMELINE DỰ KIẾN

```
Tuần 1: Phase 1 + 2 (Model + Business Logic)
Tuần 2: Phase 3 + 4 (File I/O + UI)
Tuần 3: Phase 5 (Testing + Documentation)
```

**Tổng thời gian**: 2-3 tuần (14-21 ngày)

---

## 9. KẾT QUẢ MONG ĐỢI

Sau khi hoàn thành, bạn sẽ có:
- ✅ Ứng dụng console hoàn chỉnh
- ✅ Đáp ứng đủ yêu cầu chức năng
- ✅ Đáp ứng đủ yêu cầu kỹ thuật
- ✅ Code clean, dễ hiểu, có comment
- ✅ Data persistence (lưu trữ file)
- ✅ Demo được các scenarios chính

---

## 10. ĐIỂM NỔI BẬT CỦA THIẾT KẾ

1. **Encapsulation**: Tất cả model classes đều có fields private với getter/setter
2. **Interface**: 3 interfaces chính để đảm bảo contract
3. **Generic**: FileManager<T> và IManager<T> sử dụng generics
4. **Collections**: HashMap cho fast lookup, ArrayList cho ordered data
5. **File I/O**: Binary serialization để lưu trữ objects
6. **Separation of Concerns**: UI - Business Logic - Data Access tách biệt
7. **Scalability**: Dễ dàng thêm features mới

---

**Good luck với đồ án của bạn! 🚀**