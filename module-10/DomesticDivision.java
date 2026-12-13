/*
 * Brittany Smith
 * December 13, 2026
 * CSD 402 - Java for Programmers
 * Module 10.2 Assignment
 * Purpose: Represents a domestic division
 * with state location information.
 */


public class DomesticDivision extends Division {

    private final String state;

    // Constructor initializes all required division fields.
    public DomesticDivision(String divisionName,
                            String accountNumber,
                            String state) {

        super(divisionName, accountNumber);

        this.state = validateField(state, "State");
    }

    // Displays common and domestic division information.
    @Override
    public void display() {
        System.out.println("Domestic Division");
        System.out.println("------------------------------");

        displayCommonInfo();

        System.out.println("State: " + state);
        System.out.println();
    }
}