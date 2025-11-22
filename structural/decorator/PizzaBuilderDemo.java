package structural.decorator;

/**
 * Decorator Pattern - Pizza Builder Example
 * 
 * Demonstrates building custom pizzas with various toppings
 */

// ============================================================================
// COMPONENT INTERFACE
// ============================================================================

/**
 * Component - Pizza interface
 */
interface Pizza {
    String getDescription();

    double getCost();

    int getCalories();
}

// ============================================================================
// CONCRETE COMPONENTS
// ============================================================================

/**
 * Concrete Component 1 - Margherita Pizza
 */
class MargheritaPizza implements Pizza {
    @Override
    public String getDescription() {
        return "Margherita Pizza (Tomato, Mozzarella, Basil)";
    }

    @Override
    public double getCost() {
        return 8.99;
    }

    @Override
    public int getCalories() {
        return 800;
    }
}

/**
 * Concrete Component 2 - Pepperoni Pizza
 */
class PepperoniPizza implements Pizza {
    @Override
    public String getDescription() {
        return "Pepperoni Pizza (Tomato, Mozzarella, Pepperoni)";
    }

    @Override
    public double getCost() {
        return 10.99;
    }

    @Override
    public int getCalories() {
        return 950;
    }
}

/**
 * Concrete Component 3 - Veggie Pizza
 */
class VeggiePizza implements Pizza {
    @Override
    public String getDescription() {
        return "Veggie Pizza (Tomato, Mozzarella, Vegetables)";
    }

    @Override
    public double getCost() {
        return 9.99;
    }

    @Override
    public int getCalories() {
        return 700;
    }
}

// ============================================================================
// DECORATOR BASE CLASS
// ============================================================================

/**
 * Abstract Decorator - Base class for toppings
 */
abstract class ToppingDecorator implements Pizza {
    protected Pizza pizza;

    public ToppingDecorator(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public abstract String getDescription();

    @Override
    public abstract double getCost();

    @Override
    public abstract int getCalories();
}

// ============================================================================
// CONCRETE DECORATORS
// ============================================================================

/**
 * Concrete Decorator 1 - Extra Cheese
 */
class ExtraCheeseTopping extends ToppingDecorator {
    public ExtraCheeseTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " + Extra Cheese";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 1.50;
    }

    @Override
    public int getCalories() {
        return pizza.getCalories() + 150;
    }
}

/**
 * Concrete Decorator 2 - Mushrooms
 */
class MushroomsTopping extends ToppingDecorator {
    public MushroomsTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " + Mushrooms";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 1.00;
    }

    @Override
    public int getCalories() {
        return pizza.getCalories() + 50;
    }
}

/**
 * Concrete Decorator 3 - Olives
 */
class OlivesTopping extends ToppingDecorator {
    public OlivesTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " + Olives";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 0.75;
    }

    @Override
    public int getCalories() {
        return pizza.getCalories() + 40;
    }
}

/**
 * Concrete Decorator 4 - Bacon
 */
class BaconTopping extends ToppingDecorator {
    public BaconTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " + Bacon";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 2.00;
    }

    @Override
    public int getCalories() {
        return pizza.getCalories() + 200;
    }
}

/**
 * Concrete Decorator 5 - Jalapeños
 */
class JalapenosTopping extends ToppingDecorator {
    public JalapenosTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " + Jalapeños 🌶️";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 0.50;
    }

    @Override
    public int getCalories() {
        return pizza.getCalories() + 10;
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing pizza customization
 */
public class PizzaBuilderDemo {

    public static void main(String[] args) {
        System.out.println("=== Decorator Pattern Demo - Pizza Builder ===\n");
        System.out.println("🍕 Welcome to Decorator's Pizzeria!\n");

        // Example 1: Simple Margherita
        System.out.println("--- Order 1: Classic Margherita ---");
        Pizza pizza1 = new MargheritaPizza();
        printPizza(pizza1);

        // Example 2: Margherita with extra cheese
        System.out.println("\n--- Order 2: Margherita + Extra Cheese ---");
        Pizza pizza2 = new MargheritaPizza();
        pizza2 = new ExtraCheeseTopping(pizza2);
        printPizza(pizza2);

        // Example 3: Veggie Supreme
        System.out.println("\n--- Order 3: Veggie Supreme ---");
        Pizza pizza3 = new VeggiePizza();
        pizza3 = new MushroomsTopping(pizza3);
        pizza3 = new OlivesTopping(pizza3);
        pizza3 = new ExtraCheeseTopping(pizza3);
        printPizza(pizza3);

        // Example 4: Meat Lover's
        System.out.println("\n--- Order 4: Meat Lover's Special ---");
        Pizza pizza4 = new PepperoniPizza();
        pizza4 = new BaconTopping(pizza4);
        pizza4 = new ExtraCheeseTopping(pizza4);
        printPizza(pizza4);

        // Example 5: Spicy Deluxe
        System.out.println("\n--- Order 5: Spicy Deluxe ---");
        Pizza pizza5 = new MargheritaPizza();
        pizza5 = new JalapenosTopping(pizza5);
        pizza5 = new OlivesTopping(pizza5);
        pizza5 = new MushroomsTopping(pizza5);
        pizza5 = new ExtraCheeseTopping(pizza5);
        printPizza(pizza5);

        // Example 6: Build step by step
        System.out.println("\n--- Order 6: Custom Build (Step by Step) ---");
        Pizza pizza6 = new VeggiePizza();
        System.out.println("Base:           " + formatPizza(pizza6));

        pizza6 = new MushroomsTopping(pizza6);
        System.out.println("+ Mushrooms:    " + formatPizza(pizza6));

        pizza6 = new OlivesTopping(pizza6);
        System.out.println("+ Olives:       " + formatPizza(pizza6));

        pizza6 = new BaconTopping(pizza6);
        System.out.println("+ Bacon:        " + formatPizza(pizza6));

        pizza6 = new JalapenosTopping(pizza6);
        System.out.println("+ Jalapeños:    " + formatPizza(pizza6));

        pizza6 = new ExtraCheeseTopping(pizza6);
        System.out.println("Final:          " + formatPizza(pizza6));

        // Example 7: Compare pizzas
        System.out.println("\n--- Order 7: Comparing Options ---");
        Pizza simple = new MargheritaPizza();
        Pizza loaded = new MargheritaPizza();
        loaded = new ExtraCheeseTopping(loaded);
        loaded = new MushroomsTopping(loaded);
        loaded = new OlivesTopping(loaded);
        loaded = new BaconTopping(loaded);

        System.out.println("Option A (Simple):");
        printPizza(simple);

        System.out.println("\nOption B (Loaded):");
        printPizza(loaded);

        System.out.println("\nPrice difference: $" +
                String.format("%.2f", loaded.getCost() - simple.getCost()));
        System.out.println("Calorie difference: " +
                (loaded.getCalories() - simple.getCalories()) + " cal");

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   Each topping decorator adds its own cost and calories");
        System.out.println("   while preserving the base pizza. You can mix and match");
        System.out.println("   toppings in any combination without creating new classes!");
    }

    private static void printPizza(Pizza pizza) {
        System.out.println("📋 Pizza Details:");
        System.out.println("   " + pizza.getDescription());
        System.out.println("   Cost: $" + String.format("%.2f", pizza.getCost()));
        System.out.println("   Calories: " + pizza.getCalories() + " cal");
    }

    private static String formatPizza(Pizza pizza) {
        return String.format("$%.2f | %d cal", pizza.getCost(), pizza.getCalories());
    }
}
