# CLGOPJP272

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Custom exceptions in Java

Custom exceptions in Java are user-defined exceptions that allow you to create your own exception types to handle specific error cases in your code. To create a custom exception, you typically extend the Exception class or one of its subclasses. Here's an example of how to create a custom exception and use it in your code:

- We create a custom exception class called CustomException by extending the built-in Exception class.
- In the CustomException class, we define a constructor that accepts a message as a parameter. This message will be displayed when the exception is caught.
- In the Codechef class, we use the custom exception. We check if the age is negative and throw a CustomException if it is. If the exception is thrown, we catch it in a catch block and print the error message.
### Task

Run the code to know how to work with Custom exceptions in Java.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T11:09:02.306Z  

```java
// Custom exception class
class CustomException extends Exception {
    public CustomException(String message) {
        super(message);
    }
}

// A sample class that uses the custom exception
class Codechef {
    public static void main(String[] args) {
        try {
            int age = -5;
            if (age < 0) {
                throw new CustomException("Age cannot be negative");
            }

            System.out.println("Age is: " + age);
        } catch (CustomException e) {
            System.out.println("Custom Exception caught: " + e.getMessage());
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP272)