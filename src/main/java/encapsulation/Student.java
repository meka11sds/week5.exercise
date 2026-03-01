package encapsulation;

import java.util.ArrayList;

public class Student {

    private int student_id;
    private String student_name;
    private ArrayList<Integer> grades;

    public Student(int student_id, String student_name) {
        this.student_id = student_id;
        this.student_name = student_name;
        this.grades = new ArrayList<>();
    }

    public int getStudentId() {
        return student_id;
    }

    public void setStudentId(int student_id) {
        this.student_id = student_id;
    }

    public String getStudentName() {
        return student_name;
    }

    public void setStudentName(String student_name) {
        this.student_name = student_name;
    }

    public void addGrade(int grade) {
        if (grade >= 0 && grade <= 100) { //проверка оценки
            grades.add(grade);
        } else {
            System.out.println("Error: Invalid grade. Must be between 0 and 100.");
        }
    }

    public void printGrades() {
        System.out.println("Grades for " + student_name + ": " + grades);
    }
}
