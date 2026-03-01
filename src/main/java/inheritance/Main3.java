package inheritance;

public class Main3 {
    public static void main(String[] args) {

        Animal1 animal1 = new Animal1();
        animal1.makeSound();
        Cat cat = new Cat();
        cat.makeSound();
        System.out.println();

        Vehicle vehicle = new Vehicle();
        vehicle.drive();
        Car car = new Car();
        car.drive();
        System.out.println();

        Shape shape =  new Shape();
        System.out.println("Area: " + shape.getArea());
        Rectangle rectangle = new Rectangle(4,6);
        System.out.println("Area: " + rectangle.getArea());
        System.out.println();
        SavingsAccount account = new SavingsAccount(500);

        account.deposit(200);
        System.out.println("Balance: " + account.getBalance());
        account.withdraw(550);
        System.out.println("Balance: " + account.getBalance());
        account.withdraw(100);
        System.out.println("Balance: " + account.getBalance());
        System.out.println();

        Animal2 animal2 = new Animal2();
        animal2.move();
        Cheetah cheetah = new Cheetah();
        cheetah.move();
        // Animal2 a = new Cheetah();
        // a.move();
        System.out.println();

        Person person = new Person("Meerim", "JJJ");
        System.out.println(person.getFirstName() + " " + person.getLastName());
        Employee employee = new Employee("Umida", "EEE", 101, "Manager");
        System.out.println(employee.getFirstName() + " " + employee.getLastName());
        System.out.println("Employee ID: " + employee.getEmployeeId());
        System.out.println();

        Shape2 shape2 = new Shape2();
        System.out.println("Perimeter: " + shape2.getPerimeter());
        System.out.println("Area: " + shape2.getArea());
        Circle2 circle2 = new Circle2(5);
        System.out.println("Area: " + circle2.getArea());
        System.out.println("Perimeter: " + circle2.getPerimeter());
        System.out.println();

        Car2 car2 = new Car2("Toyota", "Corolla", 2022, "Petrol");
        Truck truck = new Truck("UUUU", "65", 2020, "Diesel");
        Motorcycle motorcycle = new Motorcycle("UYUY", "87kk", 2007, "Diesel");
        System.out.println("Max Speed: " + car2.getMaxSpeed());
        System.out.println("Distance: " + car2.calculateDistance(10));
        car2.print();
        System.out.println("Max Speed: " + truck.getMaxSpeed());
        System.out.println("Distance: " + truck.calculateDistance(10));
        truck.print();
        System.out.println("Max Speed: " + truck.getMaxSpeed());
        System.out.println("Distance: " + truck.calculateDistance(10));
        motorcycle.print();

        Manager manager = new Manager("Meerim", "ASAS 23", 8000);
        Developer developer = new Developer("Umida", "Ankkk 56", 6000);
        Programmer programmer = new Programmer("Mura", "HJJJ 21", 5000);

        manager.print();
        manager.performanceReport();
        manager.manageProjects();
        System.out.println();

        developer.print();
        developer.performanceReport();
        developer.manageProjects();
        System.out.println();

        programmer.print();
        programmer.performanceReport();
        programmer.manageProjects();
        System.out.println();

    }
}
