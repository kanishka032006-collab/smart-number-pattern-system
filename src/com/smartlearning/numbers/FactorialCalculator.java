package com.smartlearning.numbers;

import java.math.BigInteger;

/**
 * Child class for calculating factorials of numbers.
 * Demonstrates:
 * - Inheritance (extends NumberOperations)
 * - Constructor chaining and super constructor calls
 * - Method Overriding
 * - Method Overloading
 * - Handling potential arithmetic overflow using BigInteger
 */
public class FactorialCalculator extends NumberOperations {

    /**
     * Default constructor.
     */
    public FactorialCalculator() {
        this(5L);
    }

    /**
     * Parameterized constructor.
     *
     * @param number Non-negative number whose factorial is to be computed
     */
    public FactorialCalculator(long number) {
        super("Factorial Calculation", number);
    }

    /**
     * Calculates factorial of the instance number.
     *
     * @return factorial as BigInteger
     */
    public BigInteger calculateFactorial() {
        return calculateFactorial(getNumber());
    }

    /**
     * Overloaded method to calculate factorial of any long.
     *
     * @param n non-negative number
     * @return factorial as BigInteger
     */
    public BigInteger calculateFactorial(long n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        BigInteger result = BigInteger.ONE;
        for (long i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    @Override
    public void execute() {
        displayHeader();
        long n = getNumber();

        if (n < 0) {
            System.out.println("Result: Undefined!");
            System.out.println("Explanation: Factorial is only defined for non-negative integers (n >= 0).");
            return;
        }

        System.out.printf("Calculating factorial: %d! (read as '%d factorial')%n", n, n);

        if (n == 0 || n == 1) {
            System.out.printf("Result: %d! = 1%n", n);
            System.out.println("Explanation: By mathematical convention, 0! = 1 and 1! = 1.");
            return;
        }

        BigInteger fact = calculateFactorial(n);

        // Display brief multiplication sequence
        if (n <= 12) {
            StringBuilder expr = new StringBuilder();
            for (long i = n; i >= 1; i--) {
                expr.append(i);
                if (i > 1) expr.append(" * ");
            }
            System.out.println("Steps: " + expr + " = " + fact);
        } else {
            System.out.println("Steps: " + n + " * " + (n - 1) + " * ... * 2 * 1");
        }

        System.out.printf("Result: %d! = %s%n", n, fact.toString());
    }
}
