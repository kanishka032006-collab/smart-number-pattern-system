package com.smartlearning.numbers;

/**
 * Child class for checking Palindrome numbers.
 * A palindrome number reads the same forwards and backwards (e.g., 121, 1331).
 *
 * Demonstrates:
 * - Inheritance (extends NumberOperations)
 * - Constructor chaining and super calls
 * - Method Overriding
 * - Method Overloading
 */
public class PalindromeChecker extends NumberOperations {

    /**
     * Default constructor.
     */
    public PalindromeChecker() {
        this(12321L);
    }

    /**
     * Parameterized constructor.
     *
     * @param number The number to test
     */
    public PalindromeChecker(long number) {
        super("Palindrome Number Check", number);
    }

    /**
     * Checks if instance number is a palindrome.
     *
     * @return true if palindrome, false otherwise
     */
    public boolean isPalindrome() {
        return isPalindrome(getNumber());
    }

    /**
     * Overloaded method to test any long number.
     *
     * @param n number to test
     * @return true if palindrome
     */
    public boolean isPalindrome(long n) {
        if (n < 0) {
            // Negative numbers have a leading minus sign, hence not symmetric
            return false;
        }

        long original = n;
        long reversed = 0;
        long temp = n;

        while (temp != 0) {
            long remainder = temp % 10;
            reversed = (reversed * 10) + remainder;
            temp /= 10;
        }

        return original == reversed;
    }

    /**
     * Overloaded method to test string representation (bonus polymorphism).
     *
     * @param s text or number string
     * @return true if palindrome
     */
    public boolean isPalindrome(String s) {
        if (s == null) return false;
        String cleaned = s.trim();
        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    @Override
    public void execute() {
        displayHeader();
        long n = getNumber();

        if (n < 0) {
            System.out.printf("Testing input: %d%n", n);
            System.out.printf("Result: %d is NOT a palindrome.%n", n);
            System.out.println("Explanation: Negative numbers start with '-' which does not match when reversed.");
            return;
        }

        long temp = n;
        long reversed = 0;
        while (temp > 0) {
            reversed = (reversed * 10) + (temp % 10);
            temp /= 10;
        }

        System.out.println("Original Number : " + n);
        System.out.println("Reversed Number : " + reversed);

        if (n == reversed) {
            System.out.printf("Result: %d IS a Palindrome Number!%n", n);
            System.out.println("Explanation: It reads identically forwards and backwards.");
        } else {
            System.out.printf("Result: %d is NOT a Palindrome Number.%n", n);
            System.out.printf("Explanation: %d != %d when digits are reversed.%n", n, reversed);
        }
    }
}
