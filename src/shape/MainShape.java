package shape;

import java.util.ArrayList;
import java.util.List;


public class MainShape {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(5.0, "красный", "черный"));
        shapes.add(new Rectangle(4.0, 6.0, "синий", "красный"));
        shapes.add(new Triangle(8.0, 4.0, 5.0, "белый", "черный"));

        for (Shape shape : shapes) {
            shape.printInfo();
        }
    }
}


