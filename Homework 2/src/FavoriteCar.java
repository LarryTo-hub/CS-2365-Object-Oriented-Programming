/**
 1. Write a program that asks the user to enter the name of his or her favorite car model. Use a String variable to store the input.
 The program should display the following:

 a. The number of characters in the car name

 b. The name of the car model in all uppercase letters

 c. The name of the car model in all lowercase letters

 d. The first character in the name of the car model
 */

import java.util.Scanner;

public class FavoriteCar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Variable to store the user's favorite car model
        System.out.print("Enter your favorite car model: ");
        String carModel = input.nextLine();

        // Display number of characters
        System.out.println("Number of characters: " + carModel.length());

        // Display in uppercase
        System.out.println("Uppercase: " + carModel.toUpperCase());

        // Display in lowercase
        System.out.println("Lowercase: " + carModel.toLowerCase());

        // Display first character
        System.out.println("First character: " + carModel.charAt(0));

        input.close();
    }
}
