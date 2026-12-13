package Spring;

public class Circle implements Shape {

    private static final double PI = 3.14;

    private double side ;

    public void setSide(double side) {
        this.side = side;
    }
    private AreaPrinter areaprinter ;

    Circle (AreaPrinter areaprinter) {
        this.areaprinter = areaprinter;
    }



    @Override
    public void printArea() {
        areaprinter.print("circle",getArea());

    }




    @Override
    public double getArea() {
        return (PI*side * side) ;


    }


}
