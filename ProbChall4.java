import java.util.Scanner;
/**
 * Lab 3 — Programming Challenge 4
 * Reads three exam scores, computes the average (double), prints average to one decimal
 * and the corresponding letter grade using if/else-if.
 * Course: CISC 190 | Professor: Rico Cassoni | Author: Alessandro Greco Munoz | Date: 2025-09-21
 */
public class ProbChall4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter three exam scores (ints): ");
        int score1 = scanner.nextInt();
        int score2 = scanner.nextInt();
        int score3 = scanner.nextInt();
        double average = (double)(score1 + score2 + score3) / 3;
        String letter;
        if (average >= 90) letter = "A";
        else if (average >= 80) letter = "B";
        else if (average >= 70) letter = "C";
        else if (average >= 60) letter = "D";
        else letter = "F";
        System.out.printf("Avg = %.1f, Letter Grade = %s%n", average, letter);
    }
}