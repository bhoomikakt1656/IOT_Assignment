abstract class ShapeBase {
    abstract double area();
}

class CircleShape extends ShapeBase {
    double r;
    CircleShape(double r) { this.r = r; }
    double area() { return 3.14 * r * r; }
}

class RectangleShape extends ShapeBase {
    double l, b;
    RectangleShape(double l, double b) { this.l = l; this.b = b; }
    double area() { return l * b; }
}

public class ShapeProgram {
    public static void main(String[] args) {
        ShapeBase c = new CircleShape(5);
        ShapeBase r = new RectangleShape(4, 6);
        System.out.println(c.area());
        System.out.println(r.area());
    }
}