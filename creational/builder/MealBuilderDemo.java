package creational.builder;

import java.util.ArrayList;
import java.util.List;

/**
 * Builder Pattern - Meal Builder Example
 * 
 * Demonstrates building complex meals with multiple items
 */

// ============================================================================
// ITEM INTERFACE
// ============================================================================

interface Item {
    String name();

    String packing();

    double price();
}

// ============================================================================
// ABSTRACT CLASSES
// ============================================================================

abstract class Burger implements Item {
    @Override
    public String packing() {
        return "Wrapper";
    }
}

abstract class ColdDrink implements Item {
    @Override
    public String packing() {
        return "Bottle";
    }
}

abstract class Side implements Item {
    @Override
    public String packing() {
        return "Box";
    }
}

// ============================================================================
// CONCRETE ITEMS
// ============================================================================

// Burgers
class VegBurger extends Burger {
    @Override
    public String name() {
        return "Veg Burger";
    }

    @Override
    public double price() {
        return 5.99;
    }
}

class ChickenBurger extends Burger {
    @Override
    public String name() {
        return "Chicken Burger";
    }

    @Override
    public double price() {
        return 7.99;
    }
}

class BeefBurger extends Burger {
    @Override
    public String name() {
        return "Beef Burger";
    }

    @Override
    public double price() {
        return 8.99;
    }
}

// Drinks
class Coke extends ColdDrink {
    @Override
    public String name() {
        return "Coca-Cola";
    }

    @Override
    public double price() {
        return 1.99;
    }
}

class Sprite extends ColdDrink {
    @Override
    public String name() {
        return "Sprite";
    }

    @Override
    public double price() {
        return 1.99;
    }
}

class Water extends ColdDrink {
    @Override
    public String name() {
        return "Bottled Water";
    }

    @Override
    public double price() {
        return 0.99;
    }
}

// Sides
class Fries extends Side {
    @Override
    public String name() {
        return "French Fries";
    }

    @Override
    public double price() {
        return 2.99;
    }
}

class OnionRings extends Side {
    @Override
    public String name() {
        return "Onion Rings";
    }

    @Override
    public double price() {
        return 3.49;
    }
}

// ============================================================================
// PRODUCT - MEAL
// ============================================================================

class Meal {
    private List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        items.add(item);
    }

    public double getCost() {
        return items.stream().mapToDouble(Item::price).sum();
    }

    public void showItems() {
        System.out.println("📋 Meal Contents:");
        for (Item item : items) {
            System.out.println("   • " + item.name());
            System.out.println("     Packing: " + item.packing());
            System.out.println("     Price: $" + String.format("%.2f", item.price()));
        }
        System.out.println("   " + "-".repeat(40));
        System.out.println("   Total Cost: $" + String.format("%.2f", getCost()));
    }
}

// ============================================================================
// BUILDER
// ============================================================================

class MealBuilder {

    public Meal prepareVegMeal() {
        Meal meal = new Meal();
        meal.addItem(new VegBurger());
        meal.addItem(new Fries());
        meal.addItem(new Sprite());
        return meal;
    }

    public Meal prepareChickenMeal() {
        Meal meal = new Meal();
        meal.addItem(new ChickenBurger());
        meal.addItem(new Fries());
        meal.addItem(new Coke());
        return meal;
    }

    public Meal prepareBeefMeal() {
        Meal meal = new Meal();
        meal.addItem(new BeefBurger());
        meal.addItem(new OnionRings());
        meal.addItem(new Coke());
        return meal;
    }

    public Meal prepareHealthyMeal() {
        Meal meal = new Meal();
        meal.addItem(new VegBurger());
        meal.addItem(new Water());
        return meal;
    }

    public Meal prepareKidsMeal() {
        Meal meal = new Meal();
        meal.addItem(new ChickenBurger());
        meal.addItem(new Fries());
        meal.addItem(new Sprite());
        return meal;
    }

    public Meal prepareCustomMeal(Item... items) {
        Meal meal = new Meal();
        for (Item item : items) {
            meal.addItem(item);
        }
        return meal;
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class MealBuilderDemo {

    public static void main(String[] args) {
        System.out.println("=== Builder Pattern Demo - Meal Builder ===\n");
        System.out.println("🍔 Welcome to FastFood Restaurant!\n");

        MealBuilder mealBuilder = new MealBuilder();

        // Example 1: Veg Meal
        System.out.println("--- Order 1: Vegetarian Meal ---");
        Meal vegMeal = mealBuilder.prepareVegMeal();
        vegMeal.showItems();

        // Example 2: Chicken Meal
        System.out.println("\n--- Order 2: Chicken Meal ---");
        Meal chickenMeal = mealBuilder.prepareChickenMeal();
        chickenMeal.showItems();

        // Example 3: Beef Meal
        System.out.println("\n--- Order 3: Beef Meal ---");
        Meal beefMeal = mealBuilder.prepareBeefMeal();
        beefMeal.showItems();

        // Example 4: Healthy Meal
        System.out.println("\n--- Order 4: Healthy Meal ---");
        Meal healthyMeal = mealBuilder.prepareHealthyMeal();
        healthyMeal.showItems();

        // Example 5: Kids Meal
        System.out.println("\n--- Order 5: Kids Meal ---");
        Meal kidsMeal = mealBuilder.prepareKidsMeal();
        kidsMeal.showItems();

        // Example 6: Custom Meal
        System.out.println("\n--- Order 6: Custom Meal ---");
        Meal customMeal = mealBuilder.prepareCustomMeal(
                new BeefBurger(),
                new ChickenBurger(),
                new Fries(),
                new OnionRings(),
                new Coke(),
                new Water());
        customMeal.showItems();

        // Example 7: Compare meals
        System.out.println("\n--- Meal Comparison ---");
        System.out.println("Veg Meal:     $" + String.format("%.2f", vegMeal.getCost()));
        System.out.println("Chicken Meal: $" + String.format("%.2f", chickenMeal.getCost()));
        System.out.println("Beef Meal:    $" + String.format("%.2f", beefMeal.getCost()));
        System.out.println("Healthy Meal: $" + String.format("%.2f", healthyMeal.getCost()));
        System.out.println("Kids Meal:    $" + String.format("%.2f", kidsMeal.getCost()));
        System.out.println("Custom Meal:  $" + String.format("%.2f", customMeal.getCost()));

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Builder pattern with a Director (MealBuilder) provides");
        System.out.println("   predefined configurations while still allowing custom builds.");
        System.out.println("   This is useful for common combinations with flexibility.");
    }
}
