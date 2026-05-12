//Design a class Hexagon that:
//implements the Hexagon_<To> interface
//inherits the Shape class
//Has a private field side of type double
//Includes a constructor to initialize the field(s)
//Includes a no-arg constructor (dont use 0 as the default valute)
//Includes a copy constructor
//Defines a printName method that prints Hexagon Class
//Defines a getPermiter method that calculates and returns the perimeter useing the formula P = 6 * side
//Defines a getArea method that returns the area using the formula A= (3 * sqrt3/2) * side^2. ( Use 1.732 as approximate value for sqrt3)
//Provides inmplementations for all inherited methods

package LarryTo;

public class Hexagon extends Shape implements Hexagon_To {
    private double side;

    // Constructor to initialize fields
    public Hexagon(String shape, double side) {
        setShape(shape);
        this.side = side;
    }

    // No-arg constructor (using -1 to indicate no default value)
    public Hexagon() {
        this.side = -1;
        setShape("Hexagon");
    }

    // Copy constructor
    public Hexagon(Hexagon other) {
        setShape(other.shape);
        this.side = other.side;
    }

    @Override
    public void printName() {
        System.out.println("Hexagon Class");
    }

    // Calculate perimeter P = 6 * side
    public double getPerimeter() {
        return 6 * side;
    }

    // Calculate area A = (3 * sqrt(3) / 2) * side^2, sqrt3 ~ 1.732
    public double getArea() {
        return (3 * 1.732 / 2) * side * side;
    }

    // Implement setter from LarryTo.Hexagon.Hexagon_To
    @Override
    public void setSideLength(double side) {
        this.side = side;
    }

    // Implement getter from LarryTo.Hexagon.Hexagon_To
    @Override
    public double getSideLength() {
        return side;
    }

    // Implement abstract getShape method from Shape
    @Override
    public String getShape() {
        return shape;
    }

    public static interface Hexagon_To extends H1_To {

        // Setter for the hexagon's side length
        void setSideLength(double sideLength);

        // Getter for the hexagon's side length
        double getSideLength();
    }
}
