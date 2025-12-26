package main.java.ecommerce.model;

public class product {
    private int id;
    private String name;
    private double price;
    private int quantity;

    // Default Constructor
    public product() {}

    // Getters and Setters
    public void setId(int id) { this.id = id; }
    public int getId() { return id; }

    public void setName(String name) { this.name = name; }
    public String getName() { return name; }

    public void setPrice(double price) { this.price = price; }
    public double getPrice() { return price; }

    public void setStock(int stock) { this.quantity = stock; }
    public int getStock() { return quantity; }
}