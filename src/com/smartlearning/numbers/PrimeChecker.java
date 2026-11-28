package com.smartlearning.numbers;

/**
 * Child class for checking prime numbers.
 * Demonstrates:
 * - Inheritance using 'extends NumberOperations'
 * - super(...) constructor calls
 * - Method Overriding with @Override
 * - Method Overloading (isPrime() and isPrime(long))
 */
public class PrimeChecker extends NumberOperations {

    /**
     * Default constructor.
     */
    public PrimeChecker() {
        this(2L);
    }

    /**
     * Parameterized constructor.
     *
     * @param number The number to test for primality
     */
    public PrimeChecker(long number) {
        super("Prime Number Check", number);
    }

    /**
     * Checks if the instance number is prime.
     *
     * @return true if prime, false otherwise
     */
    public boolean isPrime() {
        return isPrime(getNumber());
    }

    /**
     * Overloaded helper to check any given number for primality.
     *
     * @param n the number to test
     * @return true if prime, false otherwise
     */
    public boolean isPrime(long n) {
        if (n <= 1) {
            return false;
        }
        if (n <= 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        for (long i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void execute() {
        displayHeader();
        long n = getNumber();
        System.out.println("Testing input number: " + n);

        if (n <= 1) {
            System.out.printf("Result: %d is NOT a prime number.%n", n);
            System.out.println("Explanation: Prime numbers are natural numbers strictly greater than 1 that have only two factors: 1 and themselves.");
            return;
        }

        boolean prime = isPrime(n);
        if (prime) {
            System.out.printf("Result: %d IS a prime number!%n", n);
            System.out.println("Explanation: It has no positive divisors other than 1 and itself.");
        } else {
            // Find one non-trivial divisor to show the user
            long divisor = 2;
            for (long i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    divisor = i;
                    break;
                }
            }
            System.out.printf("Result: %d is NOT a prime number (it is a composite number).%n", n);
            System.out.printf("Explanation: It is divisible by %d (e.g., %d = %d * %d).%n",
                    divisor, n, divisor, (n / divisor));
        }
    }
}
