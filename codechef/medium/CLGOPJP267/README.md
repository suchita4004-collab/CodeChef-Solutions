# CLGOPJP267

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### How to use Try, Catch and Throw

To demonstrate you how to handle exceptions in Java, here's an example of exception handling in Java when attempting to divide by zero:

- We have a main method where we attempt to divide numerator by denominator, where denominator is set to 0.
- We have a try-catch block to catch the ArithmeticException that occurs when dividing by zero. If an exception is thrown, it will be caught in the catch block, and an error message will be printed.
- The divide method is responsible for performing the division. Before performing the division, it checks if the denominator is 0. If it is, it explicitly throws an ArithmeticException with a custom error message.

When you run this program, it will output:

```
Error: Division by zero is not allowed.

```

This demonstrates how to handle the division by zero exception in Java to prevent the program from crashing and provide a meaningful error message.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T11:06:39.657Z  

```java
class DivisionByZeroExample {
    public static int divide(int numerator, int denominator) {
        if (denominator == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return numerator / denominator;
    }
}

class Codechef {
    public static void main(String[] args) {
        int numerator = 10;
        int denominator = 0;

        try {
            int result = DivisionByZeroExample.divide(numerator, denominator);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP267)