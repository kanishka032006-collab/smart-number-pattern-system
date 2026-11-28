package com.smartlearning.numbers;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/**
 * Child class for generating Fibonacci sequences.
 * Demonstrates:
 * - Inheritance (extends NumberOperations)
 * - Constructor chaining and super calls
 * - Method Overriding
 * - Method Overloading
 */
public class FibonacciGenerator extends NumberOperations {

    /**
     * Default constructor.
     */
    public FibonacciGenerator() {
        this(10L);
    }

    /**
     * Parameterized constructor.
     *
     * @param terms Number of terms to generate in the sequence
     */
    public FibonacciGenerator(long terms) {
        super("Fibonacci Series Generation", terms);
    }

    /**
     * Generates list of Fibonacci terms using BigInteger to prevent integer overflow.
     *
     * @param count number of terms to produce
     * @return List of BigInteger Fibonacci terms
     */
    public List<BigInteger> generate(int count) {
        List<BigInteger> series = new ArrayList<>();
        if (count <= 0) {
            return series;
        }

        BigInteger first = BigInteger.ZERO;
        series.add(first);
        if (count == 1) {
            return series;
        }

        BigInteger second = BigInteger.ONE;
        series.add(second);

        for (int i = 2; i < count; i++) {
            BigInteger next = first.add(second);
            series.add(next);
            first = second;
            second = next;
        }

        return series;
    }

    /**
     * Overloaded generator method that also indicates whether to return formatted string.
     *
     * @param count    number of terms
     * @param delimited delimiter string (e.g. ", ")
     * @return formatted string representation
     */
    public String generate(int count, String delimited) {
        List<BigInteger> series = generate(count);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < series.size(); i++) {
            sb.append(series.get(i));
            if (i < series.size() - 1) {
                sb.append(delimited);
            }
        }
        return sb.toString();
    }

    @Override
    public void execute() {
        displayHeader();
        int count = (int) getNumber();

        if (count <= 0) {
            System.out.println("Result: Count must be at least 1 term.");
            return;
        }

        System.out.printf("Generating the first %d terms of the Fibonacci Series:%n", count);
        List<BigInteger> series = generate(count);

        System.out.println("\nSeries Sequence:");
        for (int i = 0; i < series.size(); i++) {
            System.out.printf("  Term %2d: %s%n", (i + 1), series.get(i));
        }

        System.out.println("\nCompact view:");
        System.out.println("  " + generate(count, ", "));

        // Educational explanation
        System.out.println("\nFormula: F(0) = 0, F(1) = 1, and F(n) = F(n-1) + F(n-2) for n >= 2.");
    }
}
