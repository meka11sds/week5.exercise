package inheritance;

public class Employee2 {
    protected String name;
    protected String address;
    protected double salary;
    protected String jobTitle;

    public Employee2(String name, String address, double salary, String jobTitle) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    //бонус
    public double calculateBonus() {
        return salary * 0.1; // базовый бонус 10%
    }

    //отчет
    public void performanceReport() {
        System.out.println("Employee: " + name);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + calculateBonus());
    }

    //проект
    public void manageProjects() {
        System.out.println(name + " does not manage projects directly.");
    }

    public void print() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee2 {

    public Manager(String name, String address, double salary) {
        super(name, address, salary, "Manager");
    }

    public double calculateBonus() {
        return salary * 0.2; // менеджер 20% бонус
    }

    public void manageProjects() {
        System.out.println(name + " is managing company projects.");
    }
}

class Developer extends Employee2 {
    public Developer(String name, String address, double salary) {
        super(name, address, salary, "Developer");
    }

    public double calculateBonus() {
        return salary * 0.15; // разработчик 15% бонус
    }

    public void manageProjects() {
        System.out.println(name + " contributes to projects by coding.");
    }
}

class Programmer extends Employee2 {
    public Programmer(String name, String address, double salary) {
        super(name, address, salary, "Programmer");
    }

    public double calculateBonus() {
        return salary * 0.12; // программист 12% бонус
    }

    public void manageProjects() {
        System.out.println(name + " writes code for assigned tasks.");
    }
}