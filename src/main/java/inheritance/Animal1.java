package inheritance;

public class Animal1 {
    public void makeSound() {
        System.out.println("Animal makes sound ");
    }
}

class Cat extends Animal1 {
    public void makeSound() {
        System.out.println("meow");
    }
}

