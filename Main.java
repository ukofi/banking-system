import java.util.Scanner;

/**
 * Entry point for the Banking System application.
 * Demonstrates Scanner input, switch statements, and user interaction loops.
 */
public class Main {

    private static Bank bank = new Bank("Kofi National Bank");
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("  Welcome to " + bank.getBankName());
        System.out.println("====================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput("Enter choice: ");

            switch (choice) {
                case 1: handleCreateAccount();   break;
                case 2: handleDeposit();          break;
                case 3: handleWithdraw();         break;
                case 4: handleViewStatement();    break;
                case 5: bank.listAllAccounts();   break;
                case 6:
                    System.out.printf("Total funds held: R%.2f%n", bank.getTotalDeposits());
                    break;
                case 0:
                    System.out.println("Thank you for using " + bank.getBankName() + ". Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Create new account");
        System.out.println("2. Deposit funds");
        System.out.println("3. Withdraw funds");
        System.out.println("4. View account statement");
        System.out.println("5. List all accounts");
        System.out.println("6. View total bank deposits");
        System.out.println("0. Exit");
    }

    private static void handleCreateAccount() {
        System.out.print("Account holder name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Account type (SAVINGS / CURRENT): ");
        String type = scanner.nextLine().trim();
        double deposit = getDoubleInput("Initial deposit amount (R): ");
        bank.createAccount(name, type, deposit);
    }

    private static void handleDeposit() {
        System.out.print("Account number: ");
        String accNum = scanner.nextLine().trim();
        Account account = bank.findAccount(accNum);
        if (account != null) {
            double amount = getDoubleInput("Deposit amount (R): ");
            account.deposit(amount);
        }
    }

    private static void handleWithdraw() {
        System.out.print("Account number: ");
        String accNum = scanner.nextLine().trim();
        Account account = bank.findAccount(accNum);
        if (account != null) {
            double amount = getDoubleInput("Withdrawal amount (R): ");
            account.withdraw(amount);
        }
    }

    private static void handleViewStatement() {
        System.out.print("Account number: ");
        String accNum = scanner.nextLine().trim();
        Account account = bank.findAccount(accNum);
        if (account != null) {
            account.printStatement();
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
