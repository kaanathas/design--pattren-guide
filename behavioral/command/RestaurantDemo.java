package behavioral.command;

/**
 * Command Pattern - Restaurant Order System Example
 * 
 * Demonstrates Command pattern with queuing and order management.
 * Shows how commands can be queued and executed in order.
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// ============================================================================
// COMMAND INTERFACE
// ============================================================================

/**
 * Command interface for orders
 */
interface Order {
    void execute();

    String getDescription();
}

// ============================================================================
// RECEIVERS
// ============================================================================

/**
 * Receiver - Chef (prepares food)
 */
class Chef {
    private String name;

    public Chef(String name) {
        this.name = name;
    }

    public void cookBurger() {
        System.out.println("👨‍🍳 " + name + ": Cooking burger...");
    }

    public void cookPizza() {
        System.out.println("👨‍🍳 " + name + ": Making pizza...");
    }

    public void cookPasta() {
        System.out.println("👨‍🍳 " + name + ": Preparing pasta...");
    }

    public void cookSalad() {
        System.out.println("👨‍🍳 " + name + ": Tossing salad...");
    }
}

/**
 * Receiver - Bartender (prepares drinks)
 */
class Bartender {
    private String name;

    public Bartender(String name) {
        this.name = name;
    }

    public void makeCoffee() {
        System.out.println("☕ " + name + ": Brewing coffee...");
    }

    public void makeSmoothie() {
        System.out.println("🥤 " + name + ": Blending smoothie...");
    }

    public void makeSoda() {
        System.out.println("🥤 " + name + ": Pouring soda...");
    }
}

// ============================================================================
// CONCRETE COMMANDS
// ============================================================================

/**
 * Command - Burger Order
 */
class BurgerOrder implements Order {
    private Chef chef;
    private String customerName;

    public BurgerOrder(Chef chef, String customerName) {
        this.chef = chef;
        this.customerName = customerName;
    }

    @Override
    public void execute() {
        chef.cookBurger();
    }

    @Override
    public String getDescription() {
        return "🍔 Burger for " + customerName;
    }
}

/**
 * Command - Pizza Order
 */
class PizzaOrder implements Order {
    private Chef chef;
    private String customerName;

    public PizzaOrder(Chef chef, String customerName) {
        this.chef = chef;
        this.customerName = customerName;
    }

    @Override
    public void execute() {
        chef.cookPizza();
    }

    @Override
    public String getDescription() {
        return "🍕 Pizza for " + customerName;
    }
}

/**
 * Command - Pasta Order
 */
class PastaOrder implements Order {
    private Chef chef;
    private String customerName;

    public PastaOrder(Chef chef, String customerName) {
        this.chef = chef;
        this.customerName = customerName;
    }

    @Override
    public void execute() {
        chef.cookPasta();
    }

    @Override
    public String getDescription() {
        return "🍝 Pasta for " + customerName;
    }
}

/**
 * Command - Coffee Order
 */
class CoffeeOrder implements Order {
    private Bartender bartender;
    private String customerName;

    public CoffeeOrder(Bartender bartender, String customerName) {
        this.bartender = bartender;
        this.customerName = customerName;
    }

    @Override
    public void execute() {
        bartender.makeCoffee();
    }

    @Override
    public String getDescription() {
        return "☕ Coffee for " + customerName;
    }
}

/**
 * Composite Command - Combo Meal
 */
class ComboMealOrder implements Order {
    private List<Order> orders;
    private String customerName;

    public ComboMealOrder(String customerName) {
        this.orders = new ArrayList<>();
        this.customerName = customerName;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    @Override
    public void execute() {
        System.out.println("🍽️  Preparing combo meal for " + customerName);
        for (Order order : orders) {
            order.execute();
        }
    }

    @Override
    public String getDescription() {
        return "🍽️  Combo Meal for " + customerName + " (" + orders.size() + " items)";
    }
}

// ============================================================================
// INVOKER
// ============================================================================

/**
 * Invoker - Waiter (takes and manages orders)
 */
class Waiter {
    private String name;
    private Queue<Order> orderQueue;
    private List<Order> completedOrders;

    public Waiter(String name) {
        this.name = name;
        this.orderQueue = new LinkedList<>();
        this.completedOrders = new ArrayList<>();
    }

    public void takeOrder(Order order) {
        System.out.println("📝 " + name + " took order: " + order.getDescription());
        orderQueue.add(order);
    }

