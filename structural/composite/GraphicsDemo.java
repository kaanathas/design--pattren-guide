package structural.composite;

/**
 * Composite Pattern - Graphics Editor Example
 * 
 * Demonstrates graphics system with shapes and groups
 */

import java.util.ArrayList;
import java.util.List;

// ============================================================================
// COMPONENT INTERFACE
// ============================================================================

/**
 * Component - Common interface for shapes and groups
 */
interface Graphic {
    void draw();

    void move(int x, int y);

    void resize(double scale);

    int getArea();
}

// ============================================================================
// LEAF CLASSES
// ============================================================================

/**
 * Leaf - Circle
 */
class Circle implements Graphic {
    private int x, y;
    private int radius;

    public Circle(int x, int y, int radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("   ⭕ Circle at (" + x + "," + y + ") with radius " + radius);
    }

    @Override
    public void move(int deltaX, int deltaY) {
        x += deltaX;
        y += deltaY;
        System.out.println("   ⭕ Circle moved to (" + x + "," + y + ")");
    }

    @Override
    public void resize(double scale) {
        radius = (int) (radius * scale);
        System.out.println("   ⭕ Circle resized to radius " + radius);
    }

    @Override
    public int getArea() {
        return (int) (Math.PI * radius * radius);
    }
}

/**
 * Leaf - Rectangle
 */
class Rectangle implements Graphic {
    private int x, y;
    private int width, height;

    public Rectangle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("   ▭ Rectangle at (" + x + "," + y + ") " +
                width + "x" + height);
    }

    @Override
    public void move(int deltaX, int deltaY) {
        x += deltaX;
        y += deltaY;
        System.out.println("   ▭ Rectangle moved to (" + x + "," + y + ")");
    }

    @Override
    public void resize(double scale) {
        width = (int) (width * scale);
        height = (int) (height * scale);
        System.out.println("   ▭ Rectangle resized to " + width + "x" + height);
    }

    @Override
    public int getArea() {
        return width * height;
    }
}

/**
 * Leaf - Triangle
 */
class Triangle implements Graphic {
    private int x, y;
    private int base, height;

    public Triangle(int x, int y, int base, int height) {
        this.x = x;
        this.y = y;
        this.base = base;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("   △ Triangle at (" + x + "," + y + ") " +
                "base=" + base + " height=" + height);
    }

    @Override
    public void move(int deltaX, int deltaY) {
        x += deltaX;
        y += deltaY;
        System.out.println("   △ Triangle moved to (" + x + "," + y + ")");
    }

    @Override
    public void resize(double scale) {
        base = (int) (base * scale);
        height = (int) (height * scale);
        System.out.println("   △ Triangle resized to base=" + base + " height=" + height);
    }

    @Override
    public int getArea() {
        return (base * height) / 2;
    }
}

// ============================================================================
// COMPOSITE
// ============================================================================

/**
 * Composite - Group of graphics
 */
class GraphicGroup implements Graphic {
    private String name;
    private List<Graphic> graphics;

    public GraphicGroup(String name) {
        this.name = name;
        this.graphics = new ArrayList<>();
    }

    public void add(Graphic graphic) {
        graphics.add(graphic);
    }

    public void remove(Graphic graphic) {
        graphics.remove(graphic);
    }

    @Override
    public void draw() {
        System.out.println("📦 Group: " + name);
        for (Graphic graphic : graphics) {
            graphic.draw();
        }
    }

    @Override
    public void move(int deltaX, int deltaY) {
        System.out.println("📦 Moving group: " + name);
        for (Graphic graphic : graphics) {
            graphic.move(deltaX, deltaY);
        }
    }

    @Override
    public void resize(double scale) {
        System.out.println("📦 Resizing group: " + name);
        for (Graphic graphic : graphics) {
            graphic.resize(scale);
        }
    }

    @Override
    public int getArea() {
        int totalArea = 0;
        for (Graphic graphic : graphics) {
            totalArea += graphic.getArea();
        }
        return totalArea;
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class GraphicsDemo {

    public static void main(String[] args) {
        System.out.println("=== Composite Pattern Demo - Graphics Editor ===\n");

        // Create individual shapes
        Circle circle1 = new Circle(10, 10, 5);
        Circle circle2 = new Circle(30, 30, 8);
        Rectangle rect1 = new Rectangle(50, 50, 20, 10);
        Rectangle rect2 = new Rectangle(100, 100, 15, 15);
        Triangle tri1 = new Triangle(150, 150, 12, 8);

        // Create groups
        GraphicGroup circleGroup = new GraphicGroup("Circles");
        circleGroup.add(circle1);
        circleGroup.add(circle2);

        GraphicGroup rectangleGroup = new GraphicGroup("Rectangles");
        rectangleGroup.add(rect1);
        rectangleGroup.add(rect2);

        GraphicGroup allShapes = new GraphicGroup("All Shapes");
        allShapes.add(circleGroup);
        allShapes.add(rectangleGroup);
        allShapes.add(tri1);

        // Example 1: Draw all shapes
        System.out.println("--- Example 1: Draw All Shapes ---\n");
        allShapes.draw();

        // Example 2: Calculate total area
        System.out.println("\n--- Example 2: Calculate Areas ---\n");
        System.out.println("📊 Area Analysis:");
        System.out.println("   Circle Group: " + circleGroup.getArea() + " sq units");
        System.out.println("   Rectangle Group: " + rectangleGroup.getArea() + " sq units");
        System.out.println("   Total Area: " + allShapes.getArea() + " sq units");

        // Example 3: Move a group
        System.out.println("\n--- Example 3: Move Circle Group ---\n");
        circleGroup.move(10, 10);

        System.out.println("\n📍 Updated positions:");
        circleGroup.draw();

        // Example 4: Resize a group
        System.out.println("\n--- Example 4: Resize Rectangle Group ---\n");
        rectangleGroup.resize(1.5);

        System.out.println("\n📏 Updated sizes:");
        rectangleGroup.draw();

        // Example 5: Create complex scene
        System.out.println("\n--- Example 5: Complex Scene ---\n");

        GraphicGroup house = new GraphicGroup("House");
        house.add(new Rectangle(0, 0, 100, 80)); // Base
        house.add(new Triangle(0, 80, 100, 40)); // Roof
        house.add(new Rectangle(40, 20, 20, 30)); // Door
        house.add(new Circle(20, 60, 5)); // Window 1
        house.add(new Circle(80, 60, 5)); // Window 2

        GraphicGroup tree = new GraphicGroup("Tree");
        tree.add(new Rectangle(150, 0, 10, 40)); // Trunk
        tree.add(new Circle(155, 50, 20)); // Leaves

        GraphicGroup scene = new GraphicGroup("Complete Scene");
        scene.add(house);
        scene.add(tree);

        System.out.println("🎨 Drawing complete scene:\n");
        scene.draw();

        System.out.println("\n📊 Scene statistics:");
        System.out.println("   Total area: " + scene.getArea() + " sq units");

        // Example 6: Transform entire scene
        System.out.println("\n--- Example 6: Transform Scene ---\n");
        System.out.println("🔄 Moving entire scene by (50, 50):\n");
        scene.move(50, 50);

        System.out.println("\n🔍 Resizing entire scene by 0.8:\n");
        scene.resize(0.8);

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Composite pattern allows us to treat individual shapes");
        System.out.println("   and groups of shapes uniformly. We can draw, move, and resize");
        System.out.println("   both individual shapes and complex groups with the same");
        System.out.println("   interface - perfect for graphics editors!");
    }
}
