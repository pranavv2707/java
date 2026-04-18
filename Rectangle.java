import java.util.*;

/**
 * Rectangle class implementing the Shape interface.
 */
public class Rectangle implements Shape {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public void display() {
        System.out.printf("Rectangle with dimensions: %.2f x %.2f | Area: %.2f%n", width, height, calculateArea());
    }
    public void info(){
        System.out.println("This is a rectangle");
    }
}
