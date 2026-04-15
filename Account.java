/**
 * Represents a bank account with basic operations.
 * Demonstrates encapsulation, data validation, and OOP design.
 */
public class Account {

    private String accountNumber;
    private String accountHolder;
    private double balance;
    private String accountType; // "SAVINGS" or "CURRENT"

    public Account(String accountNumber, String accountHolder, String accountType, double initialDeposit) {
        if (initialDeposit < 0) {
            throw new IllegalArgumentException("Initial deposit cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType.toUpperCase();
        this.balance = initialDeposit;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return false;
        }
        balance += amount;
        System.out.printf("Deposited R%.2f. New balance: R%.2f%n", amount, balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds. Current balance: R" + String.format("%.2f", balance));
            return false;
        }
        balance -= amount;
        System.out.printf("Withdrew R%.2f. New balance: R%.2f%n", amount, balance);
        return true;
    }

    public void printStatement() {
        System.out.println("========================================");
        System.out.println("         ACCOUNT STATEMENT              ");
        System.out.println("========================================");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.printf("Current Balance: R%.2f%n", balance);
        System.out.println("========================================");
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder()  { return accountHolder; }
    public double getBalance()        { return balance; }
    public String getAccountType()    { return accountType; }
}
