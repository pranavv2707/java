import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Java Shape Interface Demonstration ---");

        // List of shapes using the interface
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5.0));
        shapes.add(new Rectangle(4.0, 6.0));
        shapes.add(new Circle(2.5));

        // Processing shapes polymorphically
        for (Shape shape : shapes) {
            shape.display();
            shape.info();
        }

        System.out.println("Processing complete! 🚀");
    }
}
