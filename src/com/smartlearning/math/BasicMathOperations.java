package com.smartlearning.math;

/**
 * Class providing basic mathematical operations and classifications.
 * Demonstrates:
 * - Constructors and Overloading
 * - Use of 'this' keyword
 * - Instance Initialization Block
 * - Method Overloading (e.g. integer vs floating-point addition)
 * - Exception handling for ArithmeticException (division by zero)
 */
public class BasicMathOperations {

    private String calculatorModel;
    private int operationCount;

    // Instance Initialization Block
    {
        operationCount = 0;
    }

    /**
     * Default constructor.
     */
    public BasicMathOperations() {
        this("SmartMath Engine v2.0");
    }

    /**
     * Parameterized constructor.
     * Demonstrates 'this' to resolve variable shadowing.
     *
     * @param calculatorModel model or label for this calculator
     */
    public BasicMathOperations(String calculatorModel) {
        this.calculatorModel = (calculatorModel != null) ? calculatorModel : "Default Math Engine";
    }

    public String getCalculatorModel() {
        return this.calculatorModel;
    }

    public void setCalculatorModel(String calculatorModel) {
        this.calculatorModel = calculatorModel;
    }

    public int getOperationCount() {
        return this.operationCount;
    }

    // ================= ADDITION (OVERLOADED) =================

    public int add(int a, int b) {
        this.operationCount++;
        return a + b;
    }

    public double add(double a, double b) {
        this.operationCount++;
        return a + b;
    }

    public double add(double a, double b, double c) {
        this.operationCount++;
        return a + b + c;
    }

    // ================= SUBTRACTION (OVERLOADED) =================

    public int subtract(int a, int b) {
        this.operationCount++;
        return a - b;
    }

    public double subtract(double a, double b) {
        this.operationCount++;
        return a - b;
    }

    // ================= MULTIPLICATION (OVERLOADED) =================

    public long multiply(int a, int b) {
        this.operationCount++;
        return (long) a * b;
    }

    public double multiply(double a, double b) {
        this.operationCount++;
        return a * b;
    }

    // ================= DIVISION =================

    /**
     * Performs division with explicit zero-divisor check and exception throwing.
     *
     * @param dividend numerator
     * @param divisor  denominator
     * @return quotient
     * @throws ArithmeticException if divisor is zero
     */
    public double divide(double dividend, double divisor) {
        this.operationCount++;
        if (divisor == 0.0) {
            throw new ArithmeticException("Division by zero is mathematically undefined.");
        }
        return dividend / divisor;
    }

    // ================= EVEN OR ODD =================

    /**
     * Checks if a number is even or odd.
     *
     * @param n whole number
     * @return string explanation
     */
    public String checkEvenOrOdd(long n) {
        this.operationCount++;
        if (n % 2 == 0) {
            return String.format("%d is an EVEN number (divisible by 2 without remainder).", n);
        } else {
            return String.format("%d is an ODD number (leaves a remainder of 1 when divided by 2).", n);
        }
    }

    // ================= POSITIVE OR NEGATIVE =================

    /**
     * Classifies a number as positive, negative, or zero.
     *
     * @param n numeric value
     * @return classification message
     */
    public String checkPositiveOrNegative(double n) {
        this.operationCount++;
        if (n > 0) {
            return String.format("%.2f is POSITIVE (> 0).", n);
        } else if (n < 0) {
            return String.format("%.2f is NEGATIVE (< 0).", n);
        } else {
            return "The number is ZERO (neither positive nor negative).";
        }
    }
}
