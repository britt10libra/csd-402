/*
 * Brittany Smith
 * December 13, 2026
 * CSD 402 - Java for Programmers
 * Module 10.2 Assignment
 * Purpose: Creates and displays two international
 * divisions and two domestic divisions using polymorphism.
 */

public class UseDivision {

    public static void main(String[] args) {

        try {
            // Create two international and two domestic divisions.
            Division[] divisions = {
                new InternationalDivision(
                    "European Operations", "1001",
                    "France", "French"),

                new InternationalDivision(
                    "Asian Operations", "1002",
                    "Japan", "Japanese"),

                new DomesticDivision(
                    "Southern Operations", "2001",
                    "Georgia"),

                new DomesticDivision(
                    "Western Operations", "2002",
                    "California")
            };

            System.out.println("Company Division Information");
            System.out.println("==============================");
            System.out.println();

            // Use polymorphism to display each division.
            for (Division division : divisions) {
                division.display();
            }

        } catch (IllegalArgumentException e) {
            // Report invalid division information to the console.
            System.err.println("Error: " + e.getMessage());
        }
    }
}