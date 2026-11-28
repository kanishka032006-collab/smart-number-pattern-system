package com.smartlearning.numbers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Child class for calculating the sum of digits of a number.
 * Demonstrates:
 * - Inheritance (extends NumberOperations)
 * - Constructor chaining and super calls
 * - Method Overriding
 * - Method Overloading
 */
public class DigitSumCalculator extends NumberOperations {

    /**
     * Default constructor.
     */
    public DigitSumCalculator() {
        this(12345L);
    }

    /**
     * Parameterized constructor.
     *
     * @param number The number whose digit sum is to be calculated
     */
    public DigitSumCalculator(long number) {
        super("Sum of Digits Calculation", number);
    }

    /**
     * Calculates sum of digits for the instance number.
     *
     * @return sum of digits
     */
    public long calculateSum() {
        return calculateSum(getNumber());
    }

    /**
     * Overloaded method to calculate sum of digits for any long number.
     *
     * @param n input number
     * @return sum of digits
     */
    public long calculateSum(long n) {
        long temp = Math.abs(n);
        long sum = 0;
        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }
        return sum;
    }

    @Override
    public void execute() {
        displayHeader();
        long n = getNumber();
        long temp = Math.abs(n);

        System.out.println("Input Number : " + n);

        if (temp == 0) {
            System.out.println("Result: Sum of digits of 0 is 0.");
            return;
        }

        List<Long> digits = new ArrayList<>();
        long sum = 0;

        while (temp > 0) {
            long d = temp % 10;
            digits.add(d);
            sum += d;
            temp /= 10;
        }

        // Reverse digits list to present from left to right (most significant to least significant)
        Collections.reverse(digits);

        StringBuilder expr = new StringBuilder();
        for (int i = 0; i < digits.size(); i++) {
            expr.append(digits.get(i));
            if (i < digits.size() - 1) {
                expr.append(" + ");
            }
        }

        System.out.printf("Individual Digits : %s%n", digits);
        System.out.printf("Addition Steps    : %s = %d%n", expr, sum);
        System.out.printf("Final Result      : Sum of digits of %d is %d%n", n, sum);
    }
}
