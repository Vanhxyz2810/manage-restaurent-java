# TODO - Dự án Quản lý Nhà hàng

## 🚀 PHASE 1: Xây dựng nền tảng (Đang làm)

### 1.1 Tạo cấu trúc project
- [ ] Tạo các package: model, interfaces, manager, utils, ui
- [ ] Tạo thư mục data để lưu trữ files

### 1.2 Implement Model Classes
- [ ] Tạo class Dish với đầy đủ encapsulation
- [ ] Tạo class Table với enum TableStatus
- [ ] Tạo class OrderItem
- [ ] Tạo class Order với ArrayList<OrderItem>
- [ ] Tạo class Invoice
- [ ] Implement Serializable cho tất cả model classes

### 1.3 Implement Interfaces
- [ ] Tạo IManager<T> generic interface
- [ ] Tạo ISearchable<T> interface
- [ ] Tạo IDataSerializer interface

---

## 📋 PHASE 2: Business Logic Layer (Chưa bắt đầu)

### 2.1 MenuManager
- [ ] Implement IManager<Dish>
- [ ] Implement ISearchable<Dish>
- [ ] Sử dụng HashMap<String, Dish> để lưu trữ
- [ ] Implement CRUD operations
- [ ] Implement search by name và category
- [ ] Implement file I/O

### 2.2 TableManager
- [ ] Implement IManager<Table>
- [ ] Sử dụng HashMap<String, Table>
- [ ] Quản lý trạng thái bàn
- [ ] Implement file I/O

### 2.3 OrderManager
- [ ] Implement IManager<Order>
- [ ] Sử dụng HashMap<String, Order>
- [ ] Quản lý items trong order
- [ ] Tính tổng tiền order
- [ ] Implement file I/O

### 2.4 InvoiceManager
- [ ] Implement IManager<Invoice>
- [ ] Sử dụng ArrayList<Invoice>
- [ ] Generate invoice từ order
- [ ] Quản lý payment methods
- [ ] Implement file I/O

### 2.5 StatisticsManager
- [ ] Thống kê món bán chạy
- [ ] Thống kê doanh thu theo ngày
- [ ] Thống kê doanh thu theo tháng
- [ ] Tính toán từ data của InvoiceManager và OrderManager

---

## 📦 PHASE 3: Generic và File I/O (Chưa bắt đầu)

### 3.1 FileManager<T> Generic Class
- [ ] Tạo generic class FileManager<T extends Serializable>
- [ ] Implement saveToFile() method
- [ ] Implement loadFromFile() method
- [ ] Test với các loại dữ liệu khác nhau

### 3.2 Integrate File I/O
- [ ] Tích hợp FileManager vào các Manager classes
- [ ] Auto-save khi thêm/sửa/xóa
- [ ] Auto-load khi khởi động ứng dụng
- [ ] Xử lý exceptions

---

## 🎨 PHASE 4: User Interface - Java Swing GUI (Chưa bắt đầu)

### 4.1 Main Window
- [ ] Tạo MainFrame với MenuBar/Sidebar
- [ ] Implement CardLayout để switch panels

### 4.2 Các Panel chức năng
- [ ] Tạo MenuManagementPanel với JTable
- [ ] Tạo TableManagementPanel với GridLayout
- [ ] Tạo OrderManagementPanel
- [ ] Tạo PaymentPanel
- [ ] Tạo SearchPanel
- [ ] Tạo StatisticsPanel

### 4.3 Dialogs
- [ ] Tạo AddDishDialog
- [ ] Tạo EditDishDialog
- [ ] Tạo InvoiceDialog

### 4.4 Event Handling
- [ ] Add ActionListeners cho buttons
- [ ] Add TableSelectionListener cho JTables
- [ ] Implement validation cho input fields
- [ ] Implement refresh data methods

---

## 🧪 PHASE 5: Testing và Hoàn thiện (Chưa bắt đầu)

### 5.1 Unit Testing
- [ ] Test CRUD operations của từng Manager
- [ ] Test search functions
- [ ] Test statistics calculations
- [ ] Test file I/O operations

### 5.2 Integration Testing
- [ ] Test workflow: Tạo order → Thêm món → Thanh toán
- [ ] Test data persistence (save/load)
- [ ] Test edge cases

### 5.3 Sample Data
- [ ] Tạo dữ liệu mẫu cho dishes
- [ ] Tạo dữ liệu mẫu cho tables
- [ ] Tạo một số orders và invoices mẫu

### 5.4 Documentation
- [ ] Comment đầy đủ cho các class
- [ ] Viết README.md hướng dẫn sử dụng
- [ ] Document các design patterns đã sử dụng

---

## 📝 Ghi chú
- Đang làm việc trên: **Phase 1.1 - Tạo cấu trúc project**
- Ngày bắt đầu: 23/10/2025

