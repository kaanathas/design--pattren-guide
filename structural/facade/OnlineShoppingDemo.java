package structural.facade;

/**
 * Facade Pattern - Online Shopping Example
 * 
 * Demonstrates simplifying e-commerce checkout process
 */

// ============================================================================
// SUBSYSTEM CLASSES
// ============================================================================

/**
 * Subsystem 1 - Inventory System
 */
class InventorySystem {

    public boolean checkStock(String productId, int quantity) {
        System.out.println("📦 Inventory: Checking stock for product: " + productId);
        System.out.println("   Requested quantity: " + quantity);
        System.out.println("   ✓ Available in stock");
        return true;
    }

    public void reserveItem(String productId, int quantity) {
        System.out.println("📦 Inventory: Reserving " + quantity +
                " units of product: " + productId);
    }

    public void updateStock(String productId, int quantity) {
        System.out.println("📦 Inventory: Updating stock for product: " + productId);
        System.out.println("   Deducting " + quantity + " units");
    }
}

/**
 * Subsystem 2 - Payment Processor
 */
class PaymentProcessor {

    public boolean validateCard(String cardNumber) {
        System.out.println("💳 Payment: Validating card: ****" +
                cardNumber.substring(cardNumber.length() - 4));
        System.out.println("   ✓ Card is valid");
        return true;
    }

    public boolean processPayment(String cardNumber, double amount) {
        System.out.println("💳 Payment: Processing payment of $" +
                String.format("%.2f", amount));
        System.out.println("   Card: ****" + cardNumber.substring(cardNumber.length() - 4));
        System.out.println("   ✓ Payment successful");
        return true;
    }

    public String generateReceipt(String orderId, double amount) {
        String receiptId = "RCPT-" + System.currentTimeMillis();
        System.out.println("💳 Payment: Generating receipt: " + receiptId);
        return receiptId;
    }
}

/**
 * Subsystem 3 - Shipping Service
 */
class ShippingService {

    public double calculateShipping(String address, double weight) {
        System.out.println("🚚 Shipping: Calculating shipping cost");
        System.out.println("   Destination: " + address);
        System.out.println("   Weight: " + weight + " kg");
        double cost = weight * 2.5;
        System.out.println("   Shipping cost: $" + String.format("%.2f", cost));
        return cost;
    }

    public String createShipment(String orderId, String address) {
        String trackingNumber = "TRK-" + System.currentTimeMillis();
        System.out.println("🚚 Shipping: Creating shipment");
        System.out.println("   Order: " + orderId);
        System.out.println("   Tracking number: " + trackingNumber);
        return trackingNumber;
    }
}

/**
 * Subsystem 4 - Customer Service
 */
class CustomerService {

    public void sendOrderConfirmation(String email, String orderId) {
        System.out.println("📧 Customer Service: Sending order confirmation");
        System.out.println("   To: " + email);
        System.out.println("   Order ID: " + orderId);
    }

    public void sendShippingNotification(String email, String trackingNumber) {
        System.out.println("📧 Customer Service: Sending shipping notification");
        System.out.println("   To: " + email);
        System.out.println("   Tracking: " + trackingNumber);
    }
}

/**
 * Subsystem 5 - Order Management
 */
class OrderManagement {

    public String createOrder(String customerId, String productId, int quantity) {
        String orderId = "ORD-" + System.currentTimeMillis();
        System.out.println("📝 Order: Creating new order: " + orderId);
        System.out.println("   Customer: " + customerId);
        System.out.println("   Product: " + productId);
        System.out.println("   Quantity: " + quantity);
        return orderId;
    }

    public void updateOrderStatus(String orderId, String status) {
        System.out.println("📝 Order: Updating order " + orderId +
                " status to: " + status);
    }
}

// ============================================================================
// FACADE
// ============================================================================

/**
 * Facade - Simplifies online shopping checkout
 */
class OnlineShoppingFacade {
    private InventorySystem inventory;
    private PaymentProcessor payment;
    private ShippingService shipping;
    private CustomerService customerService;
    private OrderManagement orderManagement;

    public OnlineShoppingFacade() {
        this.inventory = new InventorySystem();
        this.payment = new PaymentProcessor();
        this.shipping = new ShippingService();
        this.customerService = new CustomerService();
        this.orderManagement = new OrderManagement();
    }

    public boolean checkout(
            String customerId,
            String email,
            String productId,
            int quantity,
            String cardNumber,
            double productPrice,
            String shippingAddress,
            double weight) {

        System.out.println("\n🛒 Processing checkout...\n");

        // Step 1: Check inventory
        if (!inventory.checkStock(productId, quantity)) {
            System.out.println("❌ Checkout failed: Out of stock\n");
            return false;
        }

        // Step 2: Reserve items
        inventory.reserveItem(productId, quantity);

        // Step 3: Calculate totals
        double subtotal = productPrice * quantity;
        double shippingCost = shipping.calculateShipping(shippingAddress, weight);
        double total = subtotal + shippingCost;

        System.out.println("\n💰 Order Summary:");
        System.out.println("   Subtotal: $" + String.format("%.2f", subtotal));
        System.out.println("   Shipping: $" + String.format("%.2f", shippingCost));
        System.out.println("   Total: $" + String.format("%.2f", total));
        System.out.println();

        // Step 4: Validate and process payment
        if (!payment.validateCard(cardNumber)) {
            System.out.println("❌ Checkout failed: Invalid card\n");
            return false;
        }

        if (!payment.processPayment(cardNumber, total)) {
            System.out.println("❌ Checkout failed: Payment declined\n");
            return false;
        }

        // Step 5: Create order
        String orderId = orderManagement.createOrder(customerId, productId, quantity);

        // Step 6: Update inventory
        inventory.updateStock(productId, quantity);

        // Step 7: Generate receipt
        String receiptId = payment.generateReceipt(orderId, total);

        // Step 8: Create shipment
        String trackingNumber = shipping.createShipment(orderId, shippingAddress);

        // Step 9: Update order status
        orderManagement.updateOrderStatus(orderId, "CONFIRMED");

        // Step 10: Send notifications
        customerService.sendOrderConfirmation(email, orderId);
        customerService.sendShippingNotification(email, trackingNumber);

        System.out.println("\n✅ Checkout completed successfully!");
        System.out.println("   Order ID: " + orderId);
        System.out.println("   Receipt: " + receiptId);
        System.out.println("   Tracking: " + trackingNumber + "\n");

        return true;
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class OnlineShoppingDemo {

    public static void main(String[] args) {
        System.out.println("=== Facade Pattern Demo - Online Shopping ===\n");

        OnlineShoppingFacade shop = new OnlineShoppingFacade();

        // Example 1: Successful checkout
        System.out.println("--- Example 1: Successful Checkout ---");
        shop.checkout(
                "CUST-001",
                "john@example.com",
                "PROD-123",
                2,
                "4532123456789012",
                49.99,
                "123 Main St, New York, NY 10001",
                1.5);

        // Example 2: Another order
        System.out.println("--- Example 2: Another Order ---");
        shop.checkout(
                "CUST-002",
                "jane@example.com",
                "PROD-456",
                1,
                "5412345678901234",
                99.99,
                "456 Oak Ave, Los Angeles, CA 90001",
                3.0);

        System.out.println("✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   Without Facade: Client needs to coordinate 5 subsystems");
        System.out.println("   (Inventory, Payment, Shipping, Customer Service, Orders)");
        System.out.println("   With Facade: Just call checkout() with order details!");
        System.out.println("   The facade orchestrates all subsystems automatically.");
    }
}
