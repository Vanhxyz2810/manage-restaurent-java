# Memory - Dự án Quản lý Nhà hàng

## Thông tin Dự án
- **Tên dự án**: Restaurant Management System
- **Ngôn ngữ**: Java
- **IDE**: Visual Studio Code
- **Ngày bắt đầu**: 23/10/2025
- **Ngày hoàn thành**: 23/10/2025
- **Trạng thái**: ✅ HOÀN THÀNH

## Yêu cầu Kỹ thuật Bắt buộc
1. ✅ Encapsulation (Đóng gói) - Hoàn thành
2. ✅ Interface - Hoàn thành
3. ✅ Generic Class - Hoàn thành
4. ✅ Collection Framework (HashMap, ArrayList) - Hoàn thành
5. ✅ File I/O (Binary Serialization) - Hoàn thành

## Kiến trúc
- **Mô hình**: Layered Architecture (3 layers)
  - Presentation Layer: Java Swing GUI
  - Business Logic Layer: Manager classes
  - Data Access Layer: FileManager<T> generic class

## Các Components Đã Implement

### 1. Model Classes (5 classes)
- ✅ Dish.java - Món ăn
- ✅ Table.java - Bàn ăn (với enum TableStatus)
- ✅ OrderItem.java - Món trong order
- ✅ Order.java - Đơn hàng (với enum OrderStatus)
- ✅ Invoice.java - Hóa đơn (với enum PaymentMethod)

### 2. Interfaces (3 interfaces)
- ✅ IManager<T> - Generic interface cho CRUD
- ✅ ISearchable<T> - Generic interface cho search
- ✅ IDataSerializer - Interface cho File I/O

### 3. Manager Classes (5 classes)
- ✅ MenuManager - Quản lý thực đơn (HashMap<String, Dish>)
- ✅ TableManager - Quản lý bàn ăn (HashMap<String, Table>)
- ✅ OrderManager - Quản lý orders (HashMap<String, Order>)
- ✅ InvoiceManager - Quản lý hóa đơn (ArrayList<Invoice>)
- ✅ StatisticsManager - Thống kê doanh thu

### 4. Utils (2 classes)
- ✅ FileManager<T> - Generic class cho File I/O
- ✅ SampleDataGenerator - Tạo dữ liệu mẫu

### 5. UI Components (7 classes)
- ✅ MainFrame - Cửa sổ chính
- ✅ MenuManagementPanel - Quản lý thực đơn
- ✅ TableManagementPanel - Quản lý bàn ăn
- ✅ OrderManagementPanel - Quản lý order
- ✅ PaymentPanel - Thanh toán
- ✅ SearchPanel - Tìm kiếm món ăn
- ✅ StatisticsPanel - Thống kê

### 6. Main Application
- ✅ Main.java - Entry point
  
## Quyết định Thiết kế

### Model Classes
- Tất cả model classes implement `Serializable` cho file I/O
- Sử dụng enum cho các trạng thái (TableStatus, OrderStatus, PaymentMethod)
- Private fields với getter/setter (Encapsulation)
- Validation trong setter methods (price >= 0, quantity > 0)

### Manager Classes
- Sử dụng HashMap cho fast lookup O(1) (Dish, Table, Order)
- Sử dụng ArrayList cho ordered data (Invoice)
- Tất cả implement interfaces: IManager<T>, ISearchable<T>, IDataSerializer
- Auto-generate ID methods (D001, T001, O001, INV001)
- Auto-save/load functionality

### File Storage
- Binary serialization (.dat files)
- Lưu tại thư mục `data/`
- Files: dishes.dat, tables.dat, orders.dat, invoices.dat
- Exception handling cho File I/O

### UI Design
- BorderLayout cho MainFrame (Menu bên trái, Content bên phải)
- CardLayout cho switching panels
- Color coding: Xanh (Available), Đỏ (Occupied)
- Confirmation dialogs cho delete operations
- System Look and Feel

## Patterns Sử dụng
- **Repository Pattern**: Manager classes hoạt động như repositories
- **Generic Pattern**: FileManager<T>, IManager<T>, ISearchable<T>
- **MVC-like**: Model (model classes), View (UI panels), Controller (Managers)

## Tính năng Đã Implement

### Quản lý Thực đơn
- CRUD operations (Create, Read, Update, Delete)
- Search by name
- Search/filter by category
- Auto-generate dish ID

### Quản lý Bàn ăn
- Visual grid display
- Add/remove tables
- Toggle status (Available/Occupied)
- Color-coded status
- Count available/occupied tables

### Quản lý Order
- Create order for table
- Add/remove items
- Update quantities
- Calculate total automatically
- Complete order

### Thanh toán
- List pending orders
- Display order details
- 3 payment methods (Cash, Card, Transfer)
- Generate and print invoice
- Auto-release table after payment

### Tìm kiếm
- Search dishes by name
- Filter by category
- Display all dishes

### Thống kê
- Top 10 selling dishes
- Today revenue
- Month revenue
- Average invoice value
- Daily revenue (last 7 days)
- Custom date range

## Sample Data
- 20 món ăn mẫu (4 loại: Khai vị, Món chính, Tráng miệng, Đồ uống)
- 12 bàn ăn mẫu (capacity: 2, 4, 6, 8 chỗ)
- Chạy: `java -cp bin utils.SampleDataGenerator`

## Cách Chạy Ứng dụng

### Compile:
```bash
javac -encoding UTF-8 -d bin -cp bin src/*.java src/model/*.java src/interfaces/*.java src/utils/*.java src/manager/*.java src/ui/*.java
```

### Tạo dữ liệu mẫu (optional):
```bash
java -cp bin utils.SampleDataGenerator
```

### Run:
```bash
java -cp bin Main
```

## Lưu ý Quan trọng
- Java naming conventions
- Xử lý exceptions properly
- Comment đầy đủ bằng tiếng Việt
- Files under 300 LOC (phần lớn)
- Validation cho tất cả inputs
- Auto-save khi thêm/sửa/xóa
- Auto-load khi khởi động

## Testing Checklist
- ✅ Add/Edit/Delete dishes
- ✅ Add/Delete tables
- ✅ Create orders and add items
- ✅ Complete orders
- ✅ Payment with all methods
- ✅ Search dishes by name
- ✅ Filter by category
- ✅ View statistics
- ✅ Save/Load data persistence
- ✅ Exception handling

## Known Issues / Improvements
- Chưa có authentication/authorization
- Chưa có print preview cho hóa đơn
- Có thể thêm reports export (CSV, PDF)
- Có thể thêm database thay vì file storage
- UI có thể cải thiện với icons và themes

## Kết luận
Dự án đã hoàn thành đầy đủ các yêu cầu kỹ thuật:
- ✅ Encapsulation: Tất cả model classes
- ✅ Interface: 3 interfaces được sử dụng
- ✅ Generic Class: FileManager<T>, IManager<T>, ISearchable<T>
- ✅ Collection Framework: HashMap và ArrayList
- ✅ File I/O: Binary serialization với ObjectInputStream/ObjectOutputStream

**Trạng thái: READY FOR DEMO** 🎉

