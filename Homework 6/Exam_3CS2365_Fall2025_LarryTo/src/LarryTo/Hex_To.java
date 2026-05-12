//Design another interface, Hexagon_To that:
//inherits LarryTo.H1_To
//Declares an abstract setter method that will take the input of the hexason's side length
// Declares an abstract getter method that returns the hexagons side length

import LarryTo.H1_To;
package LarryTo;
public interface Hexagon_To extends H1_To {

    // Setter for the hexagon's side length
    void setSideLength(double sideLength);

    // Getter for the hexagon's side length
    double getSideLength();
}


