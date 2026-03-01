package constructors;

public class ClassRoom {

    String className;
    String[] students;

    public ClassRoom(String className, String[] students) {
        this.className = className;
        this.students = students;
    }
    public void print() {
        System.out.println("Class Name: " + className);
        System.out.println("Students:");
        for (String student : students) {
            System.out.println("- " + student);
        }
    }
}