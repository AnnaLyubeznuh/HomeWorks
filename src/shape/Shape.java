package shape;

public interface Shape {

    String getName();

    double getPerimeter();

    double getArea();

    String getFillColor();

    String getBorderColor();

    default void printInfo() {
        System.out.println("Фигура: " + getName());
        System.out.println("Периметр: " + getPerimeter());
        System.out.println("Площадь: " + getArea());
        System.out.println("Цвет фона: " + getFillColor());
        System.out.println("Цвет границ: " + getBorderColor());
        System.out.println();
    }

}
