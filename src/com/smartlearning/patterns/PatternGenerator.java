package com.smartlearning.patterns;

/**
 * Class for generating mathematical and geometric patterns using nested loops.
 * Demonstrates:
 * - Constructors and Constructor Overloading
 * - Use of 'this' keyword
 * - Instance Initialization Block
 * - Method Overloading (accepting default symbol vs custom symbol)
 * - Nested loop mechanics for space and symbol/number generation
 */
public class PatternGenerator {

    private int defaultRows;
    private char symbol;
    private final int generatorId;
    private static int patternsGenerated = 0;

    // Instance Initialization Block
    {
        patternsGenerated++;
        this.generatorId = patternsGenerated;
    }

    /**
     * Default constructor.
     */
    public PatternGenerator() {
        this(5, '*');
    }

    /**
     * Parameterized constructor with rows only.
     *
     * @param defaultRows default number of rows
     */
    public PatternGenerator(int defaultRows) {
        this(defaultRows, '*');
    }

    /**
     * Parameterized constructor with rows and symbol.
     * Demonstrates 'this' keyword for field assignment.
     *
     * @param defaultRows default number of rows
     * @param symbol      character to use for star patterns
     */
    public PatternGenerator(int defaultRows, char symbol) {
        this.defaultRows = (defaultRows > 0) ? defaultRows : 5;
        this.symbol = symbol;
    }

    public int getDefaultRows() {
        return this.defaultRows;
    }

    public void setDefaultRows(int defaultRows) {
        if (defaultRows > 0) {
            this.defaultRows = defaultRows;
        }
    }

    public char getSymbol() {
        return this.symbol;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    public int getGeneratorId() {
        return this.generatorId;
    }

    public static int getPatternsGenerated() {
        return patternsGenerated;
    }

    // ================= 1. RIGHT-ANGLED STAR PATTERN =================
    /**
     * Pattern:
     * *
     * * *
     * * * *
     * * * * *
     */
    public void generateRightAngledStar(int rows) {
        generateRightAngledStar(rows, this.symbol);
    }

    public void generateRightAngledStar(int rows, char sym) {
        System.out.printf("\n--- Right-Angled Star Pattern (%d rows) ---%n", rows);
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(sym + " ");
            }
            System.out.println();
        }
    }

    // ================= 2. INVERTED STAR PATTERN =================
    /**
     * Pattern:
     * * * * *
     * * * *
     * * *
     * *
     */
    public void generateInvertedStar(int rows) {
        generateInvertedStar(rows, this.symbol);
    }

    public void generateInvertedStar(int rows, char sym) {
        System.out.printf("\n--- Inverted Star Pattern (%d rows) ---%n", rows);
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(sym + " ");
            }
            System.out.println();
        }
    }

    // ================= 3. PYRAMID STAR PATTERN =================
    /**
     * Pattern:
     *     *
     *    * *
     *   * * *
     *  * * * *
     */
    public void generatePyramidStar(int rows) {
        generatePyramidStar(rows, this.symbol);
    }

    public void generatePyramidStar(int rows, char sym) {
        System.out.printf("\n--- Pyramid Star Pattern (%d rows) ---%n", rows);
        for (int i = 1; i <= rows; i++) {
            // Print leading spaces
            for (int space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }
            // Print symbols separated by space
            for (int j = 1; j <= i; j++) {
                System.out.print(sym + " ");
            }
            System.out.println();
        }
    }

    // ================= 4. DIAMOND STAR PATTERN =================
    /**
     * Pattern:
     *    *
     *   * *
     *  * * *
     *   * *
     *    *
     */
    public void generateDiamondStar(int rows) {
        generateDiamondStar(rows, this.symbol);
    }

    public void generateDiamondStar(int rows, char sym) {
        System.out.printf("\n--- Diamond Star Pattern (%d rows) ---%n", rows);

        // Upper pyramid (including middle row)
        for (int i = 1; i <= rows; i++) {
            for (int space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(sym + " ");
            }
            System.out.println();
        }

        // Lower inverted pyramid
        for (int i = rows - 1; i >= 1; i--) {
            for (int space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(sym + " ");
            }
            System.out.println();
        }
    }

    // ================= 5. NUMBER TRIANGLE PATTERN =================
    /**
     * Pattern:
     * 1
     * 1 2
     * 1 2 3
     * 1 2 3 4
     */
    public void generateNumberTriangle(int rows) {
        System.out.printf("\n--- Number Triangle Pattern (%d rows) ---%n", rows);
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // ================= 6. FLOYD'S TRIANGLE =================
    /**
     * Pattern:
     * 1
     * 2 3
     * 4 5 6
     * 7 8 9 10
     */
    public void generateFloydsTriangle(int rows) {
        System.out.printf("\n--- Floyd's Triangle Pattern (%d rows) ---%n", rows);
        int currentNumber = 1;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("%-4d", currentNumber);
                currentNumber++;
            }
            System.out.println();
        }
    }

    // ================= 7. INVERTED NUMBER PATTERN =================
    /**
     * Pattern:
     * 1 2 3 4
     * 1 2 3
     * 1 2
     * 1
     */
    public void generateInvertedNumberPattern(int rows) {
        System.out.printf("\n--- Inverted Number Pattern (%d rows) ---%n", rows);
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
