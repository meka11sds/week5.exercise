package inheritance;

public class Vehicle {
    public void drive() {
        System.out.println("The car broke down ");
    }
}

class Car extends Vehicle {
    public void drive() {
        System.out.println("Repairing a car");
    }

}

