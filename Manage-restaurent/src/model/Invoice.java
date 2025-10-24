package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Class Invoice - Đại diện cho một hóa đơn thanh toán
 * Áp dụng Encapsulation
 */
public class Invoice implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Private fields (Encapsulation)
    private String invoiceId;              // Mã hóa đơn (VD: INV001, INV002)
    private String orderId;                // Mã order
    private LocalDateTime paymentTime;     // Thời gian thanh toán
    private double totalAmount;            // Tổng tiền
    private PaymentMethod paymentMethod;   // Hình thức thanh toán
    
    /**
     * Enum cho phương thức thanh toán
     */
    public enum PaymentMethod {
        CASH("Tiền mặt"),           // Thanh toán bằng tiền mặt
        CARD("Thẻ"),                // Thanh toán bằng thẻ
        TRANSFER("Chuyển khoản");   // Thanh toán bằng chuyển khoản
        
        private final String displayName;
        
        PaymentMethod(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
    
    /**
     * Constructor mặc định
     */
    public Invoice() {
        this.paymentTime = LocalDateTime.now();
    }
    
    /**
     * Constructor với đầy đủ tham số
     * @param invoiceId Mã hóa đơn
     * @param orderId Mã order
     * @param totalAmount Tổng tiền
     * @param paymentMethod Phương thức thanh toán
     */
    public Invoice(String invoiceId, String orderId, double totalAmount, PaymentMethod paymentMethod) {
        this.invoiceId = invoiceId;
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.paymentTime = LocalDateTime.now();
    }
    
    /**
     * Constructor đầy đủ với thời gian
     */
    public Invoice(String invoiceId, String orderId, LocalDateTime paymentTime, 
                   double totalAmount, PaymentMethod paymentMethod) {
        this.invoiceId = invoiceId;
        this.orderId = orderId;
        this.paymentTime = paymentTime;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
    }
    
    // Getters và Setters
    
    public String getInvoiceId() {
        return invoiceId;
    }
    
    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }
    
    public String getOrderId() {
        return orderId;
    }
    
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    
    public LocalDateTime getPaymentTime() {
        return paymentTime;
    }
    
    public void setPaymentTime(LocalDateTime paymentTime) {
        this.paymentTime = paymentTime;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(double totalAmount) {
        if (totalAmount < 0) {
            throw new IllegalArgumentException("Tổng tiền không thể âm");
        }
        this.totalAmount = totalAmount;
    }
    
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    /**
     * Định dạng hóa đơn để in ra
     * @return Chuỗi hóa đơn đã định dạng
     */
    public String formatInvoice() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        StringBuilder sb = new StringBuilder();
        sb.append("=====================================\n");
        sb.append("           HÓA ĐƠN THANH TOÁN        \n");
        sb.append("=====================================\n");
        sb.append(String.format("Mã hóa đơn: %s\n", invoiceId));
        sb.append(String.format("Mã order: %s\n", orderId));
        sb.append(String.format("Thời gian: %s\n", paymentTime.format(formatter)));
        sb.append("-------------------------------------\n");
        sb.append(String.format("Tổng tiền: %.0f VNĐ\n", totalAmount));
        sb.append(String.format("Phương thức: %s\n", paymentMethod.getDisplayName()));
        sb.append("=====================================\n");
        sb.append("     Cảm ơn quý khách! Hẹn gặp lại   \n");
        sb.append("=====================================\n");
        return sb.toString();
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format("Invoice[ID=%s, Order=%s, Time=%s, Amount=%.0f VNĐ, Method=%s]", 
                           invoiceId, orderId, paymentTime.format(formatter), 
                           totalAmount, paymentMethod.getDisplayName());
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Invoice invoice = (Invoice) o;
        return Objects.equals(invoiceId, invoice.invoiceId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(invoiceId);
    }
}

