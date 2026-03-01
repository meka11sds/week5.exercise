package inheritance;

public class Vehicle2 {
    private String make;
    private String model;
    private int year;
    private String fuelType;

    public Vehicle2(String make, String model, int year, String fuelType) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
    }

    public double calculateFuelEfficiency() {
        return 0;
    }

    public double getMaxSpeed() {
        return 0;
    }

    public double calculateDistance(double fuel) {
        return fuel * calculateFuelEfficiency();
    }

    public void print() {
        System.out.println(make + " " + model + " " + year);
        System.out.println("Fuel Type: " + fuelType);
    }
}

class Truck extends Vehicle2 {
    public Truck(String make, String model, int year, String fuelType) {
    super(make, model, year, fuelType);
    }

    public double calculateFuelEfficiency() {
        return 8;
    }

    public double getMaxSpeed() {
        return 140;
    }
}

class Car2 extends Vehicle2 {
    public Car2(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType);
    }

    public double calculateFuelEfficiency() {
        return 6;
    }

    public double getMaxSpeed() {
        return 32;
    }
}

class Motorcycle extends Vehicle2 {
    public Motorcycle(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType);
    }

    public double calculateFuelEfficiency() {
        return 9;
    }

    public double getMaxSpeed() {
        return 56;
    }
}
