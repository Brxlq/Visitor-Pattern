public class PerimeterVisitor implements Visitor{
    public void visit(CircleElement circle) {
        System.out.println("Cirlce Circumference:");
        double circleCircumference = circle.getRadius() * circle.getPi() * 2;
        System.out.println(circleCircumference);
    }

    public void visit(RectangleElement rectangle) {
        System.out.println("Rectangle Perimeter");
        double rectanglePerimeter = (rectangle.getA() + rectangle.getB()) * 2;
        System.out.println(rectanglePerimeter);
    }

    public void visit(TriangleElement triangle) {
        System.out.println("Triangle Perimeter");
        double trianglePerimeter = triangle.getA() + triangle.getB() + triangle.getC();
        System.out.println(trianglePerimeter);
    }   
}
