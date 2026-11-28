package com.smartlearning.numbers;

/**
 * Child class for calculating Greatest Common Divisor (GCD) and
 * Least Common Multiple (LCM) of two numbers.
 *
 * Demonstrates:
 * - Inheritance (extends NumberOperations)
 * - Multiple fields, Encapsulation with getters/setters
 * - Overloaded constructors with 'this' and 'super'
 * - Euclidean Algorithm implementation
 * - Mathematical relationship: LCM(a, b) = (|a * b|) / GCD(a, b)
 */
public class GcdLcmCalculator extends NumberOperations {

    private long secondNumber;
    private String calculationType; // "GCD", "LCM", or "BOTH"

    /**
     * Default constructor.
     */
    public GcdLcmCalculator() {
        this(24L, 36L);
    }

    /**
     * Parameterized constructor (2 arguments, defaults to BOTH).
     *
     * @param num1 First number
     * @param num2 Second number
     */
    public GcdLcmCalculator(long num1, long num2) {
        this("GCD & LCM Calculation", num1, num2, "BOTH");
    }

    /**
     * Full Parameterized constructor.
     *
     * @param operationName  Title of operation
     * @param num1           First number
     * @param num2           Second number
     * @param calculationType Mode ("GCD", "LCM", or "BOTH")
     */
    public GcdLcmCalculator(String operationName, long num1, long num2, String calculationType) {
        super(operationName, num1);
        this.secondNumber = num2;
        this.calculationType = (calculationType != null) ? calculationType : "BOTH";
    }

    public long getSecondNumber() {
        return this.secondNumber;
    }

    public void setSecondNumber(long secondNumber) {
        this.secondNumber = secondNumber;
    }

    public String getCalculationType() {
        return this.calculationType;
    }

    public void setCalculationType(String calculationType) {
        this.calculationType = calculationType;
    }

    /**
     * Computes Greatest Common Divisor (GCD) using the Euclidean algorithm.
     *
     * @param a first number
     * @param b second number
     * @return GCD of a and b
     */
    public long calculateGcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    /**
     * Computes Least Common Multiple (LCM).
     * Formula: LCM(a, b) = (|a * b|) / GCD(a, b)
     *
     * @param a first number
     * @param b second number
     * @return LCM of a and b
     */
    public long calculateLcm(long a, long b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        long gcd = calculateGcd(a, b);
        return Math.abs(a / gcd * b);
    }

    @Override
    public void execute() {
        displayHeader();
        long num1 = getNumber();
        long num2 = this.secondNumber;

        System.out.printf("Inputs: Number 1 = %d, Number 2 = %d%n", num1, num2);

        long gcd = calculateGcd(num1, num2);
        long lcm = calculateLcm(num1, num2);

        if ("GCD".equalsIgnoreCase(this.calculationType) || "BOTH".equalsIgnoreCase(this.calculationType)) {
            System.out.println("\n--- GCD (Greatest Common Divisor) Calculation ---");
            System.out.println("Algorithm: Euclidean division algorithm");
            showEuclideanSteps(num1, num2);
            System.out.printf("Result: GCD(%d, %d) = %d%n", num1, num2, gcd);
        }

        if ("LCM".equalsIgnoreCase(this.calculationType) || "BOTH".equalsIgnoreCase(this.calculationType)) {
            System.out.println("\n--- LCM (Least Common Multiple) Calculation ---");
            System.out.println("Formula: LCM(a, b) = (|a * b|) / GCD(a, b)");
            if (num1 == 0 || num2 == 0) {
                System.out.printf("Result: LCM(%d, %d) = 0 (since one of the numbers is 0)%n", num1, num2);
            } else {
                System.out.printf("Steps: (|%d * %d|) / %d = %d / %d = %d%n",
                        num1, num2, gcd, Math.abs(num1 * num2), gcd, lcm);
                System.out.printf("Result: LCM(%d, %d) = %d%n", num1, num2, lcm);
            }
        }
    }

    private void showEuclideanSteps(long a, long b) {
        long x = Math.abs(a);
        long y = Math.abs(b);
        int step = 1;
        while (y != 0) {
            long quotient = x / y;
            long remainder = x % y;
            System.out.printf("  Step %d: %d = (%d * %d) + %d%n", step++, x, y, quotient, remainder);
            x = y;
            y = remainder;
        }
    }
}
