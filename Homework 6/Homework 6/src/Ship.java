/**
 * Ship.java
 * Base class representing a ship with name and year built.
 */
public class Ship {
    // Name of the ship
    private String name;
    // Year the ship was built
    private int year;

    /**
     * Constructor: initializes ship name and year.
     * @param name Name of the ship
     * @param year Year the ship was built
     */
    public Ship(String name, int year) {
        this.name = name;
        this.year = year;
    }

    /**
     * Gets the ship's name.
     * @return Ship name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the ship's name.
     * @param name New ship name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the year the ship was built.
     * @return Year built
     */
    public int getYear() {
        return year;
    }

    /**
     * Sets the year the ship was built.
     * @param year New year
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * Returns string representation showing name and year.
     * @return Ship information
     */
    @Override
    public String toString() {
        return "Ship Name: " + name + ", Year Built: " + year;
    }
}
