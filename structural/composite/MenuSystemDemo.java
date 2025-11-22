package structural.composite;

/**
 * Composite Pattern - Menu System Example
 * 
 * Demonstrates restaurant menu with categories and items
 */

import java.util.ArrayList;
import java.util.List;

// ============================================================================
// COMPONENT INTERFACE
// ============================================================================

/**
 * Component - Common interface for menu items and categories
 */
interface MenuComponent {
    String getName();

    String getDescription();

    double getPrice();

    void display(String indent);

    boolean isVegetarian();
}

// ============================================================================
// LEAF
// ============================================================================

/**
 * Leaf - Individual menu item
 */
class MenuItem implements MenuComponent {
    private String name;
    private String description;
    private double price;
    private boolean vegetarian;

    public MenuItem(String name, String description, double price, boolean vegetarian) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.vegetarian = vegetarian;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public boolean isVegetarian() {
        return vegetarian;
    }

    @Override
    public void display(String indent) {
        String vegIcon = vegetarian ? "🌱" : "🍖";
        System.out.println(indent + vegIcon + " " + name + " - $" +
                String.format("%.2f", price));
        System.out.println(indent + "   " + description);
    }
}

// ============================================================================
// COMPOSITE
// ============================================================================

/**
 * Composite - Menu category (can contain items and sub-categories)
 */
class MenuCategory implements MenuComponent {
    private String name;
    private String description;
    private List<MenuComponent> items;

    public MenuCategory(String name, String description) {
        this.name = name;
        this.description = description;
        this.items = new ArrayList<>();
    }

    public void add(MenuComponent component) {
        items.add(component);
    }

    public void remove(MenuComponent component) {
        items.remove(component);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (MenuComponent item : items) {
            total += item.getPrice();
        }
        return total;
    }

