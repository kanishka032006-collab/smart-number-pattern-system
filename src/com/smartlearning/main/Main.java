package com.smartlearning.main;

import com.smartlearning.math.BasicMathOperations;
import com.smartlearning.numbers.ArmstrongChecker;
import com.smartlearning.numbers.DigitSumCalculator;
import com.smartlearning.numbers.FactorialCalculator;
import com.smartlearning.numbers.FibonacciGenerator;
import com.smartlearning.numbers.GcdLcmCalculator;
import com.smartlearning.numbers.NumberOperations;
import com.smartlearning.numbers.NumberReverser;
import com.smartlearning.numbers.PalindromeChecker;
import com.smartlearning.numbers.PrimeChecker;
import com.smartlearning.oop.OOPDemo;
import com.smartlearning.patterns.PatternGenerator;
import com.smartlearning.util.InputValidator;

import java.util.Scanner;

/**
 * Main application class containing the interactive console menu system.
 */
public class Main {

    private static final PatternGenerator patternGenerator = new PatternGenerator();
    private static final BasicMathOperations mathOperations = new BasicMathOperations();
    private static final OOPDemo oopDemo = new OOPDemo();

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("  Welcome to the Smart Number & Pattern Learning System!    ");
        System.out.println("  A comprehensive interactive Java OOP educational toolkit. ");
        System.out.println("============================================================");

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                displayMainMenu();
                int choice = InputValidator.readIntInRange(scanner, "Enter your choice (1-5): ", 1, 5);

