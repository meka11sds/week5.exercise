package constructors;

public class Main {
    public static void main(String[] args) {

        Cat cat = new Cat();
        cat.print();
        System.out.println();

        Dog dog = new Dog("Musya", "black");
        dog.getName();
        dog.getColor();
        dog.setName("Murka");
        dog.setColor("pink");
        dog.print();
        System.out.println();

        Book book1 = new Book();
        Book book2 = new Book("MMM", "Meerim");
        Book book3 = new Book("HJJHH", "Umida", 560);
        System.out.println(book1.getTitle() + ", " + book1.getAuthor() + ", " + book1.getPrice());
        book1.setTitle("OOOO");
        book1.setAuthor("Adilet");
        book1.setPrice(450);
        System.out.println(book2.getTitle() + ", " + book2.getAuthor() + ", " + book2.getPrice());
        System.out.println(book3.getTitle() + ", " + book3.getAuthor() + ", " + book3.getPrice());
        System.out.println();

        Student student1 = new Student();
        Student student2 = new Student(12,"Meerim","RR");
        student1.print();
        student2.print();
        System.out.println();

        Rectangle rectangle1 = new Rectangle(10, 5);
        Rectangle rectangle2 = new Rectangle(rectangle1); 
        rectangle1.print();
        rectangle2.print();
        System.out.println();

        Account account1 = new Account("12345", 500);
        account1.print();
        Account account2 = new Account("", -100);
        account2.print();
        System.out.println();

        Car car = new Car("AAA", "BMW", 2000);
        car.print();
        Car car2 = new Car();
        car2.print();
        System.out.println();

        String[] studentNames = {"Umida", "Adilet", "Meerim", "Mura"};
        ClassRoom classRoom = new ClassRoom("10A", studentNames);
        classRoom.print();


    }

}
