package polimorphism;

class Shape4 {
    void draw() {
        System.out.println("Drawing a shape");
    }

    double calculateArea() {
        return 0;
    }
}

class Circle4 extends Shape4 {
    double radius;

    Circle4(double radius) {
        this.radius = radius;
    }

    void draw() {
        System.out.println("Drawing a Circle");
    }

    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Cylinder extends Shape4 {
    double radius;
    double height;

    Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    void draw() {
        System.out.println("Drawing a Cylinder");
    }

    // Площадь полной поверхности цилиндра
    double calculateArea() {
        return 2 * Math.PI * radius * (radius + height);
    }
}
