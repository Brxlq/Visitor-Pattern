import java.util.Scanner;

public class CircleElement implements Element {
    double radius;
    double pi = 3.14;

    public CircleElement(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double getPi() {
        return pi;
    }


    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
