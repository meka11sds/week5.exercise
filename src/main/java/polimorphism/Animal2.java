package polimorphism;

class Animal2 {
    void move() {
        System.out.println("Animal moves in some way");
    }

    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Bird2 extends Animal2 {
    void move() {
        System.out.println("Bird flies in the sky");
    }

    void makeSound() {
        System.out.println("Bird chirps");
    }
}

class Panthera extends Animal2 {
    void move() {
        System.out.println("Panthera walks or runs stealthily");
    }

    void makeSound() {
        System.out.println("Panthera roars");
    }
}
