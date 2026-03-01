package polimorphism;

class Shape2 {
    double getArea() {
        System.out.println("Area not defined for generic shape");
        return 0;
    }

    double getPerimeter() {
        System.out.println("Perimeter not defined for generic shape");
        return 0;
    }
}

class Circle2 extends Shape2 {
    private double radius;

    Circle2(double radius) {
        this.radius = radius;
    }

    double getArea() {
        return Math.PI * radius * radius;
    }

    double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle2 extends Shape2 {
    private double length;
    private double width;

    Rectangle2(double length, double width) {
        this.length = length;
        this.width = width;
    }

    double getArea() {
        return length * width;
    }

    double getPerimeter() {
        return 2 * (length + width);
    }
}

class Triangle2 extends Shape2 {
    private double a, b, c; // стороны
    private double height;   // высота для площади по основанию a

    Triangle2(double a, double b, double c, double height) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.height = height;
    }

    double getArea() {
        return 0.5 * a * height;
    }

    double getPerimeter() {
        return a + b + c;
    }
}