package manager;

import model.Invoice;
import model.Invoice.PaymentMethod;
import model.Order;
import interfaces.IManager;
import interfaces.IDataSerializer;
import utils.FileManager;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * InvoiceManager - Quản lý hóa đơn
 * Sử dụng ArrayList<Invoice> cho ordered data (Collection Framework)
 * Implement các interfaces: IManager, IDataSerializer
 */
public class InvoiceManager implements IManager<Invoice>, IDataSerializer {
    
    // Collection Framework: ArrayList để lưu trữ invoices (theo thứ tự thời gian)
    private ArrayList<Invoice> invoices;
    
    // FileManager để xử lý File I/O
    private FileManager<Invoice> fileManager;
    
    // File path mặc định
    private static final String DEFAULT_FILE = "data/invoices.dat";
    
    /**
     * Constructor
     */
    public InvoiceManager() {
        this.invoices = new ArrayList<>();
        this.fileManager = new FileManager<>();
    }
    
    /**
     * Thêm hóa đơn mới
     * @param invoice Hóa đơn cần thêm
     * @return true nếu thêm thành công
     */
    @Override
    public boolean add(Invoice invoice) {
        if (invoice == null || invoice.getInvoiceId() == null) {
            return false;
        }
        
        // Kiểm tra invoice đã tồn tại chưa
        if (findById(invoice.getInvoiceId()) != null) {
            return false; // Invoice đã tồn tại
        }
        
        invoices.add(invoice);
        return true;
    }
    
    /**
     * Cập nhật hóa đơn
     * @param id Mã hóa đơn cần cập nhật
     * @param invoice Thông tin mới
     * @return true nếu cập nhật thành công, false nếu không tìm thấy
     */
    @Override
    public boolean update(String id, Invoice invoice) {
        if (id == null || invoice == null) {
            return false;
        }
        
        for (int i = 0; i < invoices.size(); i++) {
            if (invoices.get(i).getInvoiceId().equals(id)) {
                invoices.set(i, invoice);
                return true;
            }
        }
        
        return false; // Không tìm thấy
    }
    
    /**
     * Xóa hóa đơn
     * @param id Mã hóa đơn cần xóa
     * @return true nếu xóa thành công, false nếu không tìm thấy
     */
    @Override
    public boolean delete(String id) {
        if (id == null) {
            return false;
        }
        
        return invoices.removeIf(invoice -> invoice.getInvoiceId().equals(id));
    }
    
    /**
     * Tìm hóa đơn theo ID
     * @param id Mã hóa đơn cần tìm
     * @return Hóa đơn tìm được, hoặc null nếu không tìm thấy
     */
    @Override
    public Invoice findById(String id) {
        for (Invoice invoice : invoices) {
            if (invoice.getInvoiceId().equals(id)) {
                return invoice;
            }
        }
        return null;
    }
    
    /**
     * Lấy tất cả hóa đơn
     * @return ArrayList chứa tất cả hóa đơn
     */
    @Override
    public ArrayList<Invoice> getAll() {
        return new ArrayList<>(invoices);
    }
    
    /**
     * Tạo hóa đơn từ order
     * @param order Order cần tạo hóa đơn
     * @param paymentMethod Phương thức thanh toán
     * @return Hóa đơn mới được tạo
     */
    public Invoice generateInvoice(Order order, PaymentMethod paymentMethod) {
        String invoiceId = generateNewId();
        double totalAmount = order.getTotalAmount();
        
        Invoice invoice = new Invoice(invoiceId, order.getOrderId(), 
                                      totalAmount, paymentMethod);
        add(invoice);
        return invoice;
    }
    
    /**
     * Lấy hóa đơn theo mã order
     * @param orderId Mã order
     * @return Hóa đơn, hoặc null nếu không tìm thấy
     */
    public Invoice getInvoiceByOrderId(String orderId) {
        for (Invoice invoice : invoices) {
            if (invoice.getOrderId().equals(orderId)) {
                return invoice;
            }
        }
        return null;
    }
    
    /**
     * Lấy hóa đơn theo ngày
     * @param date Ngày cần lấy
     * @return ArrayList chứa các hóa đơn trong ngày đó
     */
    public ArrayList<Invoice> getInvoicesByDate(LocalDate date) {
        ArrayList<Invoice> result = new ArrayList<>();
        
        for (Invoice invoice : invoices) {
            LocalDate invoiceDate = invoice.getPaymentTime().toLocalDate();
            if (invoiceDate.equals(date)) {
                result.add(invoice);
            }
        }
        
        return result;
    }
    
