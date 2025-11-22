package behavioral.iterator;

/**
 * Iterator Pattern - Menu System Example
 * 
 * Demonstrates composite iterator for hierarchical menu structure
 * with different traversal strategies (DFS, BFS).
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// ============================================================================
// MENU COMPONENT
// ============================================================================

/**
 * Menu Component interface
 */
interface MenuComponent {
    String getName();

    String getDescription();

    double getPrice();

    boolean isVegetarian();

    void print();

    MenuIterator createIterator();
}

/**
 * Menu Item (Leaf)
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
    public void print() {
        System.out.print("   " + getName());
        if (isVegetarian()) {
            System.out.print(" (V)");
        }
        System.out.println(" -- $" + String.format("%.2f", getPrice()));
        System.out.println("      " + getDescription());
    }

    @Override
    public MenuIterator createIterator() {
        return new NullIterator();
    }
}

/**
 * Menu (Composite)
 */
class Menu implements MenuComponent {
    private String name;
    private String description;
    private List<MenuComponent> components;

    public Menu(String name, String description) {
        this.name = name;
        this.description = description;
        this.components = new ArrayList<>();
    }

    public void add(MenuComponent component) {
        components.add(component);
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
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean isVegetarian() {
        // Check if all items are vegetarian
        MenuIterator iterator = createIterator();
        while (iterator.hasNext()) {
            MenuComponent component = iterator.next();
            if (!component.isVegetarian()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void print() {
        System.out.println("\n" + getName() + " - " + getDescription());
        System.out.println("─".repeat(50));

        MenuIterator iterator = createIterator();
        while (iterator.hasNext()) {
            MenuComponent component = iterator.next();
            component.print();
        }
    }

    @Override
    public MenuIterator createIterator() {
        return new CompositeIterator(components.iterator());
    }

    public List<MenuComponent> getComponents() {
        return components;
    }
}

// ============================================================================
// ITERATOR INTERFACE
// ============================================================================

/**
 * Menu Iterator interface
 */
interface MenuIterator {
    boolean hasNext();

    MenuComponent next();
}

// ============================================================================
// CONCRETE ITERATORS
// ============================================================================

/**
 * Null Iterator (for leaf nodes)
 */
class NullIterator implements MenuIterator {
    @Override
    public boolean hasNext() {
        return false;
    }

    @Override
    public MenuComponent next() {
        return null;
    }
}

/**
 * Composite Iterator (DFS traversal)
 */
class CompositeIterator implements MenuIterator {
    private java.util.Stack<java.util.Iterator<MenuComponent>> stack;

    public CompositeIterator(java.util.Iterator<MenuComponent> iterator) {
        stack = new java.util.Stack<>();
        stack.push(iterator);
    }

    @Override
    public boolean hasNext() {
        if (stack.isEmpty()) {
            return false;
        }

        java.util.Iterator<MenuComponent> iterator = stack.peek();
        if (!iterator.hasNext()) {
            stack.pop();
            return hasNext();
        }

        return true;
    }

    @Override
    public MenuComponent next() {
        if (hasNext()) {
            java.util.Iterator<MenuComponent> iterator = stack.peek();
            MenuComponent component = iterator.next();

            if (component instanceof Menu) {
                stack.push(((Menu) component).getComponents().iterator());
            }

            return component;
        }

        return null;
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class MenuIteratorDemo {

    public static void main(String[] args) {
        System.out.println("=== Iterator Pattern Demo - Restaurant Menu System ===\n");

        // Create main menu
        Menu allMenus = new Menu("ALL MENUS", "All available menus");

        // Create breakfast menu
        Menu breakfastMenu = new Menu("BREAKFAST MENU", "Served until 11:00 AM");
        breakfastMenu.add(new MenuItem("Pancakes", "Fluffy pancakes with maple syrup", 8.99, true));
        breakfastMenu.add(new MenuItem("Eggs Benedict", "Poached eggs with hollandaise", 12.99, false));
        breakfastMenu.add(new MenuItem("Oatmeal", "Healthy oatmeal with fruits", 6.99, true));

        // Create lunch menu
        Menu lunchMenu = new Menu("LUNCH MENU", "Served 11:00 AM - 3:00 PM");

        // Lunch sandwiches submenu
        Menu sandwiches = new Menu("Sandwiches", "All served with fries");
        sandwiches.add(new MenuItem("Club Sandwich", "Triple-decker with turkey", 11.99, false));
        sandwiches.add(new MenuItem("Veggie Wrap", "Grilled vegetables", 9.99, true));

        // Lunch salads submenu
        Menu salads = new Menu("Salads", "Fresh and healthy");
        salads.add(new MenuItem("Caesar Salad", "Romaine with parmesan", 10.99, true));
        salads.add(new MenuItem("Greek Salad", "Feta and olives", 11.99, true));

        lunchMenu.add(sandwiches);
        lunchMenu.add(salads);

        // Create dinner menu
        Menu dinnerMenu = new Menu("DINNER MENU", "Served 5:00 PM - 10:00 PM");
        dinnerMenu.add(new MenuItem("Grilled Salmon", "Atlantic salmon with vegetables", 24.99, false));
        dinnerMenu.add(new MenuItem("Ribeye Steak", "12oz premium cut", 32.99, false));
        dinnerMenu.add(new MenuItem("Pasta Primavera", "Fresh vegetables in cream sauce", 18.99, true));

        // Add all menus
        allMenus.add(breakfastMenu);
        allMenus.add(lunchMenu);
        allMenus.add(dinnerMenu);

        // Example 1: Print all menus
        System.out.println("--- Example 1: Complete Menu ---");
        allMenus.print();

        // Example 2: Count all items
        System.out.println("\n--- Example 2: Count Menu Items ---\n");
        MenuIterator iterator = allMenus.createIterator();
        int itemCount = 0;
        int menuCount = 0;

        while (iterator.hasNext()) {
            MenuComponent component = iterator.next();
            if (component instanceof MenuItem) {
                itemCount++;
            } else if (component instanceof Menu) {
                menuCount++;
            }
        }

        System.out.println("📊 Total menus: " + menuCount);
        System.out.println("📊 Total items: " + itemCount);

        // Example 3: Find vegetarian items
        System.out.println("\n--- Example 3: Vegetarian Options ---\n");
        iterator = allMenus.createIterator();
        int vegCount = 0;

        while (iterator.hasNext()) {
            MenuComponent component = iterator.next();
            if (component instanceof MenuItem && component.isVegetarian()) {
                System.out.println("🌱 " + component.getName() + " - $" +
                        String.format("%.2f", component.getPrice()));
                vegCount++;
            }
        }

        System.out.println("\n📊 Total vegetarian items: " + vegCount);

        // Example 4: Calculate average price
        System.out.println("\n--- Example 4: Price Analysis ---\n");
        iterator = allMenus.createIterator();
        double totalPrice = 0;
        int priceCount = 0;

        while (iterator.hasNext()) {
            MenuComponent component = iterator.next();
            if (component instanceof MenuItem) {
                totalPrice += component.getPrice();
                priceCount++;
            }
        }

        double avgPrice = totalPrice / priceCount;
        System.out.println("💰 Average item price: $" + String.format("%.2f", avgPrice));
        System.out.println("💰 Total menu value: $" + String.format("%.2f", totalPrice));

        // Example 5: Search for items
        System.out.println("\n--- Example 5: Search for 'Salad' ---\n");
        iterator = allMenus.createIterator();

        while (iterator.hasNext()) {
            MenuComponent component = iterator.next();
            if (component instanceof MenuItem &&
                    component.getName().toLowerCase().contains("salad")) {
                System.out.println("🔍 Found: " + component.getName() +
                        " - " + component.getDescription());
            }
        }

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Iterator pattern with Composite allows us to traverse");
        System.out.println("   a hierarchical menu structure uniformly. The iterator handles");
        System.out.println("   both individual items and nested menus, providing a simple");
        System.out.println("   way to access all items regardless of structure!");
    }
}
