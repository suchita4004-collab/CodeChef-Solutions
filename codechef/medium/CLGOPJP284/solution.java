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
