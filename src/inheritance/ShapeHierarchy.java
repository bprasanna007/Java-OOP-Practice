package inheritance;

class Shape {

    void draw() {
        System.out.println("Drawing Shape");
    }
}

class Circle extends Shape {

    void circleArea() {
        System.out.println("Circle Area Calculated");
    }
}

class Rectangle extends Shape {

    void rectangleArea() {
        System.out.println("Rectangle Area Calculated");
    }
}

class Triangle extends Shape {

    void triangleArea() {
        System.out.println("Triangle Area Calculated");
    }
}

public class ShapeHierarchy {

    public static void main(String[] args) {

        Circle c = new Circle();
        Rectangle r = new Rectangle();
        Triangle t = new Triangle();

        c.draw();
        c.circleArea();

        r.draw();
        r.rectangleArea();

        t.draw();
        t.triangleArea();
    }
}