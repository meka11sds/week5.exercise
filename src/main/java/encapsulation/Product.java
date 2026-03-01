package encapsulation;

public class Product {
    private String productName;
    private String productCode;
    private double price;

    public Product(String productName, String productCode, double price) {
        this.productName = productName;
        this.productCode = productCode;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Error: Price cannot be negative.");
        }
    }

    public void applyDiscount(double percent) {
        if (percent >= 0 && percent <= 100) {
            price -= price * percent / 100;
        } else {
            System.out.println("Error: Discount percent must be between 0 and 100.");
        }
    }
}
