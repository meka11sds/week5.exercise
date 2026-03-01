package polimorphism;

class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }

    double calculateSalary() {
        System.out.println("Salary not defined for generic employee");
        return 0;
    }
}

class Manager extends Employee {
    private double basicSalary;
    private double bonus;

    Manager(String name, double basicSalary, double bonus) {
        super(name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    double calculateSalary() {
        return basicSalary + bonus;
    }
}

class Programmer extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    Programmer(String name, double hourlyRate, int hoursWorked) {
        super(name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}