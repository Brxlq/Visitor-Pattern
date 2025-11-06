public class Main {
    public static void main(String[] args) {
        Element circle = new CircleElement(3);
        Element rectangle = new RectangleElement(4, 3);
        Element triangle = new TriangleElement(5, 5, 5, 6);

        AreaCalculatorVisitor area = new AreaCalculatorVisitor();
        PerimeterVisitor perimeter = new PerimeterVisitor();

        triangle.accept(area);
        triangle.accept(perimeter);

        circle.accept(area);
        circle.accept(perimeter);

        rectangle.accept(area);
        rectangle.accept(perimeter);
    }
}
