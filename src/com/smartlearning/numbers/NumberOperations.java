package com.smartlearning.numbers;

/**
 * Parent class demonstrating key Object-Oriented Programming (OOP) concepts:
 * 1. Encapsulation (private fields with public getters and setters)
 * 2. Constructors (Default, Parameterized, and Overloaded constructors)
 * 3. Constructor chaining using the 'this(...)' keyword
 * 4. Disambiguation using 'this.fieldName'
 * 5. Instance Initialization Block
 * 6. Method Overloading and Overriding (Polymorphism)
 */
public class NumberOperations {

    // Encapsulated instance fields
    private String operationName;
    private long number;
    private final int operationId;

    // Static counter shared across all instances
    private static int operationCounter = 0;

    // Instance Initialization Block
    // Runs every time a new instance is created, before any constructor body executes.
    {
        operationCounter++;
        this.operationId = operationCounter;
    }

    /**
     * Default Constructor.
     * Demonstrates constructor chaining with 'this(...)'.
     */
    public NumberOperations() {
        this("Generic Number Operation", 0L);
    }

    /**
     * Parameterized Constructor (Overloaded - 1 argument).
     *
     * @param operationName The name or label of the operation
     */
    public NumberOperations(String operationName) {
        this(operationName, 0L);
    }

    /**
     * Parameterized Constructor (Overloaded - 2 arguments).
     * Demonstrates usage of 'this' keyword to resolve variable shadowing.
     *
     * @param operationName The name or label of the operation
     * @param number        The input number to operate on
     */
    public NumberOperations(String operationName, long number) {
        this.operationName = operationName;
        this.number = number;
    }

    // ================= ENCAPSULATION: GETTERS AND SETTERS =================

    public String getOperationName() {
        return this.operationName;
    }

    public void setOperationName(String operationName) {
        if (operationName != null && !operationName.trim().isEmpty()) {
            this.operationName = operationName;
        } else {
            this.operationName = "Unnamed Operation";
        }
    }

    public long getNumber() {
        return this.number;
    }

    public void setNumber(long number) {
        this.number = number;
    }

    public int getOperationId() {
        return this.operationId;
    }

    public static int getTotalOperationsCreated() {
        return operationCounter;
    }

    // ================= METHOD OVERRIDING / POLYMORPHISM =================

    /**
     * Base execution method meant to be overridden by child classes (Runtime Polymorphism).
     */
    public void execute() {
        displayHeader();
        System.out.println("Executing base generic number operation on number: " + this.number);
    }

    /**
     * Prints a standardized decorative banner for the operation.
     */
    public void displayHeader() {
        System.out.println("\n------------------------------------------------------------");
        System.out.printf("  [#%03d] %s%n", this.operationId, this.operationName.toUpperCase());
        System.out.println("------------------------------------------------------------");
    }

    // ================= METHOD OVERLOADING (COMPILE-TIME POLYMORPHISM) =================

    /**
     * Prints operation summary (no-arg overload).
     */
    public void printSummary() {
        System.out.printf("Operation ID: #%03d | Name: %s | Primary Value: %d%n",
                this.operationId, this.operationName, this.number);
    }

    /**
     * Prints operation summary with an additional custom message (overloaded version).
     *
     * @param customNote Custom diagnostic or explanatory note
     */
    public void printSummary(String customNote) {
        printSummary();
        System.out.println("  -> Note: " + customNote);
    }

    @Override
    public String toString() {
        return String.format("NumberOperations[ID=%d, Name='%s', Value=%d]",
                operationId, operationName, number);
    }
}
