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