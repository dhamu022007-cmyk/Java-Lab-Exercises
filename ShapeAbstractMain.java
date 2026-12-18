import java.io.*;

abstract class ShapeAbstract{
    private double height;
    private double width;

    public void setValues(double height, double width) {
        this.height = height;
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public abstract double calculateArea();
}

class Rectangle extends ShapeAbstract {
    @Override
    public double calculateArea() {
        return getHeight() * getWidth();
    }
}

class Triangle extends ShapeAbstract {
    @Override
    public double calculateArea() {
        return (getHeight() * getWidth()) / 2;
    }
}

public class ShapeAbstractMain {
    public static void main(String[] args) {
        ShapeAbstract shape;

        Rectangle r = new Rectangle();
        shape = r;
        shape.setValues(4, 5);
        System.out.println("Rectangle Area: " + shape.calculateArea());

        Triangle t = new Triangle();
        shape = t;
        shape.setValues(5, 3);
        System.out.println("Triangle Area: " + shape.calculateArea());
    }
}
