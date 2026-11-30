/**
 * Brittany Smith
 * November 29, 2026
 * Module 8.2 Programming Assignment
 * CSD-402 Java for Programmers
 *
 * This program accepts integers from the user,
 * stores them in an ArrayList, and displays
 * the largest value. It also tests the max
 * method using different input scenarios.
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class BrittanyArrayListTest {

    /**
     * Returns the largest integer in the list.
     * Returns 0 if the list is empty.
     *
     * @param list the list of integers
     * @return the largest integer or 0
     */
    public static Integer max(ArrayList<Integer> list) {
        if (list.isEmpty()) {
            return 0;
        }

        Integer largest = list.get(0);

        for (Integer number : list) {
            if (number > largest) {
                largest = number;
            }
        }

        return largest;
    }
/**
 * Collects user input, displays the largest integer,
 * and runs additional method tests.
 *
 * @param args command-line arguments
 */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers (enter 0 to stop):");

        // Collect integers and validate user input.
        while (input.hasNext()) {
            if (!input.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                input.next();
                continue;
            }

            int number = input.nextInt();
            numbers.add(number);

            if (number == 0) {
                break;
            }
        }

        // Display the list and its largest value.
        System.out.println("Integers entered: " + numbers);
        System.out.println("Largest value: " + max(numbers));

        // Additional tests for the max method.
        System.out.println("\nAdditional Method Tests:");

        testMax("Positive numbers",
                new ArrayList<>(Arrays.asList(10, 25, 5)), 25);

        testMax("Negative numbers",
                new ArrayList<>(Arrays.asList(-10, -3, -20)), -3);

        testMax("Empty list",
                new ArrayList<>(), 0);

        testMax("Single value",
                new ArrayList<>(Arrays.asList(7)), 7);

        testMax("Duplicate values",
                new ArrayList<>(Arrays.asList(8, 8, 2)), 8);

        testMax("Zero only",
                new ArrayList<>(Arrays.asList(0)), 0);

        testMax("Integer limits",
                new ArrayList<>(Arrays.asList(
                        Integer.MIN_VALUE, Integer.MAX_VALUE)),
                Integer.MAX_VALUE);

        input.close();
    }

    /**
 * Compares the actual result with the expected result.
 *
 * @param testName the name of the test
 * @param list the list of integers being tested
 * @param expected the expected largest value
 */
    public static void testMax(String testName,
            ArrayList<Integer> list, int expected) {

        Integer actual = max(list);

        System.out.println(testName
                + " | Expected: " + expected
                + " | Actual: " + actual
                + " | " + (actual.equals(expected)
                        ? "PASS" : "FAIL"));
    }
}