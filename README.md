# Java Experiments Collection

This repository contains a variety of Java programs created as experiments during college. Each file demonstrates a different concept in Java, ranging from basic operations to advanced topics like multithreading, exception handling, and GUI development.

## Table of Contents

- [BasicCalculater.java](#basiccalculaterjava)
- [BubbleSort.java](#bubblesortjava)
- [Calculator.java & User.java](#calculatorjava--userjava)
- [DisctanceCalculator.java](#disctancecalculatorjava)
- [ExceptionHandlingA.java](#exceptionhandlingajava)
- [ExceptionHandlingB.java](#exceptionhandlingbjava)
- [Inheritance.java](#inheritancejava)
- [InnerClass.java](#innerclassjava)
- [Interface.java](#interfacejava)
- [MultiThread.java](#multithreadjava)

---

## BasicCalculater.java

A console-based calculator that performs addition, subtraction, multiplication, and division. The user selects an operation from a menu and inputs two numbers. The program loops until the user chooses to exit.

**Concepts:** User input, switch-case, loops.

---

## BubbleSort.java

Implements the Bubble Sort algorithm to sort an array of integers entered by the user. The sorted array is then displayed.

**Concepts:** Arrays, sorting algorithms, nested loops.

---

## Calculator.java & User.java

A GUI-based calculator using Java Swing. The `User` class creates a window with input fields and radio buttons for operations (Add, Subtract, Multiply, Divide, Modulus, Clear). Results are displayed in real-time.

**Concepts:** Java Swing, event handling, GUI design.

---

## DisctanceCalculator.java

Demonstrates class usage and method overloading. The `Distance` class stores feet and inches, allows user input, and can add two distances together, handling conversion between inches and feet.

**Concepts:** Classes, constructors, method overloading.

---

## ExceptionHandlingA.java

Shows basic exception handling in Java. Attempts to divide by zero and catches the exception, printing a message and using a `finally` block.

**Concepts:** Try-catch-finally, exception handling.

---

## ExceptionHandlingB.java

Demonstrates custom exception creation and usage. Throws a user-defined exception if a negative value is detected.

**Concepts:** Custom exceptions, exception propagation.

---

## Inheritance.java

Illustrates inheritance and polymorphism. Defines `Person`, `Student`, and `Faculty` classes. Allows storing and searching for student and faculty details, including marks and salary calculations.

**Concepts:** Inheritance, method overriding, arrays of objects.

---

## InnerClass.java

Explores inner classes and anonymous classes. The program prints messages from an outer class, an inner class, and an anonymous inner class.

**Concepts:** Inner classes, anonymous classes, abstraction.

---

## Interface.java

Implements interfaces to model different banks (`Axes`, `ICIC`, `SBI`). Each bank calculates interest rates for customers based on user input.

**Concepts:** Interfaces, implementation, polymorphism.

---

## MultiThread.java

Demonstrates multithreading in Java. One thread prints the Fibonacci series, while another prints the multiplication table for a given number.

**Concepts:** Threads, Runnable interface, concurrency.

---

## How to Run

Most programs are console-based and can be run using:

```sh
javac FileName.java
java FileName
```

For GUI programs (`Calculator.java` & `User.java`), ensure you have a graphical environment.

---

## License

This repository is for educational purposes and personal experimentation.

---

Feel free to modify or expand this README as you add more experiments!