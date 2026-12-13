/*
 * Brittany Smith
 * December 13, 2026
 * CSD 402 - Java for Programmers
 * Module 10.2 Assignment
 * Purpose: Abstract superclass that stores common
 * division information and defines the display method.
 */

public abstract class Division {

    private final String divisionName;
    private final String accountNumber;

    // Constructor initializes the common division fields.
    public Division(String divisionName, String accountNumber) {
        this.divisionName = validateField(divisionName, "Division name");
        this.accountNumber = validateField(accountNumber, "Account number");
    }

    // Validates required fields to prevent null or empty values.
    protected static String validateField(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                fieldName + " cannot be null or empty.");
        }

        return value.trim();
    }

    // Displays information shared by all divisions.
    protected void displayCommonInfo() {
        System.out.println("Division Name: " + divisionName);
        System.out.println("Account Number: " + accountNumber);
    }

    // Requires each subclass to implement its own display method.
    public abstract void display();
}
