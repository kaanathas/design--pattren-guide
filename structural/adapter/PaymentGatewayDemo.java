package structural.adapter;

/**
 * Adapter Pattern - Payment Gateway Example
 * 
 * Demonstrates adapting different payment gateway APIs to a common interface
 */

// ============================================================================
// TARGET INTERFACE
// ============================================================================

/**
 * Target interface - Common payment interface expected by our application
 */
interface PaymentProcessor {
    boolean processPayment(String customerId, double amount);

    String getTransactionId();
}

// ============================================================================
// ADAPTEE 1 - PayPal
// ============================================================================

/**
 * Adaptee 1 - PayPal has its own interface
 */
class PayPalAPI {
    public void sendPayment(String email, double amount) {
        System.out.println("💳 PayPal: Processing payment of $" +
                String.format("%.2f", amount) + " for " + email);
    }

    public String getPaymentId() {
        return "PAYPAL-" + System.currentTimeMillis();
    }
}

// ============================================================================
// ADAPTEE 2 - Stripe
// ============================================================================

/**
 * Adaptee 2 - Stripe has a different interface
 */
class StripeAPI {
    public boolean charge(String token, int amountInCents) {
        System.out.println("💳 Stripe: Charging " + amountInCents +
                " cents using token: " + token);
        return true;
    }

    public String retrieveChargeId() {
        return "ch_" + System.currentTimeMillis();
    }
}

// ============================================================================
// ADAPTEE 3 - Square
// ============================================================================

/**
 * Adaptee 3 - Square has yet another interface
 */
class SquareAPI {
    public void makePayment(String customerId, String amount, String currency) {
        System.out.println("💳 Square: Processing " + currency + " " + amount +
                " for customer: " + customerId);
    }

    public String getReceiptNumber() {
        return "SQ-" + System.currentTimeMillis();
    }
}

// ============================================================================
// ADAPTERS
// ============================================================================

/**
 * Adapter 1 - PayPal Adapter
 */
class PayPalAdapter implements PaymentProcessor {
    private PayPalAPI paypalAPI;
    private String transactionId;

    public PayPalAdapter() {
        this.paypalAPI = new PayPalAPI();
    }

    @Override
    public boolean processPayment(String customerId, double amount) {
        paypalAPI.sendPayment(customerId, amount);
        transactionId = paypalAPI.getPaymentId();
        return true;
    }

    @Override
    public String getTransactionId() {
        return transactionId;
    }
}

/**
 * Adapter 2 - Stripe Adapter
 */
class StripeAdapter implements PaymentProcessor {
    private StripeAPI stripeAPI;
    private String transactionId;

    public StripeAdapter() {
        this.stripeAPI = new StripeAPI();
    }

    @Override
    public boolean processPayment(String customerId, double amount) {
        // Convert dollars to cents
        int amountInCents = (int) (amount * 100);
        boolean success = stripeAPI.charge(customerId, amountInCents);
        if (success) {
            transactionId = stripeAPI.retrieveChargeId();
        }
        return success;
    }

    @Override
    public String getTransactionId() {
        return transactionId;
    }
}

/**
 * Adapter 3 - Square Adapter
 */
class SquareAdapter implements PaymentProcessor {
    private SquareAPI squareAPI;
    private String transactionId;

    public SquareAdapter() {
        this.squareAPI = new SquareAPI();
    }

    @Override
    public boolean processPayment(String customerId, double amount) {
        squareAPI.makePayment(customerId, String.format("%.2f", amount), "USD");
        transactionId = squareAPI.getReceiptNumber();
        return true;
    }

    @Override
    public String getTransactionId() {
        return transactionId;
    }
}

// ============================================================================
// CLIENT
// ============================================================================

/**
 * Client - E-commerce checkout system
 */
class CheckoutService {
    private PaymentProcessor paymentProcessor;

    public void setPaymentProcessor(PaymentProcessor processor) {
        this.paymentProcessor = processor;
    }

    public void checkout(String customerId, double amount) {
        System.out.println("\n🛒 Processing checkout...");
        System.out.println("   Customer: " + customerId);
        System.out.println("   Amount: $" + String.format("%.2f", amount));

        boolean success = paymentProcessor.processPayment(customerId, amount);

        if (success) {
            String txnId = paymentProcessor.getTransactionId();
            System.out.println("   ✅ Payment successful!");
            System.out.println("   Transaction ID: " + txnId);
        } else {
            System.out.println("   ❌ Payment failed!");
        }
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class PaymentGatewayDemo {

    public static void main(String[] args) {
        System.out.println("=== Adapter Pattern Demo - Payment Gateway ===\n");
        System.out.println("🏪 E-Commerce Payment System\n");

        CheckoutService checkout = new CheckoutService();

        // Example 1: PayPal payment
        System.out.println("--- Example 1: PayPal Payment ---");
        checkout.setPaymentProcessor(new PayPalAdapter());
        checkout.checkout("customer@email.com", 99.99);

        // Example 2: Stripe payment
        System.out.println("\n--- Example 2: Stripe Payment ---");
        checkout.setPaymentProcessor(new StripeAdapter());
        checkout.checkout("tok_visa", 149.50);

        // Example 3: Square payment
        System.out.println("\n--- Example 3: Square Payment ---");
        checkout.setPaymentProcessor(new SquareAdapter());
        checkout.checkout("CUST-12345", 75.25);

        // Example 4: Multiple payments with different gateways
        System.out.println("\n--- Example 4: Processing Multiple Orders ---");

        String[][] orders = {
                { "PayPal", "john@example.com", "299.99" },
                { "Stripe", "tok_mastercard", "450.00" },
                { "Square", "CUST-67890", "125.75" },
                { "PayPal", "jane@example.com", "89.99" }
        };

        for (int i = 0; i < orders.length; i++) {
            System.out.println("\n📦 Order " + (i + 1) + ":");

            // Select appropriate adapter based on gateway
            switch (orders[i][0]) {
                case "PayPal":
                    checkout.setPaymentProcessor(new PayPalAdapter());
                    break;
                case "Stripe":
                    checkout.setPaymentProcessor(new StripeAdapter());
                    break;
                case "Square":
                    checkout.setPaymentProcessor(new SquareAdapter());
                    break;
            }

            checkout.checkout(orders[i][1], Double.parseDouble(orders[i][2]));
        }

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   Each payment gateway has a different API, but the Adapter");
        System.out.println("   pattern allows our CheckoutService to work with all of them");
        System.out.println("   through a common PaymentProcessor interface. We can easily");
        System.out.println("   add new payment gateways without changing existing code!");
    }
}
