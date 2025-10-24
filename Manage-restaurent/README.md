# 🍽️ Phần mềm Quản lý Nhà hàng

Phần mềm quản lý nhà hàng đầy đủ chức năng được xây dựng bằng Java với giao diện Swing.

## 📋 Mục lục

- [Giới thiệu](#giới-thiệu)
- [Tính năng](#tính-năng)
- [Yêu cầu kỹ thuật](#yêu-cầu-kỹ-thuật)
- [Cài đặt](#cài-đặt)
- [Sử dụng](#sử-dụng)
- [Cấu trúc dự án](#cấu-trúc-dự-án)
- [Kiến trúc](#kiến-trúc)

## 🎯 Giới thiệu

Phần mềm Quản lý Nhà hàng là một ứng dụng desktop được thiết kế để giúp quản lý các hoạt động của nhà hàng bao gồm:
- Quản lý thực đơn
- Quản lý bàn ăn
- Quản lý đơn hàng (orders)
- Thanh toán và in hóa đơn
- Tìm kiếm món ăn
- Thống kê doanh thu

## ✨ Tính năng

### 1. Quản lý Thực đơn
- ✅ Thêm, sửa, xóa món ăn
- ✅ Phân loại món (Khai vị, Món chính, Tráng miệng, Đồ uống)
- ✅ Quản lý giá món ăn
- ✅ Tự động sinh mã món

### 2. Quản lý Bàn ăn
- ✅ Hiển thị trạng thái bàn (Trống/Đang phục vụ)
- ✅ Thêm/xóa bàn
- ✅ Quản lý số chỗ ngồi
- ✅ Giao diện trực quan với màu sắc

### 3. Quản lý Order
- ✅ Tạo order mới cho bàn
- ✅ Thêm/xóa món vào order
- ✅ Tính tổng tiền tự động
- ✅ Hoàn thành order

### 4. Thanh toán
- ✅ Xem danh sách orders chờ thanh toán
- ✅ 3 phương thức thanh toán (Tiền mặt, Thẻ, Chuyển khoản)
- ✅ In hóa đơn chi tiết
- ✅ Tự động giải phóng bàn sau thanh toán

### 5. Tìm kiếm
- ✅ Tìm món theo tên
- ✅ Lọc món theo loại
- ✅ Hiển thị kết quả trực quan

### 6. Thống kê
- ✅ Top món bán chạy
- ✅ Doanh thu theo ngày/tháng
- ✅ Doanh thu theo khoảng thời gian
- ✅ Số hóa đơn và giá trị trung bình

## 🛠️ Yêu cầu kỹ thuật

Dự án được xây dựng với các yêu cầu kỹ thuật bắt buộc:

### 1. ✅ Encapsulation (Đóng gói)
- Tất cả fields trong model classes là `private`
- Có getter/setter methods
- Validation trong setter methods

### 2. ✅ Interface
- `IManager<T>` - Generic interface cho CRUD operations
- `ISearchable<T>` - Interface cho chức năng tìm kiếm
- `IDataSerializer` - Interface cho File I/O

### 3. ✅ Generic Class
- `FileManager<T extends Serializable>` - Generic class cho File I/O
- Generic methods trong interfaces (`IManager<T>`, `ISearchable<T>`)

### 4. ✅ Collection Framework
- `HashMap<String, Dish>` trong MenuManager (fast lookup)
- `HashMap<String, Table>` trong TableManager
- `HashMap<String, Order>` trong OrderManager
- `ArrayList<Invoice>` trong InvoiceManager
- `ArrayList<OrderItem>` trong Order class

### 5. ✅ File I/O
- Binary serialization (.dat files)
- Lưu và đọc dữ liệu từ file
- Auto-save và auto-load
- Exception handling

## 💻 Cài đặt

### Yêu cầu hệ thống
- Java Development Kit (JDK) 8 trở lên
- Hệ điều hành: Windows, macOS, hoặc Linux

### Các bước cài đặt

1. **Clone hoặc download project:**
```bash
git clone <repository-url>
cd Manage-restaurent
```

2. **Compile project:**
```bash
javac -encoding UTF-8 -d bin -cp bin src/*.java src/model/*.java src/interfaces/*.java src/utils/*.java src/manager/*.java src/ui/*.java
```

3. **Tạo dữ liệu mẫu (tùy chọn):**
```bash
java -cp bin utils.SampleDataGenerator
```

4. **Chạy ứng dụng:**
```bash
java -cp bin Main
```

## 📖 Sử dụng

### Khởi động ứng dụng

1. Chạy file `Main.java`
2. Giao diện chính sẽ xuất hiện với menu bên trái
3. Chọn chức năng muốn sử dụng

### Quy trình làm việc cơ bản

#### 1. Thiết lập ban đầu
- Vào **Thực đơn** → Thêm món ăn
- Vào **Bàn ăn** → Kiểm tra/thêm bàn

#### 2. Phục vụ khách
- Vào **Order** → Chọn bàn → Tạo Order mới
- Thêm các món vào order
- Hoàn thành order khi khách xong

#### 3. Thanh toán
- Vào **Thanh toán** → Chọn order cần thanh toán
- Chọn phương thức thanh toán
- Nhấn "Thanh toán" → Xem hóa đơn
- Bàn sẽ tự động chuyển về trạng thái trống

#### 4. Xem thống kê
- Vào **Thống kê** → Xem các báo cáo
- Có thể chọn khoảng thời gian tùy chỉnh

### Thoát ứng dụng
- Nhấn nút **Thoát** → Chọn có/không lưu dữ liệu

## 📁 Cấu trúc dự án

```
Manage-restaurent/
├── src/
│   ├── Main.java                  # Entry point
│   ├── model/                     # Model classes (Encapsulation)
│   │   ├── Dish.java
│   │   ├── Table.java
│   │   ├── OrderItem.java
│   │   ├── Order.java
│   │   └── Invoice.java
│   ├── interfaces/                # Interfaces
│   │   ├── IManager.java          # Generic interface
│   │   ├── ISearchable.java       # Generic interface
│   │   └── IDataSerializer.java
│   ├── manager/                   # Business Logic Layer
│   │   ├── MenuManager.java
│   │   ├── TableManager.java
│   │   ├── OrderManager.java
│   │   ├── InvoiceManager.java
│   │   └── StatisticsManager.java
│   ├── utils/                     # Utility classes
│   │   ├── FileManager.java       # Generic class
│   │   └── SampleDataGenerator.java
│   └── ui/                        # Presentation Layer (Swing)
│       ├── MainFrame.java
│       ├── MenuManagementPanel.java
│       ├── TableManagementPanel.java
│       ├── OrderManagementPanel.java
│       ├── PaymentPanel.java
│       ├── SearchPanel.java
│       └── StatisticsPanel.java
├── data/                          # Data files (.dat)
│   ├── dishes.dat
│   ├── tables.dat
│   ├── orders.dat
│   └── invoices.dat
├── bin/                           # Compiled classes
├── README.md
├── todo.md
├── memory.md
└── restaurant_management_plan.md  # Design document
```

## 🏗️ Kiến trúc

### Layered Architecture (3 layers)

```
┌─────────────────────────────────────┐
│     PRESENTATION LAYER (GUI)        │
│  - Java Swing Components            │
│  - JFrame, JPanel, JTable           │
└─────────────────────────────────────┘
              ↕
┌─────────────────────────────────────┐
│     BUSINESS LOGIC LAYER            │
│  - MenuManager                      │
│  - TableManager                     │
│  - OrderManager                     │
│  - InvoiceManager                   │
│  - StatisticsManager                │
└─────────────────────────────────────┘
              ↕
┌─────────────────────────────────────┐
│     DATA ACCESS LAYER               │
│  - FileManager<T> (Generic)         │
│  - Binary Serialization             │
└─────────────────────────────────────┘
```

### Design Patterns

1. **Repository Pattern**: Manager classes hoạt động như repositories
2. **Generic Pattern**: FileManager<T>, IManager<T>
3. **Singleton Approach**: Shared managers trong MainFrame

## 🔑 Tính năng nổi bật

### 1. Generic Programming
```java
public class FileManager<T extends Serializable> {
    public void saveToFile(Collection<T> data, String filename) { ... }
    public ArrayList<T> loadFromFile(String filename) { ... }
}
```

### 2. Collection Framework
- HashMap cho fast lookup O(1)
- ArrayList cho ordered data
- Proper usage của Collection APIs

### 3. Clean Code
- Meaningful names
- Single Responsibility Principle
- Comprehensive comments (tiếng Việt)
- Exception handling

### 4. User Experience
- Intuitive GUI
- Color-coded status (Bàn: Xanh=Trống, Đỏ=Bận)
- Confirmation dialogs
- Error handling with user-friendly messages

## 🧪 Testing

### Manual Testing Scenarios

#### Scenario 1: Tạo và hoàn thành order
1. Mở ứng dụng
2. Vào **Order** → Chọn bàn trống → Tạo order
3. Thêm 2-3 món khác nhau
4. Kiểm tra tổng tiền tính đúng
5. Hoàn thành order
6. Kiểm tra order xuất hiện trong **Thanh toán**

#### Scenario 2: Thanh toán
1. Vào **Thanh toán**
2. Chọn một order
3. Chọn phương thức thanh toán
4. Thanh toán và xem hóa đơn
5. Kiểm tra bàn đã chuyển về trống

#### Scenario 3: Thống kê
1. Tạo một số orders và thanh toán
2. Vào **Thống kê**
3. Kiểm tra top món bán chạy
4. Kiểm tra doanh thu hiển thị đúng

## 🐛 Xử lý lỗi

Ứng dụng có xử lý các lỗi thường gặp:
- File không tồn tại → Tạo file mới
- Dữ liệu không hợp lệ → Validation và thông báo
- IOException → Error dialog
- ClassNotFoundException → Clear data và reload

## 📝 Ghi chú

- Dữ liệu được lưu tự động khi thêm/sửa/xóa
- File data được lưu trong thư mục `data/`
- Sử dụng binary serialization để lưu objects
- GUI sử dụng System Look and Feel

## 👨‍💻 Tác giả

Dự án được phát triển như một bài tập lớn môn Lập trình Java.

## 📜 License

Dự án này được sử dụng cho mục đích học tập.

---

**Chúc bạn sử dụng phần mềm hiệu quả! 🎉**
