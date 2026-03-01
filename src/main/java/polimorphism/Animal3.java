package polimorphism;

public class Animal3 {
    void eat() {
        System.out.println("Animal eats something");
    }

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Lion extends Animal3 {
    void eat() {
        System.out.println("Lion eats meat");
    }

    void sound() {
        System.out.println("Lion roars");
    }
}

class Tiger extends Animal3 {
    void eat() {
        System.out.println("Tiger eats meat");
    }

    void sound() {
        System.out.println("Tiger growls");
    }
}

class Panther extends Animal3 {
    void eat() {
        System.out.println("Panther eats small animals");
    }

    void sound() {
        System.out.println("Panther snorts");
    }
}
