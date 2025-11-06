public class TriangleElement implements Element {
    double a;
    double b;
    double c;
    double h;

    public TriangleElement (double a, double b, double c, double h) {
        this.b = b;
        this.h = h;
        this.a = a;
        this.c = c;
    }

    public double getB() {
        return b;
    }

    public double getH() {
        return h;
    }

    public double getA() {
        return a;
    }

    public double getC() {
        return c;
    }


    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
    
}
