/**
 * CargoShip.java
 * Represents a cargo ship with tonnage capacity.
 * Extends the Ship class.
 */
public class CargoShip extends Ship {
    // Maximum cargo capacity in tonnage
    private int maxTonnage;

    /**
     * Constructor: initializes cargo ship with name, year, and tonnage.
     * @param name Name of the ship
     * @param year Year the ship was built
     * @param maxTonnage Maximum cargo capacity in tons
     */
    public CargoShip(String name, int year, int maxTonnage) {
        super(name, year);
        this.maxTonnage = maxTonnage;
    }

    /**
     * Gets the maximum cargo capacity.
     * @return Maximum tonnage
     */
    public int getMaxTonnage() {
        return maxTonnage;
    }

    /**
     * Sets the maximum cargo capacity.
     * @param maxTonnage New maximum tonnage
     */
    public void setMaxTonnage(int maxTonnage) {
        this.maxTonnage = maxTonnage;
    }

    /**
     * Returns string showing ship name and cargo capacity.
     * @return Cargo ship information
     */
    @Override
    public String toString() {
        return "Ship Name: " + getName() + ", Cargo Capacity: " + maxTonnage + " tons";
    }
}
