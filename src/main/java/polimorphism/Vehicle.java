package polimorphism;

public class Vehicle {
    protected int speed;

    Vehicle() {
        speed = 0;
    }

    public void speedUp() {
        System.out.println("Vehicle speeds up by default");
    }

    public void print() {
        System.out.println("Current speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    public void speedUp() {
        speed += 20;
        System.out.println("Car speeds up ");
    }
}

class Bicycle extends Vehicle {
    public void speedUp() {
        speed += 5;
        System.out.println("Bicycle speeds up ");
    }
}