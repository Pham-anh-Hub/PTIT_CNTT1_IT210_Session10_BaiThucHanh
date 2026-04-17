package org.example.ss10.model;

public class Equipment {
    private Long id;
    private String name;           // Tên thiết bị
    private String category;       // "DEVICE" hoặc "LAB_ROOM"
    private String imageUrl;       // Tên file ảnh
    private Integer totalQuantity; // Tổng số lượng
    private Integer available;     // Số lượng còn trống
    private String description;    // Mô tả

    public Equipment() {
    }

    public Equipment(Long id, String name, String category, String imageUrl,
                     Integer totalQuantity, Integer available, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.imageUrl = imageUrl;
        this.totalQuantity = totalQuantity;
        this.available = available;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Integer getTotalQuantity() { return totalQuantity; }
    public void setTotalQuantity(Integer totalQuantity) { this.totalQuantity = totalQuantity; }

    public Integer getAvailable() { return available; }
    public void setAvailable(Integer available) { this.available = available; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
