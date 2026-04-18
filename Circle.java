import java.util.*;
import java.math.*;


public class Circle implements Shape {
    private final double radius;
    public final float pi = 3.1415f;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return pi * Math.pow(radius, 2);
    }

    @Override
    public void display() {
        System.out.printf("Circle with radius: %.2f | Area: %.2f%n", radius, calculateArea());
    }

    public void info(){
        System.out.println("This is a circle");
    }
}
