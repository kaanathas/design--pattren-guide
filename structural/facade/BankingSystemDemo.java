package structural.facade;

/**
 * Facade Pattern - Banking System Example
 * 
 * Demonstrates simplifying complex banking operations
 */

// ============================================================================
// SUBSYSTEM CLASSES
// ============================================================================

/**
 * Subsystem 1 - Account Manager
 */
class AccountManager {

    public boolean checkBalance(String accountNumber, double amount) {
        System.out.println("💰 Checking balance for account: " + accountNumber);
        // Simulate balance check
        double balance = 5000.00;
        System.out.println("   Current balance: $" + balance);

        if (balance >= amount) {
            System.out.println("   ✓ Sufficient funds");
            return true;
        } else {
            System.out.println("   ✗ Insufficient funds");
            return false;
        }
    }

    public void debit(String accountNumber, double amount) {
        System.out.println("💰 Debiting $" + amount + " from account: " + accountNumber);
    }

    public void credit(String accountNumber, double amount) {
        System.out.println("💰 Crediting $" + amount + " to account: " + accountNumber);
    }
}

/**
 * Subsystem 2 - Security Manager
 */
class SecurityManager {

    public boolean authenticate(String username, String password) {
        System.out.println("🔐 Authenticating user: " + username);
        // Simulate authentication
        System.out.println("   ✓ Authentication successful");
        return true;
    }

    public boolean authorize(String username, String operation) {
        System.out.println("🔐 Authorizing " + username + " for operation: " + operation);
        // Simulate authorization
        System.out.println("   ✓ Authorization granted");
        return true;
    }

    public void logActivity(String username, String activity) {
        System.out.println("📝 Logging activity: " + username + " - " + activity);
    }
}

/**
 * Subsystem 3 - Transaction Manager
 */
class TransactionManager {

    public String createTransaction(String type, double amount) {
        String txnId = "TXN-" + System.currentTimeMillis();
        System.out.println("📊 Creating " + type + " transaction: " + txnId);
        System.out.println("   Amount: $" + amount);
        return txnId;
    }

    public void recordTransaction(String txnId) {
        System.out.println("📊 Recording transaction: " + txnId);
    }

    public void rollbackTransaction(String txnId) {
        System.out.println("📊 Rolling back transaction: " + txnId);
    }
}

/**
 * Subsystem 4 - Notification Service
 */
class NotificationService {

    public void sendEmail(String email, String message) {
        System.out.println("📧 Sending email to: " + email);
        System.out.println("   Message: " + message);
    }

    public void sendSMS(String phone, String message) {
        System.out.println("📱 Sending SMS to: " + phone);
        System.out.println("   Message: " + message);
    }
}

/**
 * Subsystem 5 - Fraud Detection
 */
class FraudDetection {

    public boolean checkForFraud(String accountNumber, double amount, String location) {
        System.out.println("🚨 Running fraud detection...");
        System.out.println("   Account: " + accountNumber);
        System.out.println("   Amount: $" + amount);
        System.out.println("   Location: " + location);

        // Simulate fraud check
        if (amount > 10000) {
            System.out.println("   ⚠️  Large transaction flagged for review");
        } else {
            System.out.println("   ✓ No fraud detected");
        }
        return true;
    }
}

// ============================================================================
// FACADE
// ============================================================================

/**
 * Facade - Simplifies banking operations
 */
class BankingFacade {
    private AccountManager accountManager;
    private SecurityManager securityManager;
    private TransactionManager transactionManager;
    private NotificationService notificationService;
    private FraudDetection fraudDetection;

    public BankingFacade() {
        this.accountManager = new AccountManager();
        this.securityManager = new SecurityManager();
        this.transactionManager = new TransactionManager();
        this.notificationService = new NotificationService();
        this.fraudDetection = new FraudDetection();
    }

    public boolean transferMoney(
            String username,
            String password,
            String fromAccount,
            String toAccount,
            double amount,
            String email) {

        System.out.println("\n💸 Processing money transfer...\n");

        // Step 1: Authenticate
        if (!securityManager.authenticate(username, password)) {
            System.out.println("❌ Transfer failed: Authentication failed\n");
            return false;
        }

        // Step 2: Authorize
        if (!securityManager.authorize(username, "TRANSFER")) {
            System.out.println("❌ Transfer failed: Authorization failed\n");
            return false;
        }

        // Step 3: Fraud check
        if (!fraudDetection.checkForFraud(fromAccount, amount, "Online")) {
            System.out.println("❌ Transfer failed: Fraud detected\n");
            return false;
        }

        // Step 4: Check balance
        if (!accountManager.checkBalance(fromAccount, amount)) {
            System.out.println("❌ Transfer failed: Insufficient funds\n");
            return false;
        }

        // Step 5: Create transaction
        String txnId = transactionManager.createTransaction("TRANSFER", amount);

        // Step 6: Execute transfer
        accountManager.debit(fromAccount, amount);
        accountManager.credit(toAccount, amount);

        // Step 7: Record transaction
        transactionManager.recordTransaction(txnId);

        // Step 8: Log activity
        securityManager.logActivity(username, "Transfer: $" + amount);

        // Step 9: Send notification
        notificationService.sendEmail(email,
                "Transfer of $" + amount + " completed successfully. Txn: " + txnId);

        System.out.println("\n✅ Transfer completed successfully!\n");
        return true;
    }

    public void checkBalance(String username, String password, String accountNumber) {
        System.out.println("\n💰 Checking account balance...\n");

        if (securityManager.authenticate(username, password)) {
            accountManager.checkBalance(accountNumber, 0);
            securityManager.logActivity(username, "Balance inquiry");
        }

        System.out.println();
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class BankingSystemDemo {

    public static void main(String[] args) {
        System.out.println("=== Facade Pattern Demo - Banking System ===\n");

        BankingFacade bank = new BankingFacade();

        // Example 1: Transfer money
        System.out.println("--- Example 1: Money Transfer ---");
        bank.transferMoney(
                "john_doe",
                "password123",
                "ACC-001",
                "ACC-002",
                500.00,
                "john@example.com");

        // Example 2: Check balance
        System.out.println("--- Example 2: Balance Inquiry ---");
        bank.checkBalance("john_doe", "password123", "ACC-001");

        // Example 3: Large transfer
        System.out.println("--- Example 3: Large Transfer ---");
        bank.transferMoney(
                "jane_smith",
                "secure456",
                "ACC-003",
                "ACC-004",
                15000.00,
                "jane@example.com");

        System.out.println("✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   Without Facade: Client needs to interact with 5+ subsystems");
        System.out.println("   (AccountManager, SecurityManager, TransactionManager, etc.)");
        System.out.println("   With Facade: Just call transferMoney() - one simple method!");
        System.out.println("   The facade handles all the complex orchestration internally.");
    }
}
