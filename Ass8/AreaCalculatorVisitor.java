public class AreaCalculatorVisitor implements Visitor{


    public void visit(CircleElement circle) {
        System.out.println("Cirlce Area:");
        double cirlceArea = circle.getRadius() * circle.getRadius() * circle.getPi();
        System.out.println(cirlceArea);
    }

    public void visit(RectangleElement rectangle) {
        System.out.println("Rectangle Area:");
        double rectangleArea = rectangle.getA() * rectangle.getB();
        System.out.println(rectangleArea);

    }

    public void visit(TriangleElement triangle) {
        System.out.println("Triangle Area:");
        double triangleArea = (triangle.getB() * triangle.getH()) / 2;
        System.out.println(triangleArea);
    }

}
