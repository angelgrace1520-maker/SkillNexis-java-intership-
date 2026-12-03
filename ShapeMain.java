interface Shape {
    double area();
    double perimeter();
}

class Circle implements Shape {
    double radius = 5;

    public double area() {
        return 3.14 * radius * radius;
    }

    public double perimeter() {
        return 2 * 3.14 * radius;
    }
}

public class ShapeMain {
    public static void main(String[] args) {
        Circle c = new Circle();

        System.out.println("Area: " + c.area());
        System.out.println("Perimeter: " + c.perimeter());
    }
}