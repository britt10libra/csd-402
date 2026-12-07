/*
 * Brittany Smith
 * CSD 402
 * Module 9.2 Program 1
 * December 6, 2026
 *
 * Purpose: Demonstrate ArrayList operations,
 * exception handling, autoboxing, and
 * auto-unboxing using user input.
 * 
 * Textbook: Introduction to Java Programming, 12th Edition, Y. Daniel Liang
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ArrayListExceptionTest {

    public static void main(String[] args) {

        // Initialize the collection with 10 strings.
        ArrayList<String> fruits = new ArrayList<>(
            Arrays.asList(
                "Apple", "Banana", "Orange",
                "Strawberry", "Mango", "Pineapple",
                "Grapes", "Watermelon", "Peach",
                "Blueberry"
            )
        );

        displayFruits(fruits);

        try (Scanner input = new Scanner(System.in)) {
            selectFruit(fruits, input);
        }
    }

    /**
     * Displays the collection using a for-each loop.
     *
     * @param fruits the collection of fruit names
     */
    private static void displayFruits(
            ArrayList<String> fruits) {

        System.out.println("Fruit Collection:");

        int position = 1;

        for (String fruit : fruits) {
            System.out.println(position + ". " + fruit);
            position++;
        }
    }

    /**
     * Retrieves a selected fruit and handles invalid input.
     *
     * @param fruits the collection of fruit names
     * @param input the Scanner used to receive input
     */
    private static void selectFruit(
            ArrayList<String> fruits, Scanner input) {

        System.out.print(
            "\nEnter the number of the fruit "
            + "you would like to see again: ");

        try {
            // Handle unavailable user input.
            if (!input.hasNextLine()) {
                throw new IllegalArgumentException(
                    "No input received.");
            }

            String selection = input.nextLine().trim();

            // Convert String input using autoboxing.
            Integer choice = Integer.parseInt(selection);

            // Convert Integer to int using auto-unboxing.
            int index = choice;

            // Validate the selection before subtracting.
            if (index < 1 || index > fruits.size()) {
                throw new IndexOutOfBoundsException(
                    "Selection outside the valid range.");
            }

            System.out.println(
                "Selected fruit: " + fruits.get(index - 1));

        } catch (IndexOutOfBoundsException |
                 IllegalArgumentException e) {

            System.out.println(
                "Exception thrown: Out of Bounds");
        }
    }
}