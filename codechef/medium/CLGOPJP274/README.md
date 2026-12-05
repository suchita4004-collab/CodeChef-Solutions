# CLGOPJP274

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Multiple Choice Question

Which of the following is true about exception handling in Java?

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T11:11:25.176Z  

```cpp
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

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP274)