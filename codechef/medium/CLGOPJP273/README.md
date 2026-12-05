# CLGOPJP273

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Handling Out-of-Range Integer

Create a Java program that reads an integer from the user and handles the case when the entered integer is outside a specified valid range. Implement the following components:

- Declare two integer constants, MIN_VALUE and MAX_VALUE, representing the inclusive lower and upper bounds of the valid range. Set MIN_VALUE to -1000 and MAX_VALUE to 1000.
- try block: If the entered integer is less than MIN_VALUE or greater than MAX_VALUE, throw an exception of type IllegalArgumentException with an appropriate error message.
- catch block: Catch the IllegalArgumentException exception. Display an error message indicating that the entered integer is out of the specified range.
### Task

Given the integer value as 2000. Complete the code to handle the exception.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T11:11:08.680Z  

```java
import java.util.InputMismatchException;

class Codechef {
    public static final int MIN_VALUE = -1000;
    public static final int MAX_VALUE = 1000;

    public static void main(String[] args) {
        try {
            int value = 2000;

            if (value < MIN_VALUE || value > MAX_VALUE) {
                throw new IllegalArgumentException("Entered integer is out of the specified range.");
            }

            System.out.println("You entered: " + value);
        } catch(IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP273)