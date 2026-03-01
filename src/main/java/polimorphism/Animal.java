package polimorphism;

class Animal {
    void Sound() {
        System.out.println("Animal makes sound");
    }
}

class Bird extends Animal {
    public void Sound() {
        System.out.println("Chirp Chirp");
    }
}

class Cat extends Animal {
    public void Sound() {
        System.out.println("Meow");
    }
}
