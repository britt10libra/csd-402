/*
 * Brittany Smith
 * CSD 402
 * Module 9.2 Program 2
 * December 6, 2026
 *
 * Purpose: Demonstrate file input/output by
 * generating, appending, and reading random
 * integers from a file.
 * 
 * Textbook: Introduction to Java Programming, 12th Edition, Y. Daniel Liang
 */

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class RandomFileTest {

    // Define constants for file and number generation.
    private static final String FILE_NAME = "data.file";
    private static final int NUMBER_COUNT = 10;
    private static final int MAX_NUMBER = 100;

    public static void main(String[] args) {

        File file = new File(FILE_NAME);

        try {
            // Create the file if it does not exist.
            if (file.createNewFile()) {
                System.out.println("New file created.");
            } else {
                System.out.println("Existing file found.");
            }

            appendNumbers(file);
            displayFileContents(file);

        } catch (IOException | SecurityException e) {
            System.out.println(
                "File error: " + e.getMessage());
        }
    }

    /**
     * Appends 10 randomly generated integers to the file.
     *
     * @param file the destination file
     * @throws IOException if a writing error occurs
     */
    private static void appendNumbers(File file)
            throws IOException {

        Random random = new Random();

        // Open the file in append mode.
        try (FileWriter writer = new FileWriter(file, true)) {

            // Separate existing data from new integers.
            if (file.length() > 0) {
                writer.write(" ");
            }

            for (int i = 0; i < NUMBER_COUNT; i++) {

                int number = random.nextInt(MAX_NUMBER) + 1;

                writer.write(number + " ");
            }
        }

        System.out.println(
            NUMBER_COUNT + " random integers added.");
    }

    /**
     * Reopens the file and displays its stored contents.
     *
     * @param file the file to be read
     * @throws IOException if a reading error occurs
     */
    private static void displayFileContents(File file)
            throws IOException {

        System.out.println("\nContents of " + FILE_NAME + ":");

        try (Scanner reader = new Scanner(file)) {

            while (reader.hasNext()) {
                System.out.print(reader.next() + " ");
            }

            // Check for errors encountered while reading.
            if (reader.ioException() != null) {
                throw reader.ioException();
            }
        }

        System.out.println();
    }
}