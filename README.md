# Smart Number & Pattern Learning System

An interactive, educational Java console-based application designed to master fundamental programming logic, mathematical computations, pattern generation, and core Object-Oriented Programming (OOP) concepts.

---

## 📁 Project Directory Structure

```text
smart-number-pattern-system/
├── bin/                                    # Compiled Java bytecode (.class files)
├── src/
│   └── com/
│       └── smartlearning/
│           ├── main/
│           │   └── Main.java               # Interactive console UI & menu system
│           ├── numbers/
│           │   ├── NumberOperations.java   # Superclass (OOP Parent)
│           │   ├── PrimeChecker.java       # Prime number logic
│           │   ├── FactorialCalculator.java# Factorial with BigInteger
│           │   ├── FibonacciGenerator.java # Fibonacci sequence generator
│           │   ├── ArmstrongChecker.java   # Armstrong / Narcissistic number check
│           │   ├── PalindromeChecker.java  # Palindrome verification
│           │   ├── NumberReverser.java     # Digit reversal with step tracing
│           │   ├── DigitSumCalculator.java # Digit sum calculator
│           │   └── GcdLcmCalculator.java   # Euclidean GCD & LCM calculator
│           ├── patterns/
│           │   └── PatternGenerator.java   # Star and number pattern generation
│           ├── math/
│           │   └── BasicMathOperations.java# Arithmetic (+, -, *, /) & number properties
│           ├── oop/
│           │   └── OOPDemo.java            # Comprehensive OOP interactive demonstration
│           └── util/
│               └── InputValidator.java     # Safe Scanner inputs & exception handling
└── README.md
```

---

## 🚀 How to Run in Visual Studio Code

### Method 1: Using VS Code Java Extension Pack (Recommended)
1. Open the project folder in **Visual Studio Code** (`File` -> `Open Folder...`).
2. Install the **Extension Pack for Java** by Microsoft (if not already installed).
3. In the Explorer pane, navigate to:  
   `src/com/smartlearning/main/Main.java`.
4. Click the **Run** button above `public static void main(String[] args)` or press `F5` / `Ctrl + F5`.
5. The interactive menu will open directly in the VS Code Integrated Terminal.

### Method 2: Running via Terminal (PowerShell / Command Prompt / Bash)
1. Open a terminal in the project root directory:
   ```powershell
   cd "c:\Users\DELL\Desktop\module_10,11"
   ```
2. Compile all source files into the `bin` folder:
   ```powershell
   javac -d bin (Get-ChildItem -Recurse -Filter *.java src).FullName
   ```
   *(On standard Windows CMD or Linux/macOS, use: `javac -d bin src/com/smartlearning/*/*.java`)*
3. Run the application:
   ```powershell
   java -cp bin com.smartlearning.main.Main
   ```

---

## 🎯 Features Implemented

### 1. Number Operations Module
1. **Prime Number Check**: Validates primality, handles edge cases ($n \le 1$), and explains prime factors.
2. **Factorial Calculation**: Uses `BigInteger` to prevent overflow and prints multiplication steps.
3. **Fibonacci Series**: Generates sequence terms with both step-by-step and comma-separated displays.
4. **Armstrong Number Check**: Dynamically calculates power based on total digits and displays breakdown.
5. **Palindrome Number Check**: Reverses digits mathematically and compares forward vs backward value.
6. **Reverse a Number**: Traces digit extraction steps with modulo (`% 10`) and division (`/ 10`).
7. **Sum of Digits**: Splits digits and displays step-by-step summation formula.
8. **GCD (Greatest Common Divisor)**: Euclidean division algorithm with intermediate quotient/remainder steps.
9. **LCM (Least Common Multiple)**: Computed via $\text{LCM}(a, b) = \frac{|a \times b|}{\text{GCD}(a, b)}$.

### 2. Pattern Generation Module
1. **Right-Angled Star Pattern**
2. **Inverted Star Pattern**
3. **Pyramid Star Pattern**
4. **Diamond Star Pattern**
5. **Number Triangle Pattern**
6. **Floyd's Triangle**
7. **Inverted Number Pattern**

### 3. Basic Mathematical Operations
- **Addition (+)**: Supports integers and decimals (overloaded methods).
- **Subtraction (-)**: Accurate floating-point calculation.
- **Multiplication (*)**: Computes product with overflow prevention.
- **Division (/)**: Robust division with zero-divisor detection and `ArithmeticException` handling.
- **Even or Odd**: Mathematical determination with remainder explanation.
- **Positive or Negative**: Categorizes positive, negative, and zero.

### 4. Object-Oriented Programming (OOP) Concepts
- **Classes & Objects**: Blueprint design with instantiation and instance methods.
- **Constructors**: Default, Parameterized, and Constructor Overloading.
- **`this` Keyword**: Used for constructor chaining (`this(...)`) and field disambiguation (`this.field = field`).
- **Instance Initialization Block**: `{ ... }` block that runs before constructors to initialize shared metadata.
- **Inheritance**: Superclass `NumberOperations` extended by subclasses using `extends`.
- **Method Overriding**: Subclasses override `@Override public void execute()`.
- **Method Overloading**: Multiple method definitions with distinct parameters.
- **Encapsulation**: Private state variables with validated public getters and setters.
- **Polymorphism**: Dynamic method dispatch (Runtime Polymorphism) using base class arrays and references.
- **Modern Java 14+ / 21 Features**: Modern rule switch syntax (`case X -> ...`) and try-with-resources for automatic resource closing (`AutoCloseable`).
