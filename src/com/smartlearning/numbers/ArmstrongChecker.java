package com.smartlearning.numbers;

import java.util.ArrayList;
import java.util.List;

/**
 * Child class for checking Armstrong (Narcissistic) numbers.
 * An Armstrong number is a number that is the sum of its own digits each
 * raised to the power of the number of digits.
 *
 * Demonstrates:
 * - Inheritance (extends NumberOperations)
 * - Constructor chaining and super calls
 * - Method Overriding
 * - Method Overloading
 */
public class ArmstrongChecker extends NumberOperations {

    /**
     * Default constructor.
     */
    public ArmstrongChecker() {
        this(153L);
    }

    /**
     * Parameterized constructor.
     *
     * @param number The number to test
     */
    public ArmstrongChecker(long number) {
        super("Armstrong Number Check", number);
    }

    /**
     * Checks if the stored number is an Armstrong number.
     *
     * @return true if Armstrong number, false otherwise
     */
    public boolean isArmstrong() {
        return isArmstrong(getNumber());
    }

    /**
     * Overloaded method to test any long number.
     *
     * @param n number to test
     * @return true if Armstrong number
     */
    public boolean isArmstrong(long n) {
        if (n < 0) {
            return false;
        }

        String numStr = String.valueOf(n);
        int digits = numStr.length();
        long sum = 0;
        long temp = n;

        while (temp > 0) {
            long digit = temp % 10;
            sum += Math.pow(digit, digits);
            temp /= 10;
        }

        return sum == n;
    }

    @Override
    public void execute() {
        displayHeader();
        long n = getNumber();

        if (n < 0) {
            System.out.printf("Result: %d is NOT an Armstrong number.%n", n);
            System.out.println("Explanation: Negative numbers cannot be Armstrong numbers in standard arithmetic.");
            return;
        }

        String str = String.valueOf(n);
        int numDigits = str.length();

        List<Long> powers = new ArrayList<>();
        StringBuilder calculation = new StringBuilder();
        long sum = 0;

        for (int i = 0; i < str.length(); i++) {
            int digit = Character.getNumericValue(str.charAt(i));
            long powerVal = (long) Math.pow(digit, numDigits);
            powers.add(powerVal);
            sum += powerVal;

            calculation.append(digit).append("^").append(numDigits);
            if (i < str.length() - 1) {
                calculation.append(" + ");
            }
        }

        System.out.printf("Analyzing number: %d (Total digits: %d)%n", n, numDigits);
        System.out.println("Formula: Sum of each digit raised to power " + numDigits);
        System.out.println("Calculated Powers: " + powers);
        System.out.println("Steps: " + calculation + " = " + sum);

        if (sum == n) {
            System.out.printf("Result: %d IS an Armstrong Number! (Sum %d == Number %d)%n", n, sum, n);
        } else {
            System.out.printf("Result: %d is NOT an Armstrong Number (Sum %d != Number %d)%n", n, sum, n);
        }
    }
}
