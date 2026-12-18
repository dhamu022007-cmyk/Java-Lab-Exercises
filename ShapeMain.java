import java.io.*;

interface ShapeInterface {
    final float pi = 3.14f;
    void calculateArea();
}

class Circle implements ShapeInterface {
    float radius;

    Circle(float radius) {
        this.radius = radius;
    }

    @Override
    public void calculateArea() {
        System.out.println("Circle Area: " + (pi * radius * radius));
    }
}

class Rectangle implements ShapeInterface {
    float length, breadth;

    Rectangle(float length, float breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public void calculateArea() {
        System.out.println("Rectangle Area: " + (length * breadth));
    }
}

public class ShapeMain {
    public static void main(String[] args) {
        Circle c = new Circle(4);
        c.calculateArea();

        Rectangle r = new Rectangle(2, 4);
        r.calculateArea();
    }
}
