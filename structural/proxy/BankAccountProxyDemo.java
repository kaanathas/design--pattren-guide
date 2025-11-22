package structural.proxy;

/**
 * Proxy Pattern - Protection Proxy with Logging (Bank Account)
 * 
 * Demonstrates a Protection Proxy that combines access control
 * with transaction logging for bank account operations.
 */

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// ============================================================================
// DATA MODELS
// ============================================================================

class Transaction {
    private String type;
    private double amount;
    private LocalDateTime timestamp;
    private String user;
    private boolean success;

    public Transaction(String type, double amount, String user, boolean success) {
        this.type = type;
        this.amount = amount;
        this.user = user;
        this.success = success;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String status = success ? "✅" : "❌";
        return status + " [" + timestamp.format(formatter) + "] " + user +
                " - " + type + " $" + String.format("%.2f", amount);
    }
}

// ============================================================================
// SUBJECT INTERFACE
// ============================================================================

/**
 * Subject - Bank Account interface
 */
interface BankAccount {
    double getBalance(String user);

    void deposit(String user, double amount);

    void withdraw(String user, double amount);

    void transfer(String user, String toAccount, double amount);

    List<Transaction> getTransactionHistory();
}

// ============================================================================
// REAL SUBJECT
// ============================================================================

/**
 * RealSubject - Actual bank account
 */
class RealBankAccount implements BankAccount {
    private String accountNumber;
    private double balance;

    public RealBankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        System.out.println("🏦 Bank account created: " + accountNumber +
                " with balance $" + String.format("%.2f", balance));
    }

    @Override
    public double getBalance(String user) {
        return balance;
    }

    @Override
    public void deposit(String user, double amount) {
        balance += amount;
        System.out.println("💰 Deposited $" + String.format("%.2f", amount) +
                " - New balance: $" + String.format("%.2f", balance));
    }

    @Override
    public void withdraw(String user, double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("💸 Withdrew $" + String.format("%.2f", amount) +
                    " - New balance: $" + String.format("%.2f", balance));
        } else {
            System.out.println("❌ Insufficient funds");
        }
    }

    @Override
    public void transfer(String user, String toAccount, double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("💸 Transferred $" + String.format("%.2f", amount) +
                    " to " + toAccount +
                    " - New balance: $" + String.format("%.2f", balance));
        } else {
            System.out.println("❌ Insufficient funds for transfer");
        }
    }

    @Override
    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(); // Real account doesn't track history
    }
}

// ============================================================================
// PROXY
// ============================================================================

/**
 * Proxy - Adds access control and logging
 */
class BankAccountProxy implements BankAccount {
    private RealBankAccount realAccount;
    private String accountNumber;
    private String owner;
    private double initialBalance;
    private List<Transaction> transactionLog;

    public BankAccountProxy(String accountNumber, String owner, double initialBalance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.initialBalance = initialBalance;
        this.transactionLog = new ArrayList<>();
        System.out.println("🔒 Protected bank account proxy created for: " + owner);
    }

    private RealBankAccount getRealAccount() {
        if (realAccount == null) {
            realAccount = new RealBankAccount(accountNumber, initialBalance);
        }
        return realAccount;
    }

    private boolean checkAccess(String user) {
        if (user.equals(owner)) {
            System.out.println("🔐 Access granted for: " + user);
            return true;
        } else {
            System.out.println("🔐 Access denied - " + user + " is not the account owner");
            return false;
        }
    }

    @Override
    public double getBalance(String user) {
        System.out.println("📊 Balance inquiry by: " + user);

        if (!checkAccess(user)) {
            transactionLog.add(new Transaction("BALANCE_CHECK", 0, user, false));
            return 0;
        }

        double balance = getRealAccount().getBalance(user);
        transactionLog.add(new Transaction("BALANCE_CHECK", 0, user, true));
        System.out.println("   Current balance: $" + String.format("%.2f", balance));

        return balance;
    }

