package Spring;

public class Square implements Shape {
    private double side;

    public void setSide(double side) {
        this.side = side;
    }

    private AreaPrinter areaPrinter;
    public Square(AreaPrinter areaPrinter) {
        this.areaPrinter = areaPrinter;
    }

    @Override
    public double getArea() {

        return side*side;
    }

    @Override
    public void printArea() {
        areaPrinter.print("Square",getArea());

    }

}
