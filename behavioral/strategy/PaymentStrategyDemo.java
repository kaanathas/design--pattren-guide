package behavioral.strategy;

/**
 * Strategy Pattern - Payment Processing Example
 * 
 * The Strategy pattern defines a family of algorithms, encapsulates each one,
 * and makes them interchangeable. Strategy lets the algorithm vary independently
 * from clients that use it.
 */

// ============================================================================
// STRATEGY INTERFACE
// ============================================================================

/**
 * Strategy Interface - defines the contract for all payment strategies
 */
interface PaymentStrategy {
    void pay(double amount);

    String getPaymentType();
}

// ============================================================================
// CONCRETE STRATEGIES
// ============================================================================

/**
 * Concrete Strategy 1 - Credit Card Payment
 */
class CreditCardStrategy implements PaymentStrategy {
    private String cardNumber;
    private String name;
    private String cvv;
    private String expiryDate;

    public CreditCardStrategy(String cardNumber, String name, String cvv, String expiryDate) {
        this.cardNumber = cardNumber;
        this.name = name;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }

    @Override
    public void pay(double amount) {
        System.out.println("💳 Paying $" + amount + " using Credit Card");
        System.out.println("   Card: **** **** **** " + cardNumber.substring(cardNumber.length() - 4));
        System.out.println("   Name: " + name);
        System.out.println("   ✓ Payment successful!");
    }

    @Override
    public String getPaymentType() {
        return "Credit Card";
    }
}

/**
 * Concrete Strategy 2 - PayPal Payment
 */
class PayPalStrategy implements PaymentStrategy {
    private String email;
    private String password;

    public PayPalStrategy(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public void pay(double amount) {
        System.out.println("🅿️  Paying $" + amount + " using PayPal");
        System.out.println("   Email: " + email);
        System.out.println("   Logging in...");
        System.out.println("   ✓ Payment successful!");
    }

    @Override
    public String getPaymentType() {
        return "PayPal";
    }
}

/**
 * Concrete Strategy 3 - Bitcoin Payment
 */
class BitcoinStrategy implements PaymentStrategy {
    private String walletAddress;

    public BitcoinStrategy(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    @Override
    public void pay(double amount) {
        System.out.println("₿  Paying $" + amount + " using Bitcoin");
        System.out.println("   Wallet: " + walletAddress.substring(0, 10) + "...");
        System.out.println("   Waiting for blockchain confirmation...");
        System.out.println("   ✓ Payment confirmed!");
    }

    @Override
    public String getPaymentType() {
        return "Bitcoin";
    }
}

// ============================================================================
// CONTEXT
// ============================================================================

/**
 * Context - Shopping Cart that uses a payment strategy
 */
class ShoppingCart {
    private PaymentStrategy paymentStrategy;

    /**
     * Set the payment strategy at runtime
     */
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    /**
     * Checkout using the selected payment strategy
     */
    public void checkout(double amount) {
        if (paymentStrategy == null) {
            System.out.println("❌ Please select a payment method!");
            return;
        }

        System.out.println("\n🛒 Processing checkout...");
        System.out.println("   Total Amount: $" + amount);
        System.out.println("   Payment Method: " + paymentStrategy.getPaymentType());
        paymentStrategy.pay(amount);
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing Strategy Pattern in action
 */
public class PaymentStrategyDemo {

    public static void main(String[] args) {
        System.out.println("=== Strategy Pattern Demo - Payment Processing ===\n");

        ShoppingCart cart = new ShoppingCart();

        // Example 1: Pay with Credit Card
        System.out.println("--- Example 1: Credit Card Payment ---");
        cart.setPaymentStrategy(new CreditCardStrategy(
                "1234567890123456",
                "John Doe",
                "123",
                "12/25"));
        cart.checkout(250.00);

        // Example 2: Pay with PayPal
        System.out.println("\n--- Example 2: PayPal Payment ---");
        cart.setPaymentStrategy(new PayPalStrategy(
                "john.doe@email.com",
                "securePassword123"));
        cart.checkout(150.00);

        // Example 3: Pay with Bitcoin
        System.out.println("\n--- Example 3: Bitcoin Payment ---");
        cart.setPaymentStrategy(new BitcoinStrategy(
                "1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa"));
        cart.checkout(500.00);

        // Example 4: Change strategy at runtime
        System.out.println("\n--- Example 4: Changing Strategy at Runtime ---");
        System.out.println("Customer changes payment method from Bitcoin to Credit Card");
        cart.setPaymentStrategy(new CreditCardStrategy(
                "9876543210987654",
                "Jane Smith",
                "456",
                "06/26"));
        cart.checkout(99.99);

        System.out.println("\n✅ Demo completed!");
    }
}
