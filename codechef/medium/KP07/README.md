# KP07

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Exceptions in Bank Balance

Write a Java program to simulate a bank checking account to demonstrate the use of user-defined exceptions. You need to implement a custom exception that is thrown when a user attempts to withdraw more money than is available in their balance.

### Requirements
- Create a custom exception class InsufficientFundsException that extends Exception. It should store the shortfall amount (the difference between the withdrawal amount and the current balance). Include a method getShortfall() to return this amount.
- Create a class CheckingAccount with: Data members: accountNumber (String), balance (double). A constructor to initialize the account number and initial balance. A method deposit(double amount) that adds the amount to the balance. A method withdraw(double amount) that deducts the amount from the balance. If the amount exceeds the balance, it must throw an InsufficientFundsException. A method getBalance() that returns the current balance.
- In your main class (Codechef), read the inputs, perform the deposit and withdrawal operations inside a try-catch block, and handle the exception gracefully.
### Input Format

The input consists of 4 lines:

- A string representing the accountNumber.
- A double representing the initialBalance.
- A double representing the depositAmount.
- A double representing the withdrawAmount.
### Output Format

Print all monetary values formatted to exactly 2 decimal places.

- First, print the balance after the deposit: Balance after deposit: <balance>
- If the withdrawal is successful, print: Withdrawal successful. Remaining Balance: <balance>
- If the withdrawal fails, catch the exception and print: InsufficientFundsException: Shortfall of <shortfall>
### Constraints
- $0 \leq \text{initialBalance, depositAmount, withdrawAmount} \leq 10^7$
- The accountNumber is a single contiguous string without spaces.
### Sample 1:
Input
Output

```
ACC-1001
1000.0
500.0
200.0
```

```
Balance after deposit: 1500.00
Withdrawal successful. Remaining Balance: 1300.00
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:37:33.233Z  

```java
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

[View on CodeChef](https://www.codechef.com/problems/KP07)