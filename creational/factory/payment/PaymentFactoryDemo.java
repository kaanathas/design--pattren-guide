package creational.factory.payment;

/**
 * Real-world example: Payment Processing System
 * Demonstrates Factory Method with parameterized creation
 */

// ============================================================================
// PRODUCT INTERFACE AND IMPLEMENTATIONS
// ============================================================================

/**
 * Payment Interface - defines contract for all payment methods
 */
interface Payment {
    void processPayment(double amount);

    void refund(double amount);

    String getPaymentMethod();

    boolean isAvailable();
}

/**
 * Credit Card Payment
 */
class CreditCardPayment implements Payment {
    private String cardNumber;
    private String cvv;

    public CreditCardPayment(String cardNumber, String cvv) {
        this.cardNumber = maskCardNumber(cardNumber);
        this.cvv = cvv;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("💳 Processing Credit Card Payment");
        System.out.println("   Card: " + cardNumber);
        System.out.println("   Amount: $" + amount);
        System.out.println("   Status: Authorized ✓");
        System.out.println("   Transaction ID: CC-" + System.currentTimeMillis());
    }

    @Override
    public void refund(double amount) {
        System.out.println("↩️  Refunding $" + amount + " to card " + cardNumber);
    }

    @Override
    public String getPaymentMethod() {
        return "Credit Card";
    }

    @Override
    public boolean isAvailable() {
        return true; // Credit cards are always available
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber.length() < 4)
            return "****";
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}

/**
 * PayPal Payment
 */
class PayPalPayment implements Payment {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("🅿️  Processing PayPal Payment");
        System.out.println("   Account: " + email);
        System.out.println("   Amount: $" + amount);
        System.out.println("   Redirecting to PayPal...");
        System.out.println("   Status: Payment Completed ✓");
        System.out.println("   Transaction ID: PP-" + System.currentTimeMillis());
    }

    @Override
    public void refund(double amount) {
        System.out.println("↩️  Refunding $" + amount + " to PayPal account " + email);
    }

    @Override
    public String getPaymentMethod() {
        return "PayPal";
    }

    @Override
    public boolean isAvailable() {
        return true;
    }
}

/**
 * Cryptocurrency Payment
 */
class CryptoPayment implements Payment {
    private String walletAddress;
    private String cryptoType;

    public CryptoPayment(String walletAddress, String cryptoType) {
        this.walletAddress = walletAddress;
        this.cryptoType = cryptoType;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("₿  Processing Cryptocurrency Payment");
        System.out.println("   Type: " + cryptoType);
        System.out.println("   Wallet: " + walletAddress.substring(0, 10) + "...");
        System.out.println("   Amount: $" + amount);
        System.out.println("   Waiting for blockchain confirmation...");
        System.out.println("   Status: Confirmed ✓");
        System.out.println("   Transaction Hash: 0x" + Integer.toHexString((int) System.currentTimeMillis()));
    }

    @Override
    public void refund(double amount) {
        System.out.println("↩️  Refunding $" + amount + " in " + cryptoType);
    }

    @Override
    public String getPaymentMethod() {
        return "Cryptocurrency (" + cryptoType + ")";
    }

    @Override
    public boolean isAvailable() {
        return true;
    }
}

/**
 * Bank Transfer Payment
 */
class BankTransferPayment implements Payment {
    private String accountNumber;
    private String bankName;

    public BankTransferPayment(String accountNumber, String bankName) {
        this.accountNumber = maskAccountNumber(accountNumber);
        this.bankName = bankName;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("🏦 Processing Bank Transfer");
        System.out.println("   Bank: " + bankName);
        System.out.println("   Account: " + accountNumber);
        System.out.println("   Amount: $" + amount);
        System.out.println("   Processing time: 1-3 business days");
        System.out.println("   Status: Initiated ✓");
        System.out.println("   Reference: BT-" + System.currentTimeMillis());
    }

    @Override
    public void refund(double amount) {
        System.out.println("↩️  Refunding $" + amount + " to account " + accountNumber);
    }

    @Override
    public String getPaymentMethod() {
        return "Bank Transfer";
    }

    @Override
    public boolean isAvailable() {
        return true;
    }

    private String maskAccountNumber(String accountNumber) {
        if (accountNumber.length() < 4)
            return "****";
        return "****" + accountNumber.substring(accountNumber.length() - 4);
    }
}

