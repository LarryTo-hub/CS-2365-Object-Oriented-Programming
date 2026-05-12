/**
 * This program plays a word game where the user provides details such as
 * their name, age, city, college, profession, animal, and pet’s name.
 * The program uses these inputs to generate a short story.
 */
import java.util.Scanner;

public class WordGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Variable to store the user's name
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        // Variable to store the user's age
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        input.nextLine(); // consume newline

        // Variable to store the city
        System.out.print("Enter a city: ");
        String city = input.nextLine();

        // Variable to store the college
        System.out.print("Enter a college: ");
        String college = input.nextLine();

        // Variable to store the profession
        System.out.print("Enter a profession: ");
        String profession = input.nextLine();

        // Variable to store the type of animal
        System.out.print("Enter a type of animal: ");
        String animal = input.nextLine();

        // Variable to store the pet’s name
        System.out.print("Enter a pet's name: ");
        String petName = input.nextLine();

        // Display story
        System.out.println("\nThere once was a person named " + name + " who lived in " + city +
                ". At the age of " + age + ", " + name + " went to college at " + college +
                ". " + name + " graduated and went to work as a " + profession +
                ". Then, " + name + " adopted a(n) " + animal + " named " + petName +
                ". They both lived happily ever after!");

        input.close();
    }
}
