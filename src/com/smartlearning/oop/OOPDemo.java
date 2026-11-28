package com.smartlearning.oop;

import com.smartlearning.math.BasicMathOperations;
import com.smartlearning.numbers.ArmstrongChecker;
import com.smartlearning.numbers.FactorialCalculator;
import com.smartlearning.numbers.NumberOperations;
import com.smartlearning.numbers.PalindromeChecker;
import com.smartlearning.numbers.PrimeChecker;

/**
 * Dedicated demonstration module illustrating the core pillars and mechanics
 * of Object-Oriented Programming (OOP) in Java.
 */
public class OOPDemo {

    private String demoTitle;
    private final int demoInstanceId;
    private static int demoRunCount = 0;

    // Instance Initialization Block
    // Executed whenever an OOPDemo object is instantiated, prior to constructor body.
    {
        demoRunCount++;
        this.demoInstanceId = demoRunCount;
        System.out.println("  >>> [Instance Initialization Block] Executed! Demo instance #" + this.demoInstanceId + " initialized.");
    }

    /**
     * Default constructor.
     */
    public OOPDemo() {
        this("Comprehensive OOP Concepts Demonstration");
    }

    /**
     * Parameterized constructor demonstrating constructor overloading and 'this'.
     *
     * @param demoTitle title of the demonstration
     */
    public OOPDemo(String demoTitle) {
        this.demoTitle = demoTitle;
    }

    public String getDemoTitle() {
        return this.demoTitle;
    }

    public void setDemoTitle(String demoTitle) {
        this.demoTitle = demoTitle;
    }

    public int getDemoInstanceId() {
        return this.demoInstanceId;
    }

    // ================= 1. CLASSES AND OBJECTS =================
    public void demonstrateClassesAndObjects() {
        System.out.println("\n============================================================");
        System.out.println("  1. CONCEPT: CLASSES AND OBJECTS");
        System.out.println("============================================================");
        System.out.println("A 'Class' is a blueprint/template defining state (fields) and behavior (methods).");
        System.out.println("An 'Object' is a concrete instance of that class in memory created with 'new'.\n");

        System.out.println("Code Example:");
        System.out.println("  BasicMathOperations math = new BasicMathOperations();");
        BasicMathOperations math = new BasicMathOperations();

        System.out.println("\nAccessing methods and state through the object reference:");
        System.out.println("  math.getCalculatorModel() -> " + math.getCalculatorModel());
        System.out.println("  math.add(15, 25)          -> " + math.add(15, 25));
        System.out.println("  math.getOperationCount()  -> " + math.getOperationCount());
    }

    // ================= 2. CONSTRUCTORS AND 'this' KEYWORD =================
    public void demonstrateConstructorsAndThis() {
        System.out.println("\n============================================================");
        System.out.println("  2. CONCEPT: CONSTRUCTORS & 'this' KEYWORD");
        System.out.println("============================================================");
        System.out.println("Constructors initialize new objects. Java supports Constructor Overloading");
        System.out.println("and Constructor Chaining using the 'this(...)' call.\n");

        System.out.println("1) Default Constructor (chains to parameterized via this(\"...\")): ");
        NumberOperations op1 = new NumberOperations();
        op1.printSummary();

        System.out.println("\n2) Overloaded Parameterized Constructor (1 argument):");
        NumberOperations op2 = new NumberOperations("Custom Prime Search");
        op2.printSummary();

        System.out.println("\n3) Overloaded Parameterized Constructor (2 arguments):");
        System.out.println("   Uses 'this.operationName = operationName' to resolve variable shadowing.");
        NumberOperations op3 = new NumberOperations("Specific Palindrome Test", 12321L);
        op3.printSummary();
    }

    // ================= 3. INSTANCE INITIALIZATION BLOCK =================
    public void demonstrateInstanceInitBlock() {
        System.out.println("\n============================================================");
        System.out.println("  3. CONCEPT: INSTANCE INITIALIZATION BLOCK");
        System.out.println("============================================================");
        System.out.println("An Instance Initialization Block { ... } runs every time an object is");
        System.out.println("created, BEFORE any constructor body runs.");
        System.out.println("It is ideal for common initialization logic shared among all constructors.\n");

        System.out.println("Current total NumberOperations created so far: " + NumberOperations.getTotalOperationsCreated());
        System.out.println("Creating new instance 'new NumberOperations(\"Block Demo\", 999L)'...");
        NumberOperations testOp = new NumberOperations("Block Demo", 999L);
        System.out.printf("Instance created with Auto-generated ID: #%03d%n", testOp.getOperationId());
        System.out.println("Updated total NumberOperations created: " + NumberOperations.getTotalOperationsCreated());
    }

