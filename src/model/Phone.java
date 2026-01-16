package model;

public class Phone {
    private String phoneId;      // unique
    private String brand;        // Apple, Samsung, Xiaomi...
    private String model;        // iPhone 13, S23 Ultra...
    private double price;        // selling price
    private String condition;    // Excellent, Good, Fair
    private int storageGB;       // 64, 128, 256...
    private int year;            // 2000 - 2025
    private String sellerName;   // seller full name

    public Phone(String phoneId, String brand, String model, double price,
                 String condition, int storageGB, int year, String sellerName) {
        this.phoneId = phoneId;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.condition = condition;
        this.storageGB = storageGB;
        this.year = year;
        this.sellerName = sellerName;
    }

    // Getters
    public String getPhoneId() { return phoneId; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getPrice() { return price; }
    public String getCondition() { return condition; }
    public int getStorageGB() { return storageGB; }
    public int getYear() { return year; }
    public String getSellerName() { return sellerName; }

    // Setters
    public void setBrand(String brand) { this.brand = brand; }
    public void setModel(String model) { this.model = model; }
    public void setPrice(double price) { this.price = price; }
    public void setCondition(String condition) { this.condition = condition; }
    public void setStorageGB(int storageGB) { this.storageGB = storageGB; }
    public void setYear(int year) { this.year = year; }
    public void setSellerName(String sellerName) { this.sellerName = sellerName; }

    @Override
    public String toString() {
        return phoneId + " | " + brand + " " + model + " | " + storageGB + "GB | " + condition + " | " + year + " | Rs." + price;
    }
}
