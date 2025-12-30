/**
 * Liskov Substitution Principle (LSP)
 * Subclass should be substitutable for their base class.
 */

// ❌ Bad: Square violates LSP
class Rectangle {
    protected int width;
    protected int height;

    public void setWidth(int w) {
        width = w;
    }

    public void setHeight(int h) {
        height = h;
    }

    public int getArea() {
        return width * height;
    }
}

class Square extends Rectangle {
    public void setWidth(int w) {
        width = w;
        height = w; // Violates expectation
    }
}

// ✅ Good: Separate hierarchies
interface Shape {
    int getArea();
}

class Rectangle implements Shape {
    private int width, height;

    public Rectangle(int w, int h) {
        width = w;
        height = h;
    }

    public int getArea() {
        return width * height;
    }
}

class Square implements Shape {
    private int side;

    public Square(int s) {
        side = s;
    }

    public int getArea() {
        return side * side;
    }
}

public class LiskovSubstitutionPrinciple {
    public static void main(String[] args) {
        Shape rect = new Rectangle(5, 4);
        Shape square = new Square(4);

        System.out.println("Rectangle area: " + rect.getArea());
        System.out.println("Square area: " + square.getArea());
    }
}