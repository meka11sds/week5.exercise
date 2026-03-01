package encapsulation;

public class Desktop {
    private String brand;
    private String processor;
    private int ramSize;

    public Desktop(String brand, String processor, int ramSize) {
        this.brand = brand;
        this.processor = processor;
        this.ramSize = ramSize;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public int getRamSize() {
        return ramSize;
    }

    public void setRamSize(int ramSize) {
        if (ramSize >= 0) {
            this.ramSize = ramSize;
        } else {
            System.out.println("Error: RAM size cannot be negative.");
        }
    }

    public void upgradeRam(int value) {
        if (value > 0) {
            ramSize += value;
        } else {
            System.out.println("Error: Upgrade value must be positive.");
        }
    }
}
