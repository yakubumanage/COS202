/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 6
 * Task 6.4: Bank Account Class
 * Description: This program creates a bank account
 * and performs deposits and withdrawals while providing
 * overdraft protection.
 */
package Laboratory6;

public class BankAccount {

    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance! Overdraft not allowed.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful: " + amount);
        }
    }

    // Display account details
    public String toString() {
        return "Account Holder: " + accountHolder +
               "\nBalance: " + balance;
    }

    // Main method
    public static void main(String[] args) {

        BankAccount account = new BankAccount("John", 5000);

        System.out.println("Initial Account:");
        System.out.println(account);

        System.out.println("\nAfter Deposit:");
        account.deposit(2000);
        System.out.println(account);

        System.out.println("\nAfter Withdrawal:");
        account.withdraw(1000);
        System.out.println(account);

        System.out.println("\nAttempting Overdraft:");
        account.withdraw(10000);
        System.out.println(account);
    }
}