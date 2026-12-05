# CLGOPJP271

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### throws keyword in Java

The `throws` keyword in Java is used in method declarations to specify that a method may throw one or more exceptions. This keyword is used to indicate that the method can potentially generate exceptions of a particular type, and it informs the caller of the method that they should be prepared to handle these exceptions or propagate them further up the call stack.

In this given code:

- We have a method convertStringToInt that converts a string to an integer using Integer.parseInt(str). It declares with the throws keyword that it may throw a NumberFormatException if the string cannot be successfully converted to an integer.
- In the main method, we create a string nonNumericString with the value "abc".
- We use a try-catch block to call the convertStringToInt method with nonNumericString.
- If the conversion is successful, it prints the converted value. If not, it catches the NumberFormatException and prints an error message indicating that an error occurred during the conversion.
### Task

Complete the given code to demonstrate how to use `throws` keyword in Java.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T11:08:49.407Z  

```java
class Codechef {
    // static Method declaration with 'throws' keyword
    public static int convertStringToInt(String str) throws NumberFormatException {
        return Integer.parseInt(str);
    }

    public static void main(String[] args) {
        String nonNumericString = "abc";

        try {
            int result = convertStringToInt(nonNumericString);
            System.out.println("Converted value: " + result);
        } catch (NumberFormatException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP271)