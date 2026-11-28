package com.smartlearning.numbers;

/**
 * Child class for reversing digits of a number.
 * Demonstrates:
 * - Inheritance (extends NumberOperations)
 * - Constructor chaining and super calls
 * - Method Overriding
 * - Method Overloading
 */
public class NumberReverser extends NumberOperations {

    /**
     * Default constructor.
     */
    public NumberReverser() {
        this(98765L);
    }

    /**
     * Parameterized constructor.
     *
     * @param number The number to reverse
     */
    public NumberReverser(long number) {
        super("Number Reversal", number);
    }

    /**
     * Reverses the instance number.
     *
     * @return reversed number
     */
    public long reverse() {
        return reverse(getNumber());
    }

    /**
     * Overloaded method to reverse any long number.
     *
     * @param n the number to reverse
     * @return reversed number preserving sign
     */
    public long reverse(long n) {
        boolean isNegative = n < 0;
        long temp = Math.abs(n);
        long reversed = 0;

        while (temp > 0) {
            long digit = temp % 10;
            reversed = (reversed * 10) + digit;
            temp /= 10;
        }

        return isNegative ? -reversed : reversed;
    }

    @Override
    public void execute() {
        displayHeader();
        long n = getNumber();

        System.out.println("Original Number : " + n);

        boolean isNegative = n < 0;
        long temp = Math.abs(n);
        long reversed = 0;

        System.out.println("\nStep-by-Step Digit Extraction:");
        int step = 1;
        while (temp > 0) {
            long digit = temp % 10;
            long oldReversed = reversed;
            reversed = (reversed * 10) + digit;
            System.out.printf("  Step %d: Remainder digit = %d | (%d * 10) + %d = %d | Remaining = %d%n",
                    step++, digit, oldReversed, digit, reversed, (temp / 10));
            temp /= 10;
        }

        if (isNegative) {
            reversed = -reversed;
            System.out.println("  Preserving negative sign: Result becomes " + reversed);
        }

        System.out.println("\nFinal Result:");
        System.out.printf("  Reversed of %d is %d%n", n, reversed);
    }
}
