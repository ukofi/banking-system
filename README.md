# Banking System

A console-based banking application built in Java demonstrating core object-oriented programming principles.

## Features

- Create savings and current accounts
- Deposit and withdraw funds with validation
- View individual account statements
- List all accounts in the bank
- View total funds held across all accounts

## Concepts Demonstrated

- **Encapsulation** — private fields with getters, balance only modified through validated methods
- **Classes and Objects** — `Account` and `Bank` classes with clear responsibilities
- **ArrayList** — dynamic collection for storing and searching accounts
- **Input Validation** — handles invalid amounts, insufficient funds, and non-numeric input
- **Scanner** — console-based user input with a menu-driven interface
- **Switch statements** — clean menu routing logic

## How to Run

### Requirements
- Java JDK 8 or higher

### Steps

```bash
# Clone the repository
git clone https://github.com/YOUR_USERNAME/banking-system.git
cd banking-system/src

# Compile
javac *.java

# Run
java Main
```

## Project Structure

```
banking-system/
└── src/
    ├── Account.java   # Account model with deposit/withdraw logic
    ├── Bank.java      # Manages collection of accounts
    └── Main.java      # Entry point and user interface
```

## Sample Output

```
====================================
  Welcome to Kofi National Bank
====================================

--- Main Menu ---
1. Create new account
2. Deposit funds
3. Withdraw funds
4. View account statement
5. List all accounts
6. View total bank deposits
0. Exit

Enter choice: 1
Account holder name: Unathi Kofi
Account type (SAVINGS / CURRENT): SAVINGS
Initial deposit amount (R): 1000
Account created successfully. Account number: ACC0001
```

## Author

**Unathi Kofi** — [GitHub](https://github.com/YOUR_USERNAME)
