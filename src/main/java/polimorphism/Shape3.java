package polimorphism;

class Shape3 {
    void draw() {
        System.out.println("Drawing a generic shape");
    }

    double calculateArea() {
        System.out.println("Area not defined for generic shape");
        return 0;
    }
}

class Circle3 extends Shape3 {
    private double radius;

    Circle3(double radius) {
        this.radius = radius;
    }

    void draw() {
        System.out.println("Drawing a Circle");
    }

    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Square extends Shape3 {
    private double side;

    Square(double side) {
        this.side = side;
    }

    void draw() {
        System.out.println("Drawing a Square");
    }

    double calculateArea() {
        return side * side;
    }
}

class Triangle3 extends Shape3 {
    private double base;
    private double height;

    Triangle3(double base, double height) {
        this.base = base;
        this.height = height;
    }

    void draw() {
        System.out.println("Drawing a Triangle");
    }

    double calculateArea() {
        return 0.5 * base * height;
    }
}