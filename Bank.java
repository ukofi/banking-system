import java.util.ArrayList;
import java.util.List;

/**
 * Manages a collection of bank accounts.
 * Demonstrates ArrayList usage, search logic, and account management.
 */
public class Bank {

    private String bankName;
    private List<Account> accounts;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new ArrayList<>();
    }

    public Account createAccount(String accountHolder, String accountType, double initialDeposit) {
        String accountNumber = "ACC" + String.format("%04d", accounts.size() + 1);
        Account newAccount = new Account(accountNumber, accountHolder, accountType, initialDeposit);
        accounts.add(newAccount);
        System.out.println("Account created successfully. Account number: " + accountNumber);
        return newAccount;
    }

    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equalsIgnoreCase(accountNumber)) {
                return account;
            }
        }
        System.out.println("Account not found: " + accountNumber);
        return null;
    }

    public void listAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.println("\n=== " + bankName + " - All Accounts ===");
        for (Account account : accounts) {
            System.out.printf("%-10s | %-20s | %-10s | R%.2f%n",
                account.getAccountNumber(),
                account.getAccountHolder(),
                account.getAccountType(),
                account.getBalance());
        }
        System.out.println();
    }

    public double getTotalDeposits() {
        double total = 0;
        for (Account account : accounts) {
            total += account.getBalance();
        }
        return total;
    }

    public String getBankName() { return bankName; }
}
