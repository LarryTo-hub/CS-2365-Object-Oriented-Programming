/**
 * CruiseShip.java
 * Represents a cruise ship with passenger capacity.
 * Extends the Ship class.
 */
public class CruiseShip extends Ship {
    // Maximum number of passengers
    private int maxPassengers;

    /**
     * Constructor: initializes cruise ship with name, year, and passenger capacity.
     * @param name Name of the ship
     * @param year Year the ship was built
     * @param maxPassengers Maximum passenger capacity
     */
    public CruiseShip(String name, int year, int maxPassengers) {
        super(name, year);
        this.maxPassengers = maxPassengers;
    }

    /**
     * Gets the maximum passenger capacity.
     * @return Maximum number of passengers
     */
    public int getMaxPassengers() {
        return maxPassengers;
    }

    /**
     * Sets the maximum passenger capacity.
     * @param maxPassengers New maximum capacity
     */
    public void setMaxPassengers(int maxPassengers) {
        this.maxPassengers = maxPassengers;
    }

    /**
     * Returns string showing ship name and passenger capacity.
     * @return Cruise ship information
     */
    @Override
    public String toString() {
        return "Ship Name: " + getName() + ", Max Passengers: " + maxPassengers;
    }
}
