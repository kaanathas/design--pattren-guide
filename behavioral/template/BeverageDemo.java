package behavioral.template;

/**
 * Template Method Pattern - Beverage Example
 * 
 * The Template Method pattern defines the skeleton of an algorithm in a base class,
 * letting subclasses override specific steps without changing the algorithm's structure.
 * 
 * This classic example shows how coffee and tea preparation follow the same steps
 * but with different implementations.
 */

// ============================================================================
// ABSTRACT CLASS
// ============================================================================

/**
 * Abstract class defining the template method
 */
abstract class CaffeineBeverage {

    /**
     * Template Method - defines the algorithm skeleton
     * Final to prevent subclasses from changing the algorithm structure
     */
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()) {
            addCondiments();
        }
    }

    // Common operations - same for all beverages
    private void boilWater() {
        System.out.println("💧 Boiling water");
    }

    private void pourInCup() {
        System.out.println("☕ Pouring into cup");
    }

    // Primitive operations - must be implemented by subclasses
    protected abstract void brew();

    protected abstract void addCondiments();

    // Hook - subclasses can override this to change behavior
    protected boolean customerWantsCondiments() {
        return true;
    }
}

// ============================================================================
// CONCRETE CLASSES
// ============================================================================

/**
 * Concrete class - Coffee
 */
class Coffee extends CaffeineBeverage {

    @Override
    protected void brew() {
        System.out.println("☕ Dripping coffee through filter");
    }

    @Override
    protected void addCondiments() {
        System.out.println("☕ Adding sugar and milk");
    }
}

/**
 * Concrete class - Tea
 */
class Tea extends CaffeineBeverage {

    @Override
    protected void brew() {
        System.out.println("🍵 Steeping the tea");
    }

    @Override
    protected void addCondiments() {
        System.out.println("🍵 Adding lemon");
    }
}

/**
 * Concrete class - Black Coffee (uses hook)
 */
class BlackCoffee extends CaffeineBeverage {

    @Override
    protected void brew() {
        System.out.println("☕ Dripping strong coffee through filter");
    }

    @Override
    protected void addCondiments() {
        System.out.println("☕ Adding condiments");
    }

    @Override
    protected boolean customerWantsCondiments() {
        return false; // No condiments for black coffee
    }
}

/**
 * Concrete class - Green Tea
 */
class GreenTea extends CaffeineBeverage {

    @Override
    protected void brew() {
        System.out.println("🍵 Steeping green tea leaves");
    }

    @Override
    protected void addCondiments() {
        System.out.println("🍵 Adding honey");
    }
}

/**
 * Concrete class - Hot Chocolate
 */
class HotChocolate extends CaffeineBeverage {

    @Override
    protected void brew() {
        System.out.println("🍫 Mixing chocolate powder");
    }

    @Override
    protected void addCondiments() {
        System.out.println("🍫 Adding whipped cream and marshmallows");
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class BeverageDemo {

    public static void main(String[] args) {
        System.out.println("=== Template Method Pattern Demo - Beverage Preparation ===\n");

        // Example 1: Making coffee
        System.out.println("--- Example 1: Making Coffee ---\n");
        CaffeineBeverage coffee = new Coffee();
        coffee.prepareRecipe();

        // Example 2: Making tea
        System.out.println("\n--- Example 2: Making Tea ---\n");
        CaffeineBeverage tea = new Tea();
        tea.prepareRecipe();

        // Example 3: Making black coffee (using hook)
        System.out.println("\n--- Example 3: Making Black Coffee (No Condiments) ---\n");
        CaffeineBeverage blackCoffee = new BlackCoffee();
        blackCoffee.prepareRecipe();

        // Example 4: Making green tea
        System.out.println("\n--- Example 4: Making Green Tea ---\n");
        CaffeineBeverage greenTea = new GreenTea();
        greenTea.prepareRecipe();

        // Example 5: Making hot chocolate
        System.out.println("\n--- Example 5: Making Hot Chocolate ---\n");
        CaffeineBeverage hotChocolate = new HotChocolate();
        hotChocolate.prepareRecipe();

        // Example 6: Preparing multiple beverages
        System.out.println("\n--- Example 6: Café Morning Rush ---\n");

        CaffeineBeverage[] orders = {
                new Coffee(),
                new Tea(),
                new BlackCoffee(),
                new GreenTea(),
                new HotChocolate()
        };

        String[] orderNames = { "Coffee", "Tea", "Black Coffee", "Green Tea", "Hot Chocolate" };

        for (int i = 0; i < orders.length; i++) {
            System.out.println("📋 Order " + (i + 1) + ": " + orderNames[i]);
            orders[i].prepareRecipe();
            System.out.println("✅ Order ready!\n");
        }

        System.out.println("✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Template Method pattern defines the algorithm skeleton");
        System.out.println("   (boil water → brew → pour → add condiments) in the base class.");
        System.out.println("   Subclasses implement specific steps (brew, addCondiments) without");
        System.out.println("   changing the overall structure. The hook (customerWantsCondiments)");
        System.out.println("   provides optional customization!");
    }
}
