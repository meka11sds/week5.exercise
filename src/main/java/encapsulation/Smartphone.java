package encapsulation;

public class Smartphone {
    private String brand;
    private String model;
    private int storageCapacity;

    public Smartphone(String brand, String model, int storageCapacity) {
        this.brand = brand;
        this.model = model;
        this.storageCapacity = storageCapacity;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getStorageCapacity() {
        return storageCapacity;
    }

    public void setStorageCapacity(int storageCapacity) {
        if (storageCapacity >= 0) {
            this.storageCapacity = storageCapacity;
        } else {
            System.out.println("Error: Storage capacity cannot be negative.");
        }
    }

    public void increaseStorage(int value) {
        if (value > 0) {
            storageCapacity += value;
        } else {
            System.out.println("Error: Increase value must be positive.");
        }
    }
}
