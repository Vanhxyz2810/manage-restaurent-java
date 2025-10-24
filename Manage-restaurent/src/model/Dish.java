package model;

import java.io.Serializable;
import java.util.Objects;

/**
 * Class Dish - Đại diện cho một món ăn trong thực đơn
 * Áp dụng Encapsulation: tất cả fields là private với getter/setter
 */
public class Dish implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Private fields (Encapsulation)
    private String dishId;        // Mã món (VD: D001, D002)
    private String name;          // Tên món
    private String category;      // Loại món (Khai vị, Món chính, Tráng miệng, Đồ uống)
    private double price;         // Giá tiền
    
    /**
     * Constructor mặc định
     */
    public Dish() {
    }
    
    /**
     * Constructor với đầy đủ tham số
     * @param dishId Mã món ăn
     * @param name Tên món ăn
     * @param category Loại món
     * @param price Giá tiền
     */
    public Dish(String dishId, String name, String category, double price) {
        this.dishId = dishId;
        this.name = name;
        this.category = category;
        this.price = price;
    }
    
    // Getters và Setters
    
    public String getDishId() {
        return dishId;
    }
    
    public void setDishId(String dishId) {
        this.dishId = dishId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Giá không thể âm");
        }
        this.price = price;
    }
    
    /**
     * Override toString để hiển thị thông tin món ăn
     */
    @Override
    public String toString() {
        return String.format("Dish[ID=%s, Name=%s, Category=%s, Price=%.0f VNĐ]", 
                           dishId, name, category, price);
    }
    
    /**
     * Override equals để so sánh 2 món ăn
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dish dish = (Dish) o;
        return Objects.equals(dishId, dish.dishId);
    }
    
    /**
     * Override hashCode
     */
    @Override
    public int hashCode() {
        return Objects.hash(dishId);
    }
}

