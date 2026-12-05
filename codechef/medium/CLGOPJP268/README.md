# CLGOPJP268

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Finally block in Java

The `finally` block in Java is used to define a block of code that will always be executed, regardless of whether an exception is thrown or not. It's typically used for tasks that must be performed, such as closing resources, cleaning up, or releasing acquired locks, to ensure that your program leaves a consistent state.

Here's a simple example using a try-catch-finally block. In this example, the `divide` method attempts to perform a division operation. If a division by zero occurs, it will print a message. Regardless of whether an exception occurs or not, the `finally` block will always execute. It's a good place to put cleanup code or any code that should be executed in all circumstances.

When you run the program, you'll see that the "Finally block always executed" message is printed, even if there was no exception:

```
Result: 5
Finally block always executed.

```

This demonstrates the essential purpose of the `finally` block in ensuring that certain code is executed, regardless of exceptions or other control flow.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T11:06:51.283Z  

```java
class Codechef {
    public static void main(String[] args) {
        try {
            int result = divide(10, 2);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("An arithmetic exception occurred.");
        } finally {
            System.out.println("Finally block always executed.");
        }
    }

    static int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return a / b;
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP268)