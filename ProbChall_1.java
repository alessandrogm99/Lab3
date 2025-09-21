import java.util.Scanner;
/**
 * Lab 3 — Programming Challenge 1
 * Maps an integer 1..3 to a Roman numeral using switch with default.
 * Course: CISC 190 | Professor: Rico Cassoni | Author: Alessandro Greco Munoz | Date: 2025-09-21
 */
public class ProbChall_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number (1-3): ");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1: System.out.println("Roman numeral: I"); break;
            case 2: System.out.println("Roman numeral: II"); break;
            case 3: System.out.println("Roman numeral: III"); break;
            default: System.out.println("Invalid input. Please enter an integer between 1 and 3.");
        }
    }
}