// Design an immutable class, ImmutableHexagon_To that will be similar to Hexagon class, but make it immutable:
// ImmutableHexagon_To does not have to inherit or implement any interface or class.
//Defines a printName Method that prints "Immutable Hexagon Class."

package LarryTo;

public final class ImmutableHexagon_To {
    private final double side;
    private final String shape;

    // Constructor to initialize final fields
    public ImmutableHexagon_To(String shape, double side) {
        this.shape = shape;
        this.side = side;
    }

    // No-arg constructor with a default value (e.g., side = -1)
    public ImmutableHexagon_To() {
        this.shape = "Immutable Hexagon";
        this.side = -1;
    }

    // Copy constructor
    public ImmutableHexagon_To(ImmutableHexagon_To other) {
        this.shape = other.shape;
        this.side = other.side;
    }

    public void printName() {
        System.out.println("Immutable Hexagon Class");
    }

    // Getter only, no setters to maintain immutability
    public double getSideLength() {
        return side;
    }

    public String getShape() {
        return shape;
    }

    // Calculate perimeter P = 6 * side
    public double getPerimeter() {
        return 6 * side;
    }

    // Calculate area A = (3 * sqrt(3) / 2) * side^2, sqrt3 ~ 1.732
    public double getArea() {
        return (3 * 1.732 / 2) * side * side;
    }
}