    public void processNextOrder() {
        if (orderQueue.isEmpty()) {
            System.out.println("❌ No orders in queue");
            return;
        }

        Order order = orderQueue.poll();
        System.out.println("\n🔔 Processing: " + order.getDescription());
        order.execute();
        completedOrders.add(order);
        System.out.println("✅ Order completed\n");
    }

    public void processAllOrders() {
        System.out.println("\n🔔 Processing all orders...\n");
        while (!orderQueue.isEmpty()) {
            processNextOrder();
        }
    }

    public void showOrderQueue() {
        System.out.println("\n📋 Order Queue (" + orderQueue.size() + " orders):");
        if (orderQueue.isEmpty()) {
            System.out.println("   (empty)");
        } else {
            int i = 1;
            for (Order order : orderQueue) {
                System.out.println("   " + i + ". " + order.getDescription());
                i++;
            }
        }
    }

    public void showCompletedOrders() {
        System.out.println("\n✅ Completed Orders (" + completedOrders.size() + "):");
        if (completedOrders.isEmpty()) {
            System.out.println("   (none)");
        } else {
            for (int i = 0; i < completedOrders.size(); i++) {
                System.out.println("   " + (i + 1) + ". " + completedOrders.get(i).getDescription());
            }
        }
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class RestaurantDemo {

    public static void main(String[] args) {
        System.out.println("=== Command Pattern Demo - Restaurant Order System ===\n");

        // Create receivers
        Chef chef = new Chef("Gordon");
        Bartender bartender = new Bartender("Tom");

        // Create invoker
        Waiter waiter = new Waiter("Alice");

        // Example 1: Taking orders
        System.out.println("--- Example 1: Taking Orders ---\n");

        waiter.takeOrder(new BurgerOrder(chef, "Customer 1"));
        waiter.takeOrder(new PizzaOrder(chef, "Customer 2"));
        waiter.takeOrder(new CoffeeOrder(bartender, "Customer 3"));
        waiter.takeOrder(new PastaOrder(chef, "Customer 4"));

        waiter.showOrderQueue();

        // Example 2: Processing orders one by one
        System.out.println("\n--- Example 2: Processing Orders ---");

        waiter.processNextOrder();
        waiter.processNextOrder();

        waiter.showOrderQueue();
        waiter.showCompletedOrders();

        // Example 3: Process remaining orders
        System.out.println("\n--- Example 3: Process All Remaining ---");

        waiter.processAllOrders();

        waiter.showOrderQueue();
        waiter.showCompletedOrders();

        // Example 4: Combo meal (composite command)
        System.out.println("\n--- Example 4: Combo Meal Order ---\n");

        Waiter waiter2 = new Waiter("Bob");

        ComboMealOrder combo = new ComboMealOrder("Customer 5");
        combo.addOrder(new BurgerOrder(chef, "Customer 5"));
        combo.addOrder(new PastaOrder(chef, "Customer 5"));
        combo.addOrder(new CoffeeOrder(bartender, "Customer 5"));

        waiter2.takeOrder(combo);
        waiter2.takeOrder(new PizzaOrder(chef, "Customer 6"));

        waiter2.showOrderQueue();
        waiter2.processAllOrders();

        // Example 5: Busy restaurant
        System.out.println("\n--- Example 5: Busy Restaurant ---\n");

        Waiter waiter3 = new Waiter("Charlie");

        System.out.println("📝 Taking multiple orders...\n");

        waiter3.takeOrder(new BurgerOrder(chef, "Table 1"));
        waiter3.takeOrder(new BurgerOrder(chef, "Table 2"));
        waiter3.takeOrder(new PizzaOrder(chef, "Table 3"));
        waiter3.takeOrder(new CoffeeOrder(bartender, "Table 1"));
        waiter3.takeOrder(new PastaOrder(chef, "Table 4"));
        waiter3.takeOrder(new CoffeeOrder(bartender, "Table 2"));

        waiter3.showOrderQueue();

        System.out.println("\n🔥 Kitchen processing orders...");
        waiter3.processAllOrders();

        waiter3.showCompletedOrders();

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Command pattern allows orders to be queued and");
        System.out.println("   processed independently. The waiter doesn't need to know");
        System.out.println("   how to cook - just takes orders and sends them to the");
        System.out.println("   kitchen. This decouples order-taking from order-execution!");
    }
}
