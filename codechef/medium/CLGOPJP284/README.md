# CLGOPJP284

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Bank Transaction with Exception Handling

You are tasked with creating a Java program that simulates bank transactions for a customer. Your program should handle exceptions related to different types of transactions and account balances using nested try-catch blocks.

- Create a Java program that performs the following tasks: Define a class BankAccount with the following attributes: accountNumber (an integer) balance (a double) Implement a constructor to initialize the accountNumber and balance when a BankAccount object is created. Use values: accountNumber = 12345 and balance = 1000.0. Implement a member function withdraw(double amount) that simulates a withdrawal from the account. If the withdrawal amount exceeds the current balance, throw an exception of type RuntimeException with the message "Insufficient balance.". If the withdrawal amount < 0, throw an exception of type `IllegalArgumentException with the message "Invalid input. Please enter a valid withdrawal amount."
- In the main program: Create a BankAccount object for the customer with predefined values. Use nested try-catch blocks to handle the following scenarios: Innermost try-catch (specific exception handling): Use an inner try-catch block to handle exceptions of type RuntimeException thrown by the withdraw function. Display the error message when an insufficient balance exception occurs. Middle try-catch (general exception handling): Use a middle try-catch block to catch any exceptions of type Exception that may occur in other parts of the program. Display a generic error message for these exceptions. Outermost try-catch (fallback handling): Use an outermost try-catch block to catch any unhandled exceptions. Display an error message indicating that an unknown error occurred.
- Allow the program to perform a withdrawal of amount 1500.
### Task

Run the code to observe how to handle exceptions related to different types of transactions and account balances using nested try-catch blocks.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T11:25:05.780Z  

```java
import java.util.InputMismatchException;

class BankAccount {
    private int accountNumber;
    private double balance;

    public BankAccount(int accNum, double initialBalance) {
        accountNumber = accNum;
        balance = initialBalance;
    }

    public void withdraw(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Invalid input. Please enter a valid withdrawal amount.");
        }

        if (amount > balance) {
            throw new RuntimeException("Insufficient balance.");
        }

        balance -= amount;
        System.out.println("Withdrawal successful. New balance: $" + balance);
    }
}

class Codechef {
    public static void main(String[] args) {
        // Create a BankAccount object with predefined values
        BankAccount account = new BankAccount(12345, 1000.0);

        try {
            // Nested try-catch blocks
            try {
                // Attempt to withdraw money from the account
                account.withdraw(1500.0);

            } catch (RuntimeException e) {
                // Handle specific exception (Insufficient balance)
                System.out.println(e.getMessage());
            }

        } catch (Exception e) {
            // Handle general exception (Invalid input)
            System.out.println(e.getMessage());
        } catch (Throwable t) {
            // Handle any other unknown exceptions
            System.out.println("An unknown error occurred.");
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP284)