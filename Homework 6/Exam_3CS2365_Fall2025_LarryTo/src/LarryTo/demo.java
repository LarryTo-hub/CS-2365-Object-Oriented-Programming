//Design a demo class:
//Create four hexagon objects:
//ob1: Initialize it with values and print the perimeter
//ob2: Use the setter method to take the input valure and print the area
//ob3: A copy of ob1 and print the area
//ob4 Use the default constructor and print the area, also call the printName method.
//create an ImmutableHexagon_To object, initialize it, and print the area

package LarryTo;

public class HexagonDemo {
    public static void main(String[] args) {
        // ob1: Initialize with values and print perimeter
        Hexagon ob1 = new Hexagon("Hexagon", 5.0);
        System.out.println("ob1 Perimeter: " + ob1.getPerimeter());

        // ob2: Use setter method to set side length and print area
        Hexagon ob2 = new Hexagon();
        ob2.setSideLength(7.0);
        System.out.println("ob2 Area: " + ob2.getArea());

        // ob3: Copy of ob1 and print area
        Hexagon ob3 = new Hexagon(ob1);
        System.out.println("ob3 Area (copy of ob1): " + ob3.getArea());

        // ob4: Use default constructor, print area and call printName
        Hexagon ob4 = new Hexagon();
        System.out.println("ob4 Area: " + ob4.getArea());
        ob4.printName();

        // ImmutableHexagon_To object, initialize and print area
        ImmutableHexagon_To imHex = new ImmutableHexagon_To("Immutable Hexagon", 8.0);
        System.out.println("ImmutableHexagon_To Area: " + imHex.getArea());
        imHex.printName();
    }
}
