import java.util.Scanner;
/**
 * Lab 3 — ValidDate
 * Reads mm/dd/yyyy and prints whether the date is valid; if not, explains why.
 * Implements leap year logic: (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0).
 * Course: CISC 190 | Professor: Rico Cassoni | Author: Alessandro Greco Munoz | Date: 2025-09-21
 */
public class ValidDate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useDelimiter("/");
        System.out.print("Enter date (mm/dd/yyyy): ");
        int month = scanner.nextInt();
        int day = scanner.nextInt();
        String rest = scanner.nextLine(); // like "/YYYY" + newline
        String yearStr = rest.trim();
        yearStr = yearStr.substring(1).trim(); // per instructor note
        int year = Integer.parseInt(yearStr);
        boolean isValid = false;
        String reason = "";
        if (day < 1) {
            reason = "Cannot have < 1 day in a month.";
        } else if (day > 31) {
            reason = "Cannot have more than 31 days in any month.";
        } else {
            switch (month) {
                case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                    isValid = true; break;
                case 4: case 6: case 9: case 11:
                    if (day <= 30) isValid = true;
                    else reason = "Cannot have 31 days in this month."; break;
                case 2:
                    boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                    if (leap) {
                        if (day <= 29) isValid = true;
                        else reason = "Cannot have more than 29 days in a leap year.";
                    } else {
                        if (day <= 28) isValid = true;
                        else reason = "Cannot have 29 or more days in a non-leap year.";
                    }
                    break;
                default: reason = "Months must be 1 to 12.";
            }
        }
        if (isValid) System.out.println(month + "/" + day + "/" + year + " is a valid date.");
        else System.out.println(month + "/" + day + "/" + year + " is not a valid date.  " + reason);
    }
}