    // ================= 4. INHERITANCE =================
    public void demonstrateInheritance() {
        System.out.println("\n============================================================");
        System.out.println("  4. CONCEPT: INHERITANCE (IS-A RELATIONSHIP)");
        System.out.println("============================================================");
        System.out.println("Inheritance allows a child (subclass) to inherit fields and methods from a");
        System.out.println("parent (superclass) using the 'extends' keyword, promoting code reusability.\n");

        System.out.println("Hierarchy in our project:");
        System.out.println("      NumberOperations  (Parent Superclass)");
        System.out.println("      |-- PrimeChecker           (Child Subclass)");
        System.out.println("      |-- FactorialCalculator    (Child Subclass)");
        System.out.println("      |-- FibonacciGenerator     (Child Subclass)");
        System.out.println("      |-- ArmstrongChecker       (Child Subclass)");
        System.out.println("      |-- PalindromeChecker      (Child Subclass)");
        System.out.println("      |-- NumberReverser         (Child Subclass)");
        System.out.println("      |-- DigitSumCalculator     (Child Subclass)");
        System.out.println("      |-- GcdLcmCalculator       (Child Subclass)\n");

        System.out.println("Creating child class instance: PrimeChecker child = new PrimeChecker(29);");
        PrimeChecker child = new PrimeChecker(29);

        System.out.println("Calling inherited method from parent (child.getOperationName()): " + child.getOperationName());
        System.out.println("Calling inherited method from parent (child.getNumber()): " + child.getNumber());
        System.out.println("Calling child-specific method (child.isPrime()): " + child.isPrime());
    }

    // ================= 5. POLYMORPHISM =================
    public void demonstratePolymorphism() {
        System.out.println("\n============================================================");
        System.out.println("  5. CONCEPT: POLYMORPHISM");
        System.out.println("============================================================");
        System.out.println("Polymorphism ('many forms') has two main forms:\n");

        System.out.println("A) COMPILE-TIME POLYMORPHISM (Method Overloading):");
        System.out.println("   Same method name, different parameter signatures.");
        BasicMathOperations math = new BasicMathOperations();
        System.out.println("   math.add(10, 20)           -> " + math.add(10, 20) + " (int, int)");
        System.out.println("   math.add(5.5, 4.5)         -> " + math.add(5.5, 4.5) + " (double, double)");
        System.out.println("   math.add(1.0, 2.0, 3.0)    -> " + math.add(1.0, 2.0, 3.0) + " (double, double, double)\n");

        System.out.println("B) RUNTIME POLYMORPHISM (Method Overriding / Dynamic Method Dispatch):");
        System.out.println("   Superclass reference variable points to Subclass object.");
        System.out.println("   The overridden method is determined dynamically at runtime based on the actual object type.\n");

        // Array of base class references holding diverse subclass objects
        NumberOperations[] polymorphicArray = new NumberOperations[4];
        polymorphicArray[0] = new PrimeChecker(17L);
        polymorphicArray[1] = new FactorialCalculator(5L);
        polymorphicArray[2] = new ArmstrongChecker(153L);
        polymorphicArray[3] = new PalindromeChecker(1221L);

        for (NumberOperations op : polymorphicArray) {
            System.out.println("Parent reference: " + op.getClass().getSimpleName() + " instance");
            // Dynamic dispatch calls the overridden child execute() method
            op.execute();
            System.out.println();
        }
    }

    // ================= 6. ENCAPSULATION =================
    public void demonstrateEncapsulation() {
        System.out.println("\n============================================================");
        System.out.println("  6. CONCEPT: ENCAPSULATION (DATA HIDING)");
        System.out.println("============================================================");
        System.out.println("Encapsulation bundles data (fields) and methods into a single unit and restricts");
        System.out.println("direct access using 'private' access modifiers, exposing safe public getters/setters.\n");

        NumberOperations op = new NumberOperations("Old Name", 100);
        System.out.println("Initial State:");
        System.out.println("  op.getOperationName() -> " + op.getOperationName());
        System.out.println("  op.getNumber()         -> " + op.getNumber());

        System.out.println("\nAttempting invalid state modification via setter (setting empty string \"\"):");
        op.setOperationName("");
        System.out.println("  Protected name after validation -> " + op.getOperationName());

        System.out.println("\nSetting valid state via setter:");
        op.setOperationName("Encapsulated Prime Search");
        op.setNumber(777);
        System.out.println("  op.getOperationName() -> " + op.getOperationName());
        System.out.println("  op.getNumber()         -> " + op.getNumber());
    }

    /**
     * Executes all demonstrations sequentially.
     */
    public void runAllDemonstrations() {
        demonstrateClassesAndObjects();
        demonstrateConstructorsAndThis();
        demonstrateInstanceInitBlock();
        demonstrateInheritance();
        demonstratePolymorphism();
        demonstrateEncapsulation();
    }
}
