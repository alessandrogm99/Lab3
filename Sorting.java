import java.util.Scanner;
/**
 * Lab 3 — Sorting
 * Reads three distinct non-negative integers and prints them in ascending order
 * using nested if statements (no arrays, no library sorting).
 * Course: CISC 190 | Professor: Rico Cassoni | Author: Alessandro Greco Munoz | Date: 2025-09-21
 */
public class Sorting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter three distinct non-negative integers: ");
        int first = scanner.nextInt();
        int second = scanner.nextInt();
        int third = scanner.nextInt();
        int low, mid, high;
        if (first <= second && first <= third) {
            low = first;
            if (second <= third) { mid = second; high = third; }
            else { mid = third; high = second; }
        } else if (second <= first && second <= third) {
            low = second;
            if (first <= third) { mid = first; high = third; }
            else { mid = third; high = first; }
        } else {
            low = third;
            if (first <= second) { mid = first; high = second; }
            else { mid = second; high = first; }
        }
        System.out.printf("%d %d %d%n", low, mid, high);
    }
}