    @Override
    public void deposit(String user, double amount) {
        System.out.println("💰 Deposit request: $" + String.format("%.2f", amount) +
                " by " + user);

        if (!checkAccess(user)) {
            transactionLog.add(new Transaction("DEPOSIT", amount, user, false));
            return;
        }

        if (amount <= 0) {
            System.out.println("❌ Invalid amount");
            transactionLog.add(new Transaction("DEPOSIT", amount, user, false));
            return;
        }

        getRealAccount().deposit(user, amount);
        transactionLog.add(new Transaction("DEPOSIT", amount, user, true));
    }

    @Override
    public void withdraw(String user, double amount) {
        System.out.println("💸 Withdrawal request: $" + String.format("%.2f", amount) +
                " by " + user);

        if (!checkAccess(user)) {
            transactionLog.add(new Transaction("WITHDRAW", amount, user, false));
            return;
        }

        if (amount <= 0) {
            System.out.println("❌ Invalid amount");
            transactionLog.add(new Transaction("WITHDRAW", amount, user, false));
            return;
        }

        double currentBalance = getRealAccount().getBalance(user);
        boolean success = currentBalance >= amount;

        getRealAccount().withdraw(user, amount);
        transactionLog.add(new Transaction("WITHDRAW", amount, user, success));
    }

    @Override
    public void transfer(String user, String toAccount, double amount) {
        System.out.println("💸 Transfer request: $" + String.format("%.2f", amount) +
                " to " + toAccount + " by " + user);

        if (!checkAccess(user)) {
            transactionLog.add(new Transaction("TRANSFER", amount, user, false));
            return;
        }

        if (amount <= 0) {
            System.out.println("❌ Invalid amount");
            transactionLog.add(new Transaction("TRANSFER", amount, user, false));
            return;
        }

        double currentBalance = getRealAccount().getBalance(user);
        boolean success = currentBalance >= amount;

        getRealAccount().transfer(user, toAccount, amount);
        transactionLog.add(new Transaction("TRANSFER to " + toAccount, amount, user, success));
    }

    @Override
    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionLog);
    }

    public void printTransactionLog() {
        System.out.println("\n📜 Transaction History:");
        if (transactionLog.isEmpty()) {
            System.out.println("   No transactions yet");
        } else {
            for (Transaction t : transactionLog) {
                System.out.println("   " + t);
            }
        }
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class BankAccountProxyDemo {

    public static void main(String[] args) {
        System.out.println("=== Proxy Pattern Demo - Protection Proxy with Logging ===\n");

        BankAccount account = new BankAccountProxy("ACC-12345", "Alice", 1000.00);

        System.out.println();

        // Example 1: Owner operations
        System.out.println("--- Example 1: Owner Operations ---\n");

        account.getBalance("Alice");
        System.out.println();

        account.deposit("Alice", 500.00);
        System.out.println();

        account.withdraw("Alice", 200.00);
        System.out.println();

        account.getBalance("Alice");

        // Example 2: Unauthorized access
        System.out.println("\n--- Example 2: Unauthorized Access ---\n");

        account.getBalance("Bob");
        System.out.println();

        account.withdraw("Bob", 100.00);
        System.out.println();

        account.deposit("Bob", 500.00);

        // Example 3: Transfer
        System.out.println("\n--- Example 3: Transfer ---\n");

        account.transfer("Alice", "ACC-67890", 300.00);
        System.out.println();

        account.getBalance("Alice");

        // Example 4: Invalid operations
        System.out.println("\n--- Example 4: Invalid Operations ---\n");

        account.deposit("Alice", -50.00);
        System.out.println();

        account.withdraw("Alice", 2000.00); // Insufficient funds

        // Example 5: Transaction log
        System.out.println("\n--- Example 5: Transaction Log ---");

        ((BankAccountProxy) account).printTransactionLog();

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Protection Proxy combines access control and logging.");
        System.out.println("   It verifies user identity, validates operations, and");
        System.out.println("   maintains a complete audit trail of all transactions!");
    }
}
