package com.smartlearning.util;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Utility class providing safe and robust console input handling.
 * Prevents application crashes due to InputMismatchException and invalid input types.
 */
public class InputValidator {

    /**
     * Reads a valid integer from the user.
     *
     * @param scanner Scanner instance for reading input
     * @param prompt  Message to display to the user
     * @return validated integer value
     */
    public static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = scanner.nextInt();
                scanner.nextLine(); // Consume trailing newline
                return value;
            } catch (InputMismatchException e) {
                System.out.println(" [!] Invalid input! Please enter a valid whole number (integer).");
                scanner.nextLine(); // Clear invalid token
            }
        }
    }

    /**
     * Reads an integer within a specified range [min, max].
     *
     * @param scanner Scanner instance
     * @param prompt  Message to display
     * @param min     Minimum acceptable value
     * @param max     Maximum acceptable value
     * @return validated integer within bounds
     */
    public static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.printf(" [!] Value out of bounds. Please enter a number between %d and %d.%n", min, max);
        }
    }

    /**
     * Reads a positive integer (> 0).
     *
     * @param scanner Scanner instance
     * @param prompt  Message to display
     * @return positive integer
     */
    public static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println(" [!] Input must be a positive integer greater than 0. Try again.");
        }
    }

    /**
     * Reads a non-negative integer (>= 0).
     *
     * @param scanner Scanner instance
     * @param prompt  Message to display
     * @return non-negative integer
     */
    public static int readNonNegativeInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value >= 0) {
                return value;
            }
            System.out.println(" [!] Input must be 0 or a positive integer. Try again.");
        }
    }

    /**
     * Reads a valid long integer from the user.
     *
     * @param scanner Scanner instance
     * @param prompt  Message to display
     * @return validated long value
     */
    public static long readLong(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                long value = scanner.nextLong();
                scanner.nextLine(); // Consume trailing newline
                return value;
            } catch (InputMismatchException e) {
                System.out.println(" [!] Invalid input! Please enter a valid whole number (long integer).");
                scanner.nextLine(); // Clear invalid token
            }
        }
    }

    /**
     * Reads a valid non-negative long value (>= 0).
     *
     * @param scanner Scanner instance
     * @param prompt  Message to display
     * @return validated non-negative long value
     */
    public static long readNonNegativeLong(Scanner scanner, String prompt) {
        while (true) {
            long value = readLong(scanner, prompt);
            if (value >= 0) {
                return value;
            }
            System.out.println(" [!] Input must be 0 or a positive number. Try again.");
        }
    }

    /**
     * Reads a valid double floating-point value.
     *
     * @param scanner Scanner instance
     * @param prompt  Message to display
     * @return validated double value
     */
    public static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine(); // Consume trailing newline
                return value;
            } catch (InputMismatchException e) {
                System.out.println(" [!] Invalid input! Please enter a valid numeric value.");
                scanner.nextLine(); // Clear invalid token
            }
        }
    }

    /**
     * Pauses the console and waits for the user to press Enter.
     *
     * @param scanner Scanner instance
     */
    public static void pressEnterToContinue(Scanner scanner) {
        System.out.print("\nPress [ENTER] to return to the menu...");
        scanner.nextLine();
    }
}