    /**
     * Lấy hóa đơn theo tháng
     * @param month Tháng (1-12)
     * @param year Năm
     * @return ArrayList chứa các hóa đơn trong tháng đó
     */
    public ArrayList<Invoice> getInvoicesByMonth(int month, int year) {
        ArrayList<Invoice> result = new ArrayList<>();
        
        for (Invoice invoice : invoices) {
            LocalDateTime paymentTime = invoice.getPaymentTime();
            if (paymentTime.getMonthValue() == month && 
                paymentTime.getYear() == year) {
                result.add(invoice);
            }
        }
        
        return result;
    }
    
    /**
     * Lấy hóa đơn theo khoảng thời gian
     * @param from Từ ngày
     * @param to Đến ngày
     * @return ArrayList chứa các hóa đơn trong khoảng thời gian
     */
    public ArrayList<Invoice> getInvoicesByDateRange(LocalDate from, LocalDate to) {
        ArrayList<Invoice> result = new ArrayList<>();
        
        for (Invoice invoice : invoices) {
            LocalDate invoiceDate = invoice.getPaymentTime().toLocalDate();
            if (!invoiceDate.isBefore(from) && !invoiceDate.isAfter(to)) {
                result.add(invoice);
            }
        }
        
        return result;
    }
    
    /**
     * Lọc hóa đơn theo phương thức thanh toán
     * @param paymentMethod Phương thức thanh toán
     * @return ArrayList chứa các hóa đơn với phương thức đó
     */
    public ArrayList<Invoice> filterByPaymentMethod(PaymentMethod paymentMethod) {
        ArrayList<Invoice> result = new ArrayList<>();
        
        for (Invoice invoice : invoices) {
            if (invoice.getPaymentMethod() == paymentMethod) {
                result.add(invoice);
            }
        }
        
        return result;
    }
    
    /**
     * Tính tổng doanh thu từ danh sách hóa đơn
     * @param invoiceList Danh sách hóa đơn
     * @return Tổng doanh thu
     */
    public double calculateTotalRevenue(ArrayList<Invoice> invoiceList) {
        double total = 0;
        for (Invoice invoice : invoiceList) {
            total += invoice.getTotalAmount();
        }
        return total;
    }
    
    /**
     * Tính tổng doanh thu theo ngày
     * @param date Ngày
     * @return Tổng doanh thu
     */
    public double getRevenueByDate(LocalDate date) {
        return calculateTotalRevenue(getInvoicesByDate(date));
    }
    
    /**
     * Tính tổng doanh thu theo tháng
     * @param month Tháng
     * @param year Năm
     * @return Tổng doanh thu
     */
    public double getRevenueByMonth(int month, int year) {
        return calculateTotalRevenue(getInvoicesByMonth(month, year));
    }
    
    /**
     * Đếm số lượng hóa đơn
     * @return Số lượng hóa đơn
     */
    public int count() {
        return invoices.size();
    }
    
    /**
     * Lưu dữ liệu vào file
     * @param filename Tên file
     * @throws IOException Nếu có lỗi khi ghi file
     */
    @Override
    public void saveToFile(String filename) throws IOException {
        fileManager.saveToFile(invoices, filename);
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
        ArrayList<Invoice> loadedInvoices = fileManager.loadFromFile(filename);
        
        // Clear dữ liệu hiện tại và load dữ liệu mới
        invoices.clear();
        invoices.addAll(loadedInvoices);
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
     * Tạo ID tự động cho hóa đơn mới
     * @return ID mới (INV001, INV002, ...)
     */
    public String generateNewId() {
        int maxId = 0;
        
        for (Invoice invoice : invoices) {
            String id = invoice.getInvoiceId();
            if (id.startsWith("INV")) {
                try {
                    int num = Integer.parseInt(id.substring(3));
                    if (num > maxId) {
                        maxId = num;
                    }
                } catch (NumberFormatException e) {
                    // Bỏ qua ID không đúng định dạng
                }
            }
        }
        
        return String.format("INV%03d", maxId + 1);
    }
}

