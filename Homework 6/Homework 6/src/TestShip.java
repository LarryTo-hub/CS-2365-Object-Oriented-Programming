/**
 * TestShip.java
 * Demonstrates polymorphism with Ship array containing different ship types.
 */
public class TestShip {
    /**
     * Main method: creates array of ships and displays their information.
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        // Create array of Ship objects
        Ship[] ships = new Ship[5];

        // Assign various ship types to array
        ships[0] = new Ship("USS Constitution", 1797);
        ships[1] = new CruiseShip("Harmony of the Seas", 2016, 6780);
        ships[2] = new CargoShip("Emma Maersk", 2006, 156907);
        ships[3] = new CruiseShip("Titanic", 1912, 2435);
        ships[4] = new CargoShip("MSC Gulsun", 2019, 223000);

        // Display information for each ship
        System.out.println("=== Ship Fleet Information ===\n");
        for (int i = 0; i < ships.length; i++) {
            System.out.println("Ship " + (i + 1) + ":");
            System.out.println(ships[i].toString());
            System.out.println();
        }
    }
}
