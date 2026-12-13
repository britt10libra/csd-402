/*
 * Brittany Smith
 * December 13, 2026
 * CSD 402 - Java for Programmers
 * Module 10.2 Assignment
 * Purpose: Represents an international division
 * with country and language information.
 */

public class InternationalDivision extends Division {

    private final String country;
    private final String language;

    // Constructor initializes all required division fields.
    public InternationalDivision(String divisionName,
                                 String accountNumber,
                                 String country,
                                 String language) {

        super(divisionName, accountNumber);

        this.country = validateField(country, "Country");
        this.language = validateField(language, "Language");
    }

    // Displays common and international division information.
    @Override
    public void display() {
        System.out.println("International Division");
        System.out.println("------------------------------");

        displayCommonInfo();

        System.out.println("Country: " + country);
        System.out.println("Language: " + language);
        System.out.println();
    }
}