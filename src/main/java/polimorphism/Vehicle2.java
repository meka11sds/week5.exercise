package polimorphism;

class Vehicle2 {
    void startEngine() {
        System.out.println("Vehicle engine starts");
    }

    void stopEngine() {
        System.out.println("Vehicle engine stops");
    }
}

class Car2 extends Vehicle2 {
    void startEngine() {
        System.out.println("Car engine starts with a key or button");
    }

    void stopEngine() {
        System.out.println("Car engine stops when key is turned off");
    }
}

class Motorcycle2 extends Vehicle2 {
    void startEngine() {
        System.out.println("Motorcycle engine starts with a kick or button");
    }

    void stopEngine() {
        System.out.println("Motorcycle engine stops with kill switch");
    }
}