                switch (choice) {
                    case 1 -> handleNumberOperationsMenu(scanner);
                    case 2 -> handlePatternGenerationMenu(scanner);
                    case 3 -> handleMathematicalOperationsMenu(scanner);
                    case 4 -> handleOOPDemoMenu(scanner);
                    case 5 -> {
                        System.out.println("\nThank you for using the Smart Number & Pattern Learning System!");
                        System.out.println("Exiting application. Happy coding!");
                        running = false;
                    }
                    default -> System.out.println("Invalid selection. Please try again.");
                }
            }
        }
    }

    private static void displayMainMenu() {
        System.out.println("\n===== SMART NUMBER & PATTERN SYSTEM =====");
        System.out.println("1. Number Operations");
        System.out.println("2. Pattern Generation");
        System.out.println("3. Mathematical Operations");
        System.out.println("4. OOP Demonstration");
        System.out.println("5. Exit");
        System.out.println("=========================================");
    }

    // =========================================================================
    // 1. NUMBER OPERATIONS SUBMENU
    // =========================================================================
    private static void handleNumberOperationsMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- [1] NUMBER OPERATIONS MODULE ---");
            System.out.println("1. Check Prime Number");
            System.out.println("2. Find Factorial of a Number");
            System.out.println("3. Generate Fibonacci Series");
            System.out.println("4. Check Armstrong Number");
            System.out.println("5. Check Palindrome Number");
            System.out.println("6. Reverse a Number");
            System.out.println("7. Calculate Sum of Digits");
            System.out.println("8. Find GCD of Two Numbers");
            System.out.println("9. Find LCM of Two Numbers");
            System.out.println("10. Return to Main Menu");
            System.out.println("------------------------------------");

            int choice = InputValidator.readIntInRange(scanner, "Select an operation (1-10): ", 1, 10);

            // Utilizing Runtime Polymorphism with modern rule switch expression
            NumberOperations operation = switch (choice) {
                case 1 -> {
                    long num = InputValidator.readLong(scanner, "Enter a number to check if prime: ");
                    yield new PrimeChecker(num);
                }
                case 2 -> {
                    long num = InputValidator.readNonNegativeLong(scanner, "Enter a non-negative number for factorial (e.g. 0-25): ");
                    yield new FactorialCalculator(num);
                }
                case 3 -> {
                    int terms = InputValidator.readPositiveInt(scanner, "Enter number of Fibonacci terms to generate (e.g. 10): ");
                    yield new FibonacciGenerator(terms);
                }
                case 4 -> {
                    long num = InputValidator.readLong(scanner, "Enter a number to check if Armstrong: ");
                    yield new ArmstrongChecker(num);
                }
                case 5 -> {
                    long num = InputValidator.readLong(scanner, "Enter a number to check if Palindrome: ");
                    yield new PalindromeChecker(num);
                }
                case 6 -> {
                    long num = InputValidator.readLong(scanner, "Enter a number to reverse: ");
                    yield new NumberReverser(num);
                }
                case 7 -> {
                    long num = InputValidator.readLong(scanner, "Enter a number to calculate sum of digits: ");
                    yield new DigitSumCalculator(num);
                }
                case 8 -> {
                    long n1 = InputValidator.readLong(scanner, "Enter first number: ");
                    long n2 = InputValidator.readLong(scanner, "Enter second number: ");
                    yield new GcdLcmCalculator("Greatest Common Divisor (GCD)", n1, n2, "GCD");
                }
                case 9 -> {
                    long n1 = InputValidator.readLong(scanner, "Enter first number: ");
                    long n2 = InputValidator.readLong(scanner, "Enter second number: ");
                    yield new GcdLcmCalculator("Least Common Multiple (LCM)", n1, n2, "LCM");
                }
                case 10 -> {
                    back = true;
                    yield null;
                }
                default -> null;
            };

            if (operation != null) {
                // Dynamic method dispatch executes child's overridden execute()
                operation.execute();
                InputValidator.pressEnterToContinue(scanner);
            }
        }
    }

    // =========================================================================
    // 2. PATTERN GENERATION SUBMENU
    // =========================================================================
    private static void handlePatternGenerationMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- [2] PATTERN GENERATION MODULE ---");
            System.out.println("1. Right-Angled Star Pattern");
            System.out.println("2. Inverted Star Pattern");
            System.out.println("3. Pyramid Star Pattern");
            System.out.println("4. Diamond Star Pattern");
            System.out.println("5. Number Triangle Pattern");
            System.out.println("6. Floyd's Triangle");
            System.out.println("7. Inverted Number Pattern");
            System.out.println("8. Return to Main Menu");
            System.out.println("-------------------------------------");

            int choice = InputValidator.readIntInRange(scanner, "Select a pattern (1-8): ", 1, 8);

            if (choice == 8) {
                back = true;
                continue;
            }

            int rows = InputValidator.readIntInRange(scanner, "Enter number of rows (1 to 20): ", 1, 20);

            switch (choice) {
                case 1 -> patternGenerator.generateRightAngledStar(rows);
                case 2 -> patternGenerator.generateInvertedStar(rows);
                case 3 -> patternGenerator.generatePyramidStar(rows);
                case 4 -> patternGenerator.generateDiamondStar(rows);
                case 5 -> patternGenerator.generateNumberTriangle(rows);
                case 6 -> patternGenerator.generateFloydsTriangle(rows);
                case 7 -> patternGenerator.generateInvertedNumberPattern(rows);
                default -> System.out.println("Invalid pattern selection.");
            }

            InputValidator.pressEnterToContinue(scanner);
        }
    }

    // =========================================================================
    // 3. BASIC MATHEMATICAL OPERATIONS SUBMENU
    // =========================================================================
    private static void handleMathematicalOperationsMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- [3] BASIC MATHEMATICAL OPERATIONS MODULE ---");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Even or Odd Check");
            System.out.println("6. Positive or Negative Check");
            System.out.println("7. Return to Main Menu");
            System.out.println("-------------------------------------------------");

            int choice = InputValidator.readIntInRange(scanner, "Select an operation (1-7): ", 1, 7);

            switch (choice) {
                case 1 -> {
                    System.out.println("\n[Addition] Enter two numbers:");
                    double a = InputValidator.readDouble(scanner, "  Number 1: ");
                    double b = InputValidator.readDouble(scanner, "  Number 2: ");
                    double result = mathOperations.add(a, b);
                    System.out.printf("Result: %.4f + %.4f = %.4f%n", a, b, result);
                }
                case 2 -> {
                    System.out.println("\n[Subtraction] Enter two numbers:");
                    double a = InputValidator.readDouble(scanner, "  Number 1: ");
                    double b = InputValidator.readDouble(scanner, "  Number 2: ");
                    double result = mathOperations.subtract(a, b);
                    System.out.printf("Result: %.4f - %.4f = %.4f%n", a, b, result);
                }
                case 3 -> {
                    System.out.println("\n[Multiplication] Enter two numbers:");
                    double a = InputValidator.readDouble(scanner, "  Number 1: ");
                    double b = InputValidator.readDouble(scanner, "  Number 2: ");
                    double result = mathOperations.multiply(a, b);
                    System.out.printf("Result: %.4f * %.4f = %.4f%n", a, b, result);
                }
                case 4 -> {
                    System.out.println("\n[Division] Enter dividend and divisor:");
                    double a = InputValidator.readDouble(scanner, "  Dividend (numerator): ");
                    double b = InputValidator.readDouble(scanner, "  Divisor (denominator): ");
                    try {
                        double result = mathOperations.divide(a, b);
                        System.out.printf("Result: %.4f / %.4f = %.4f%n", a, b, result);
                    } catch (ArithmeticException e) {
                        System.out.println(" [!] Arithmetic Error: " + e.getMessage());
                    }
                }
                case 5 -> {
                    long num = InputValidator.readLong(scanner, "\nEnter whole number to check Even or Odd: ");
                    System.out.println("Result: " + mathOperations.checkEvenOrOdd(num));
                }
                case 6 -> {
                    double num = InputValidator.readDouble(scanner, "\nEnter number to check Positive or Negative: ");
                    System.out.println("Result: " + mathOperations.checkPositiveOrNegative(num));
                }
                case 7 -> back = true;
                default -> System.out.println("Invalid operation selection.");
            }

            if (!back) {
                InputValidator.pressEnterToContinue(scanner);
            }
        }
    }

    // =========================================================================
    // 4. OOP DEMONSTRATION SUBMENU
    // =========================================================================
    private static void handleOOPDemoMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- [4] OBJECT-ORIENTED PROGRAMMING (OOP) DEMONSTRATION ---");
            System.out.println("1. Demonstrate Classes and Objects");
            System.out.println("2. Demonstrate Constructors & 'this' Keyword");
            System.out.println("3. Demonstrate Instance Initialization Block");
            System.out.println("4. Demonstrate Inheritance");
            System.out.println("5. Demonstrate Polymorphism (Overriding & Overloading)");
            System.out.println("6. Demonstrate Encapsulation");
            System.out.println("7. Run ALL OOP Demonstrations");
            System.out.println("8. Return to Main Menu");
            System.out.println("----------------------------------------------------------");

            int choice = InputValidator.readIntInRange(scanner, "Select a demonstration (1-8): ", 1, 8);

            switch (choice) {
                case 1 -> oopDemo.demonstrateClassesAndObjects();
                case 2 -> oopDemo.demonstrateConstructorsAndThis();
                case 3 -> oopDemo.demonstrateInstanceInitBlock();
                case 4 -> oopDemo.demonstrateInheritance();
                case 5 -> oopDemo.demonstratePolymorphism();
                case 6 -> oopDemo.demonstrateEncapsulation();
                case 7 -> oopDemo.runAllDemonstrations();
                case 8 -> back = true;
                default -> System.out.println("Invalid demonstration selection.");
            }

            if (!back) {
                InputValidator.pressEnterToContinue(scanner);
            }
        }
    }
}
