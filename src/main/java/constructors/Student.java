package constructors;

public class Student {
    int studentId;
    String studentName;
    String grade;

    public Student() {
        this(0, "Unknown", "AA");
    }
    public Student(int studentId, String studentName, String grade) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.grade = grade;
    }
    public void print() {
        System.out.println(studentId + " " + studentName + " " + grade);
    }
}
