package polimorphism;

public class Main4 {
    public static void main(String[] args) {

        Animal animal = new Animal();
        animal.Sound();
        Animal animal1 = new Bird();
        animal1.Sound();
        Animal animal2 = new Cat();
        animal2.Sound();
        System.out.println();

        Vehicle car = new Car();
        car.speedUp();
        car.print();

        Vehicle bicycle = new Bicycle();
        bicycle.speedUp();
        bicycle.print();
        System.out.println();

        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        Shape triangle = new Triangle(3, 7);
        System.out.println("Circle area: " + circle.calculateArea());
        System.out.println("Rectangle area: " + rectangle.calculateArea());
        System.out.println("Triangle area: " + triangle.calculateArea());
        System.out.println();

        Employee manager = new Manager("Meerim", 5000, 1000);
        Employee programmer = new Programmer("Mura", 50, 160);
        System.out.println(manager.name + " salary: " + manager.calculateSalary());
        System.out.println(programmer.name + " salary: " + programmer.calculateSalary());
        System.out.println();

        Sports football = new Football();
        Sports basketball = new Basketball();
        Sports rugby = new Rugby();

        football.play();
        basketball.play();
        rugby.play();
        System.out.println();

        Shape2 circle2 = new Circle2(5);
        Shape2 rectangle2 = new Rectangle2(4, 6);
        Shape2 triangle2 = new Triangle2(3, 4, 5, 2.5);

        System.out.println("Circle area: " + circle2.getArea());
        System.out.println("Circle perimeter: " + circle2.getPerimeter());

        System.out.println("Rectangle area: " + rectangle2.getArea());
        System.out.println("Rectangle perimeter: " + rectangle2.getPerimeter());

        System.out.println("Triangle area: " + triangle2.getArea());
        System.out.println("Triangle perimeter: " + triangle2.getPerimeter());
        System.out.println();

        Animal2 bird = new Bird2();
        Animal2 panthera = new Panthera();
        bird.move();
        bird.makeSound();
        panthera.move();
        panthera.makeSound();
        System.out.println();

        Shape3 circle3 = new Circle3(5);
        Shape3 square = new Square(4);
        Shape3 triangle3 = new Triangle3(3, 6);
        circle3.draw();
        square.draw();
        triangle3.draw();
        System.out.println("Circle area: " + circle3.calculateArea());
        System.out.println("Square area: " + square.calculateArea());
        System.out.println("Triangle area: " + triangle3.calculateArea());
        System.out.println();

        BankAccount savings = new SavingsAccount(2000);
        BankAccount checking = new CheckingAccount(2000);
        savings.deposit(200);
        savings.withdraw(1345);
        savings.withdraw(800);
        checking.deposit(455);
        checking.withdraw(1000);
        checking.withdraw(2500);
        System.out.println();

        Animal3 lion = new Lion();
        Animal3 tiger = new Tiger();
        Animal3 panther = new Panther();
        lion.eat();
        lion.sound();
        tiger.eat();
        tiger.sound();
        panther.eat();
        panther.sound();
        System.out.println();

        Vehicle2 car2 = new Car2();
        Vehicle2 bike = new Motorcycle2();
        car2.startEngine();
        car2.stopEngine();
        bike.startEngine();
        bike.stopEngine();
        System.out.println();

        Shape4 circle4 = new Circle4(5);
        Shape4 cylinder = new Cylinder(3, 7);
        circle4.draw();
        System.out.println("Circle Area: " + circle.calculateArea());
        cylinder.draw();
        System.out.println("Cylinder Total Surface Area: " + cylinder.calculateArea());
    }
}