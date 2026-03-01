package encapsulation;

public class Main2 {
    public static void main(String[] args) {

        Person person = new Person();
        person.setName("Meerim");
        person.setAge(18);
        person.setCountry("Kyrgyzstan");
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        System.out.println("Country: " + person.getCountry());
        System.out.println();

        BankAccount account = new BankAccount();
        account.setAccountNumber("119824");
        account.setBalance(1000);
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Balance: " + account.getBalance());
        account.setBalance(-345);
        System.out.println();

        Rectangle rectangle = new Rectangle();
        rectangle.setLength(10);
        rectangle.setWidth(5);
        System.out.println("Length: " + rectangle.getLength());
        System.out.println("Width: " + rectangle.getWidth());
        System.out.println("Area: " + rectangle.area());
        rectangle.setLength(-3);
        rectangle.setWidth(6);
        System.out.println();

        Employee employee = new Employee(1054, "Meerim", 2500);
        System.out.println("ID: " + employee.getEmployeeId());
        System.out.println("Name: " + employee.getEmployeeName());
        employee.setEmployeeName("Umida");
        employee.setEmployeeId(123234);
        System.out.println("Updated ID: " + employee.getEmployeeId());
        System.out.println("Updated name: " + employee.getEmployeeName());
        System.out.println("Salary: " + employee.getEmployeeSalary());
        System.out.println();

        Circle circle = new Circle();
        circle.setRadius(5);
        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Area: " + circle.calculateArea());
        System.out.println("Perimeter: " + circle.calculatePerimeter());
        circle.setRadius(-2);
        System.out.println();

        Car car = new Car("Kia", "K5", 2020, 12333);
        System.out.println("Company: " + car.getCompanyName());
        System.out.println("Model: " + car.getModelName());
        System.out.println("Year: " + car.getYear());
        System.out.println("Mileage: " + car.getMileage());
        car.setCompanyName("Honda");
        car.setModelName("JJJ");
        car.setYear(2022);
        System.out.println("After update ");
        System.out.println("Company: " + car.getCompanyName());
        System.out.println("Model: " + car.getModelName());
        System.out.println("Year: " + car.getYear());
        System.out.println();

        Student student = new Student(10323, "Meerim");
        student.setStudentName("Umida");
        student.setStudentId(105656);
        System.out.println("ID: " + student.getStudentId());
        System.out.println("Name: " + student.getStudentName());
        student.addGrade(90);
        student.addGrade(87);
        student.addGrade(11000);
        student.printGrades();
        System.out.println();

        Book book = new Book("Java Basics", "Meerim", 500);
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("Price: $" + book.getPrice());
        book.discount(25);
        System.out.println("After discount:" + book.getPrice());
        book.discount(234);
        System.out.println();

        Smartphone phone = new Smartphone("Iphone", "13", 128);
        System.out.println("Brand: " + phone.getBrand());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Storage: " + phone.getStorageCapacity() + " GB");
        phone.increaseStorage(64);
        System.out.println("After increasing storage:" + phone.getStorageCapacity() + " GB");
        phone.increaseStorage(-32);
        System.out.println();

        Desktop desktop = new Desktop("Dell", "Intel i5", 8);
        System.out.println("Brand: " + desktop.getBrand());
        System.out.println("Processor: " + desktop.getProcessor());
        System.out.println("RAM: " + desktop.getRamSize() + " GB");
        desktop.upgradeRam(8);
        System.out.println("After upgrading RAM:" + desktop.getRamSize() + " GB");
        desktop.upgradeRam(-4);
        System.out.println();

        House house = new House("Ankara 34", 5, 110);
        System.out.println("Address: " + house.getAddress());
        System.out.println("Number of rooms: " + house.getNumberOfRooms());
        System.out.println("Area: " + house.getArea() + " m^2");
        double pricePerSquareMeter = 1000;
        System.out.println("Price: $" + house.calculatePrice(pricePerSquareMeter));
        house.setArea(-50);
        System.out.println();

        Account acc = new Account("12345", "Meerim", 1000);
        System.out.println("Account Number: " + acc.getAccountNumber());
        acc.setAccountNumber("67777");
        System.out.println("Account Holder: " + acc.getAccountHolder());
        acc.setAccountHolder("Umida");
        System.out.println("Balance: $" + acc.getBalance());
        acc.setBalance(4555);

        acc.deposit(678);
        System.out.println("After deposit: ");
        System.out.println("Balance: $" + acc.getBalance());

        acc.withdraw(345);
        System.out.println("After withdrawal: ");
        System.out.println("Balance: $" + acc.getBalance());
        acc.withdraw(1500);
        acc.deposit(-100);
        System.out.println();

        Movie movie = new Movie("Prizrak", "Meerim", 148);
        movie.setTitle("Prizrak2");
        movie.setDirector("Meerim");
        movie.setDuration(169);
        System.out.println("Title: " + movie.getTitle());
        System.out.println("Director: " + movie.getDirector());
        System.out.println("Duration: " + movie.getDuration() + " min");
        System.out.println("Movie Details: " + movie.getMovieDetails());
        System.out.println();

        Product product = new Product("Laptop", "jhjhsd88", 1500);
        System.out.println("Product: " + product.getProductName());
        System.out.println("Code: " + product.getProductCode());
        System.out.println("Price: $" + product.getPrice());
        product.applyDiscount(10);
        System.out.println("After discount:");
        System.out.println("Price: $" + product.getPrice());
    }
}
