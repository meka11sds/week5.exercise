package constructors;
//Default Constructor
public class Cat {
    String name;
    int age;

    public Cat() {
        this.name = "Unknow";
        this.age = 0;
    }
    public void print() {
        System.out.println(name + " " + age);
    }
}