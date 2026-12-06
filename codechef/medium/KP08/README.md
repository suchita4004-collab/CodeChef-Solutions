# KP08

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Multithreading In Java

Write a Java program to demonstrate the concept of multithreading by creating two different threads: one by extending the `Thread` class and another by implementing the `Runnable` interface.

Since competitive programming judges require deterministic output, you will use the `join()` method to ensure the first thread completes its execution before the second thread starts printing.

### Requirements
- Thread 1 (SquareThread): Must extend the Thread class. Takes an integer $X$ through its constructor. In its run() method, it calculates the square of $X$ and prints: "Square of <X> is: <X^2>"
- Thread 2 (CubeThread): Must implement the Runnable interface. Takes an integer $Y$ through its constructor. In its run() method, it calculates the cube of $Y$ and prints: "Cube of <Y> is: <Y^3>"
- Main Class (Codechef): Read two integers $X$ and $Y$ from the input. Instantiate SquareThread and start it. Use join() to wait for SquareThread to finish. Instantiate CubeThread, pass it to a Thread object, and start it. Use join() to wait for CubeThread to finish.
### Input Format

A single line containing two space-separated integers, $X$ and $Y$.

### Output Format

Two lines of output:

- The result of the first thread.
- The result of the second thread.
### Constraints
- $-100 \leq X, Y \leq 100$
### Sample 1:
Input
Output

```
5 4
```

```
Square of 5 is: 25
Cube of 4 is: 64
```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:38:11.726Z  

```cpp
import java.util.*;
import java.lang.*;
import java.io.*;

// User-defined exception class
class InsufficientFundsException extends Exception {
    private double shortfall;

    public InsufficientFundsException(double shortfall) {
        super("Insufficient Funds. Shortfall: " + shortfall);
        this.shortfall = shortfall;
    }

    public double getShortfall() {
        return shortfall;
    }
}

// CheckingAccount class
class CheckingAccount {
    private String accountNumber;
    private double balance;

    public CheckingAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= balance) {
            balance -= amount;
        } else {
            double shortfall = amount - balance;
            throw new InsufficientFundsException(shortfall);
        }
    }

    public double getBalance() {
        return balance;
    }
}

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNext()) {
            String accNum = sc.next();
            double initialBalance = sc.nextDouble();
            double depositAmount = sc.nextDouble();
            double withdrawAmount = sc.nextDouble();
            
            CheckingAccount account = new CheckingAccount(accNum, initialBalance);
            
            // Perform deposit
            account.deposit(depositAmount);
            System.out.printf("Balance after deposit: %.2f\n", account.getBalance());
            
            // Attempt withdrawal
            try {
                account.withdraw(withdrawAmount);
                System.out.printf("Withdrawal successful. Remaining Balance: %.2f\n", account.getBalance());
            } catch (InsufficientFundsException e) {
                System.out.printf("InsufficientFundsException: Shortfall of %.2f\n", e.getShortfall());
            }
        }
        
        sc.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/KP08)