// ============================================================================
// FACTORY
// ============================================================================

/**
 * Payment Method Types
 */
enum PaymentMethod {
    CREDIT_CARD, PAYPAL, CRYPTO, BANK_TRANSFER
}

/**
 * Payment Factory - Creates payment processors
 */
class PaymentFactory {

    /**
     * Creates a payment processor based on method and parameters
     */
    public static Payment createPayment(PaymentMethod method, String... params) {
        switch (method) {
            case CREDIT_CARD:
                if (params.length < 2) {
                    throw new IllegalArgumentException("Credit card requires card number and CVV");
                }
                return new CreditCardPayment(params[0], params[1]);

            case PAYPAL:
                if (params.length < 1) {
                    throw new IllegalArgumentException("PayPal requires email address");
                }
                return new PayPalPayment(params[0]);

            case CRYPTO:
                if (params.length < 2) {
                    throw new IllegalArgumentException("Crypto requires wallet address and type");
                }
                return new CryptoPayment(params[0], params[1]);

            case BANK_TRANSFER:
                if (params.length < 2) {
                    throw new IllegalArgumentException("Bank transfer requires account number and bank name");
                }
                return new BankTransferPayment(params[0], params[1]);

            default:
                throw new IllegalArgumentException("Unsupported payment method: " + method);
        }
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demonstrates Payment Factory Pattern
 */
public class PaymentFactoryDemo {

    public static void main(String[] args) {
        System.out.println("=== Payment Processing System ===\n");

        // Example 1: Different payment methods
        System.out.println("--- Example 1: Processing Different Payments ---\n");
        processDifferentPayments();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Example 2: E-commerce checkout
        System.out.println("--- Example 2: E-commerce Checkout ---\n");
        simulateCheckout();

        System.out.println("\n" + "=".repeat(60) + "\n");

        // Example 3: Subscription payment
        System.out.println("--- Example 3: Monthly Subscription ---\n");
        processSubscription();
    }

    /**
     * Process payments using different methods
     */
    private static void processDifferentPayments() {
        // Credit Card
        Payment creditCard = PaymentFactory.createPayment(
                PaymentMethod.CREDIT_CARD,
                "4532123456789012",
                "123");
        creditCard.processPayment(99.99);

        System.out.println();

        // PayPal
        Payment paypal = PaymentFactory.createPayment(
                PaymentMethod.PAYPAL,
                "user@example.com");
        paypal.processPayment(149.99);

        System.out.println();

        // Cryptocurrency
        Payment crypto = PaymentFactory.createPayment(
                PaymentMethod.CRYPTO,
                "1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa",
                "Bitcoin");
        crypto.processPayment(299.99);

        System.out.println();

        // Bank Transfer
        Payment bank = PaymentFactory.createPayment(
                PaymentMethod.BANK_TRANSFER,
                "9876543210",
                "Chase Bank");
        bank.processPayment(499.99);
    }

    /**
     * Simulate e-commerce checkout
     */
    private static void simulateCheckout() {
        double cartTotal = 249.99;
        System.out.println("🛒 Shopping Cart Total: $" + cartTotal);
        System.out.println("📋 Available Payment Methods:");
        System.out.println("   1. Credit Card");
        System.out.println("   2. PayPal");
        System.out.println("   3. Cryptocurrency");
        System.out.println("   4. Bank Transfer\n");

        // Customer selects PayPal
        System.out.println("👤 Customer selected: PayPal\n");
        Payment payment = PaymentFactory.createPayment(
                PaymentMethod.PAYPAL,
                "customer@email.com");
        payment.processPayment(cartTotal);

        System.out.println("\n✅ Order confirmed! Thank you for your purchase.");
    }

    /**
     * Process monthly subscription
     */
    private static void processSubscription() {
        double subscriptionFee = 29.99;
        System.out.println("📅 Monthly Subscription: Premium Plan");
        System.out.println("💰 Amount: $" + subscriptionFee + "/month\n");

        // Use saved credit card for recurring payment
        Payment payment = PaymentFactory.createPayment(
                PaymentMethod.CREDIT_CARD,
                "5500000000000004",
                "456");
        payment.processPayment(subscriptionFee);

        System.out.println("\n✅ Subscription renewed successfully!");
        System.out.println("📆 Next billing date: December 21, 2025");
    }
}
