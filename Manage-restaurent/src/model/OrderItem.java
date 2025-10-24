package model;

import java.io.Serializable;
import java.util.Objects;

/**
 * Class OrderItem - Đại diện cho một món ăn trong order
 * Chứa thông tin món ăn và số lượng
 */
public class OrderItem implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Private fields (Encapsulation)
    private Dish dish;            // Món ăn
    private int quantity;         // Số lượng
    
    /**
     * Constructor mặc định
     */
    public OrderItem() {
    }
    
    /**
     * Constructor với đầy đủ tham số
     * @param dish Món ăn
     * @param quantity Số lượng
     */
    public OrderItem(Dish dish, int quantity) {
        this.dish = dish;
        this.quantity = quantity;
    }
    
    // Getters và Setters
    
    public Dish getDish() {
        return dish;
    }
    
    public void setDish(Dish dish) {
        this.dish = dish;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0");
        }
        this.quantity = quantity;
    }
    
    /**
     * Tính tổng tiền của item này (giá * số lượng)
     * @return Tổng tiền
     */
    public double getSubtotal() {
        return dish.getPrice() * quantity;
    }
    
    /**
     * Tăng số lượng
     * @param amount Số lượng cần tăng
     */
    public void increaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Số lượng tăng phải lớn hơn 0");
        }
        this.quantity += amount;
    }
    
    /**
     * Giảm số lượng
     * @param amount Số lượng cần giảm
     */
    public void decreaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Số lượng giảm phải lớn hơn 0");
        }
        if (this.quantity - amount < 0) {
            throw new IllegalArgumentException("Số lượng không đủ để giảm");
        }
        this.quantity -= amount;
    }
    
    @Override
    public String toString() {
        return String.format("OrderItem[Dish=%s, Quantity=%d, Subtotal=%.0f VNĐ]", 
                           dish.getName(), quantity, getSubtotal());
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderItem orderItem = (OrderItem) o;
        return Objects.equals(dish, orderItem.dish);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(dish);
    }
}

