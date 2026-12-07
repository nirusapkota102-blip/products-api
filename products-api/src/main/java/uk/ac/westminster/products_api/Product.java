
package uk.ac.westminster.products_api;

public class Product {

    // Product ID
    private Long id;

    // Product name
    private String name;

    // Product price
    private double price;

    // Empty constructor
    public Product() {
    }

    // Constructor with all product details
    public Product(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Get product ID
    public Long getId() {
        return id;
    }

    // Set product ID
    public void setId(Long id) {
        this.id = id;
    }

    // Get product name
    public String getName() {
        return name;
    }

    // Set product name
    public void setName(String name) {
        this.name = name;
    }

    // Get product price
    public double getPrice() {
        return price;
    }

    // Set product price
    public void setPrice(double price) {
        this.price = price;
    }

    // Create product summary
    public String getSummary() {
        return getName() + " — £" + getPrice();
    }
}