    @Override
    public boolean isVegetarian() {
        for (MenuComponent item : items) {
            if (!item.isVegetarian()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "📋 " + name);
        System.out.println(indent + "   " + description);
        System.out.println(indent + "   " + "─".repeat(40));
        for (MenuComponent item : items) {
            item.display(indent + "   ");
        }
    }

    public int getItemCount() {
        int count = 0;
        for (MenuComponent item : items) {
            if (item instanceof MenuItem) {
                count++;
            } else if (item instanceof MenuCategory) {
                count += ((MenuCategory) item).getItemCount();
            }
        }
        return count;
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class MenuSystemDemo {

    public static void main(String[] args) {
        System.out.println("=== Composite Pattern Demo - Restaurant Menu ===\n");

        // Create main menu
        MenuCategory mainMenu = new MenuCategory("Main Menu", "Welcome to Gourmet Restaurant");

        // Breakfast menu
        MenuCategory breakfast = new MenuCategory("Breakfast", "Served 7AM - 11AM");
        breakfast.add(new MenuItem("Pancakes", "Fluffy pancakes with maple syrup", 8.99, true));
        breakfast.add(new MenuItem("Eggs Benedict", "Poached eggs with hollandaise", 12.99, false));
        breakfast.add(new MenuItem("Fruit Bowl", "Fresh seasonal fruits", 6.99, true));
        breakfast.add(new MenuItem("Bacon & Eggs", "Classic breakfast combo", 9.99, false));

        // Lunch menu
        MenuCategory lunch = new MenuCategory("Lunch", "Served 11AM - 3PM");

        MenuCategory sandwiches = new MenuCategory("Sandwiches", "All served with fries");
        sandwiches.add(new MenuItem("Club Sandwich", "Triple-decker with turkey and bacon", 11.99, false));
        sandwiches.add(new MenuItem("Veggie Wrap", "Grilled vegetables in tortilla", 9.99, true));
        sandwiches.add(new MenuItem("BLT", "Bacon, lettuce, and tomato", 8.99, false));

        MenuCategory salads = new MenuCategory("Salads", "Fresh and healthy options");
        salads.add(new MenuItem("Caesar Salad", "Romaine with parmesan and croutons", 10.99, true));
        salads.add(new MenuItem("Greek Salad", "Feta, olives, and vegetables", 11.99, true));
        salads.add(new MenuItem("Chicken Salad", "Grilled chicken with mixed greens", 13.99, false));

        lunch.add(sandwiches);
        lunch.add(salads);

        // Dinner menu
        MenuCategory dinner = new MenuCategory("Dinner", "Served 5PM - 10PM");

        MenuCategory mains = new MenuCategory("Main Courses", "Chef's specialties");
        mains.add(new MenuItem("Grilled Salmon", "Atlantic salmon with vegetables", 24.99, false));
        mains.add(new MenuItem("Ribeye Steak", "12oz premium cut with potatoes", 32.99, false));
        mains.add(new MenuItem("Pasta Primavera", "Fresh vegetables in cream sauce", 18.99, true));
        mains.add(new MenuItem("Vegetable Curry", "Spicy Indian-style curry", 16.99, true));

        MenuCategory desserts = new MenuCategory("Desserts", "Sweet endings");
        desserts.add(new MenuItem("Chocolate Cake", "Rich chocolate layer cake", 7.99, true));
        desserts.add(new MenuItem("Tiramisu", "Classic Italian dessert", 8.99, true));
        desserts.add(new MenuItem("Ice Cream", "Three scoops of your choice", 5.99, true));

        dinner.add(mains);
        dinner.add(desserts);

        // Beverages
        MenuCategory beverages = new MenuCategory("Beverages", "Hot and cold drinks");
        beverages.add(new MenuItem("Coffee", "Freshly brewed", 2.99, true));
        beverages.add(new MenuItem("Fresh Juice", "Orange or apple", 4.99, true));
        beverages.add(new MenuItem("Soft Drink", "Coke, Sprite, or Fanta", 2.49, true));
        beverages.add(new MenuItem("Wine", "Red or white", 8.99, true));

        // Build complete menu
        mainMenu.add(breakfast);
        mainMenu.add(lunch);
        mainMenu.add(dinner);
        mainMenu.add(beverages);

        // Example 1: Display full menu
        System.out.println("--- Example 1: Complete Menu ---\n");
        mainMenu.display("");

        // Example 2: Display specific category
        System.out.println("\n--- Example 2: Lunch Menu Only ---\n");
        lunch.display("");

        // Example 3: Calculate prices
        System.out.println("\n--- Example 3: Menu Statistics ---\n");
        System.out.println("💰 Price Analysis:");
        System.out.println("   Breakfast total: $" + String.format("%.2f", breakfast.getPrice()));
        System.out.println("   Lunch total: $" + String.format("%.2f", lunch.getPrice()));
        System.out.println("   Dinner total: $" + String.format("%.2f", dinner.getPrice()));
        System.out.println("   Beverages total: $" + String.format("%.2f", beverages.getPrice()));
        System.out.println("   ----------------------------------");
        System.out.println("   All items total: $" + String.format("%.2f", mainMenu.getPrice()));

        // Example 4: Count items
        System.out.println("\n--- Example 4: Item Count ---\n");
        System.out.println("📊 Menu Items:");
        System.out.println("   Breakfast: " + breakfast.getItemCount() + " items");
        System.out.println("   Lunch: " + lunch.getItemCount() + " items");
        System.out.println("   Dinner: " + dinner.getItemCount() + " items");
        System.out.println("   Beverages: " + beverages.getItemCount() + " items");
        System.out.println("   ----------------------------------");
        System.out.println("   Total: " + mainMenu.getItemCount() + " items");

        // Example 5: Check vegetarian options
        System.out.println("\n--- Example 5: Vegetarian Check ---\n");
        System.out.println("🌱 Vegetarian Analysis:");
        System.out.println("   Breakfast all vegetarian? " + breakfast.isVegetarian());
        System.out.println("   Salads all vegetarian? " + salads.isVegetarian());
        System.out.println("   Desserts all vegetarian? " + desserts.isVegetarian());
        System.out.println("   Beverages all vegetarian? " + beverages.isVegetarian());

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Composite pattern allows us to create a hierarchical");
        System.out.println("   menu structure where categories can contain items and");
        System.out.println("   sub-categories. We can calculate prices, count items, and");
        System.out.println("   check properties uniformly across the entire menu tree!");
    }
}
