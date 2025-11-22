package structural.decorator;

/**
 * Decorator Pattern - Coffee Shop Example
 * 
 * The Decorator pattern attaches additional responsibilities to an object dynamically.
 * Decorators provide a flexible alternative to subclassing for extending functionality.
 * 
 * Key Components:
 * 1. Component - defines interface for objects that can have responsibilities added
 * 2. ConcreteComponent - defines object to which additional responsibilities can be attached
 * 3. Decorator - maintains reference to Component and defines interface conforming to Component
 * 4. ConcreteDecorator - adds responsibilities to the component
 */

// ============================================================================
// COMPONENT INTERFACE
// ============================================================================

/**
 * Component - Base interface for beverages
 */
interface Beverage {
    String getDescription();

    double getCost();
}

// ============================================================================
// CONCRETE COMPONENTS
// ============================================================================

/**
 * Concrete Component 1 - Espresso
 */
class Espresso implements Beverage {
    @Override
    public String getDescription() {
        return "Espresso";
    }

    @Override
    public double getCost() {
        return 1.99;
    }
}

/**
 * Concrete Component 2 - House Blend Coffee
 */
class HouseBlend implements Beverage {
    @Override
    public String getDescription() {
        return "House Blend Coffee";
    }

    @Override
    public double getCost() {
        return 0.89;
    }
}

/**
 * Concrete Component 3 - Dark Roast
 */
class DarkRoast implements Beverage {
    @Override
    public String getDescription() {
        return "Dark Roast Coffee";
    }

    @Override
    public double getCost() {
        return 0.99;
    }
}

// ============================================================================
// DECORATOR BASE CLASS
// ============================================================================

/**
 * Abstract Decorator - Base class for all condiment decorators
 */
abstract class CondimentDecorator implements Beverage {
    protected Beverage beverage;

    public CondimentDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public abstract String getDescription();
}

// ============================================================================
// CONCRETE DECORATORS
// ============================================================================

/**
 * Concrete Decorator 1 - Milk
 */
class Milk extends CondimentDecorator {
    public Milk(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 0.30;
    }
}

/**
 * Concrete Decorator 2 - Mocha
 */
class Mocha extends CondimentDecorator {
    public Mocha(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Mocha";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 0.50;
    }
}

/**
 * Concrete Decorator 3 - Whipped Cream
 */
class Whip extends CondimentDecorator {
    public Whip(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Whipped Cream";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 0.40;
    }
}

/**
 * Concrete Decorator 4 - Soy Milk
 */
class Soy extends CondimentDecorator {
    public Soy(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Soy";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 0.35;
    }
}

/**
 * Concrete Decorator 5 - Caramel
 */
class Caramel extends CondimentDecorator {
    public Caramel(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Caramel";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 0.45;
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing Decorator Pattern in action
 */
public class CoffeeShopDemo {

    public static void main(String[] args) {
        System.out.println("=== Decorator Pattern Demo - Coffee Shop ===\n");
        System.out.println("☕ Welcome to JavaBucks Coffee Shop!\n");

        // Example 1: Simple Espresso
        System.out.println("--- Order 1: Simple Espresso ---");
        Beverage beverage1 = new Espresso();
        printOrder(beverage1);

        // Example 2: Dark Roast with Milk and Mocha
        System.out.println("\n--- Order 2: Dark Roast with Milk and Mocha ---");
        Beverage beverage2 = new DarkRoast();
        beverage2 = new Milk(beverage2);
        beverage2 = new Mocha(beverage2);
        printOrder(beverage2);

        // Example 3: House Blend with everything!
        System.out.println("\n--- Order 3: House Blend Supreme ---");
        Beverage beverage3 = new HouseBlend();
        beverage3 = new Soy(beverage3);
        beverage3 = new Mocha(beverage3);
        beverage3 = new Whip(beverage3);
        printOrder(beverage3);

        // Example 4: Double Mocha Espresso
        System.out.println("\n--- Order 4: Double Mocha Espresso ---");
        Beverage beverage4 = new Espresso();
        beverage4 = new Mocha(beverage4);
        beverage4 = new Mocha(beverage4); // Double mocha!
        beverage4 = new Whip(beverage4);
        printOrder(beverage4);

        // Example 5: Caramel Macchiato Style
        System.out.println("\n--- Order 5: Caramel Macchiato Style ---");
        Beverage beverage5 = new Espresso();
        beverage5 = new Milk(beverage5);
        beverage5 = new Caramel(beverage5);
        beverage5 = new Whip(beverage5);
        printOrder(beverage5);

        // Example 6: Build your own
        System.out.println("\n--- Order 6: Custom Build ---");
        System.out.println("Building: Dark Roast → Soy → Mocha → Caramel → Whip");
        Beverage beverage6 = new DarkRoast();
        System.out.println("  Base: " + beverage6.getDescription() +
                " - $" + String.format("%.2f", beverage6.getCost()));

        beverage6 = new Soy(beverage6);
        System.out.println("  + Soy: " + beverage6.getDescription() +
                " - $" + String.format("%.2f", beverage6.getCost()));

        beverage6 = new Mocha(beverage6);
        System.out.println("  + Mocha: " + beverage6.getDescription() +
                " - $" + String.format("%.2f", beverage6.getCost()));

        beverage6 = new Caramel(beverage6);
        System.out.println("  + Caramel: " + beverage6.getDescription() +
                " - $" + String.format("%.2f", beverage6.getCost()));

        beverage6 = new Whip(beverage6);
        System.out.println("  Final: " + beverage6.getDescription() +
                " - $" + String.format("%.2f", beverage6.getCost()));

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   Decorators wrap objects dynamically, adding new behavior");
        System.out.println("   without modifying the original class. Each decorator adds");
        System.out.println("   its own functionality while delegating to the wrapped object.");
    }

    private static void printOrder(Beverage beverage) {
        System.out.println("📋 Order Details:");
        System.out.println("   Description: " + beverage.getDescription());
        System.out.println("   Total Cost: $" + String.format("%.2f", beverage.getCost()));
    }
}
