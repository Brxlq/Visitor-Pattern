public class RectangleElement implements Element {
    double a;
    double b;

    public RectangleElement (double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}


