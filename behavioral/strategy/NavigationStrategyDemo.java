package behavioral.strategy;

/**
 * Strategy Pattern - Navigation/Route Planning Example
 * 
 * Real-world example: GPS navigation with different route strategies
 */

// ============================================================================
// STRATEGY INTERFACE
// ============================================================================

/**
 * Strategy Interface for route planning
 */
interface RouteStrategy {
    void buildRoute(String start, String destination);

    String getRouteType();

    int getEstimatedTime();

    double getDistance();
}

// ============================================================================
// CONCRETE STRATEGIES
// ============================================================================

/**
 * Fastest Route Strategy
 */
class FastestRouteStrategy implements RouteStrategy {
    private int estimatedTime;
    private double distance;

    @Override
    public void buildRoute(String start, String destination) {
        System.out.println("🚗 Building FASTEST route...");
        System.out.println("   From: " + start);
        System.out.println("   To: " + destination);
        System.out.println("   Route: Highway → Express Lane → Main Street");

        // Simulated calculations
        this.distance = 45.5;
        this.estimatedTime = 25;

        System.out.println("   Distance: " + distance + " km");
        System.out.println("   Estimated time: " + estimatedTime + " minutes");
        System.out.println("   Traffic: Moderate");
        System.out.println("   Tolls: $5.00");
    }

    @Override
    public String getRouteType() {
        return "Fastest Route";
    }

    @Override
    public int getEstimatedTime() {
        return estimatedTime;
    }

    @Override
    public double getDistance() {
        return distance;
    }
}

/**
 * Shortest Route Strategy
 */
class ShortestRouteStrategy implements RouteStrategy {
    private int estimatedTime;
    private double distance;

    @Override
    public void buildRoute(String start, String destination) {
        System.out.println("📏 Building SHORTEST route...");
        System.out.println("   From: " + start);
        System.out.println("   To: " + destination);
        System.out.println("   Route: Direct path → City roads → Local streets");

        this.distance = 38.2;
        this.estimatedTime = 35;

        System.out.println("   Distance: " + distance + " km");
        System.out.println("   Estimated time: " + estimatedTime + " minutes");
        System.out.println("   Traffic: Light");
        System.out.println("   Tolls: $0.00");
    }

    @Override
    public String getRouteType() {
        return "Shortest Route";
    }

    @Override
    public int getEstimatedTime() {
        return estimatedTime;
    }

    @Override
    public double getDistance() {
        return distance;
    }
}

/**
 * Scenic Route Strategy
 */
class ScenicRouteStrategy implements RouteStrategy {
    private int estimatedTime;
    private double distance;

    @Override
    public void buildRoute(String start, String destination) {
        System.out.println("🌄 Building SCENIC route...");
        System.out.println("   From: " + start);
        System.out.println("   To: " + destination);
        System.out.println("   Route: Coastal road → Mountain view → Park avenue");

        this.distance = 52.8;
        this.estimatedTime = 50;

        System.out.println("   Distance: " + distance + " km");
        System.out.println("   Estimated time: " + estimatedTime + " minutes");
        System.out.println("   Scenic points: 5 viewpoints");
        System.out.println("   Tolls: $2.00");
    }

    @Override
    public String getRouteType() {
        return "Scenic Route";
    }

    @Override
    public int getEstimatedTime() {
        return estimatedTime;
    }

    @Override
    public double getDistance() {
        return distance;
    }
}

/**
 * Eco-Friendly Route Strategy
 */
class EcoFriendlyRouteStrategy implements RouteStrategy {
    private int estimatedTime;
    private double distance;

    @Override
    public void buildRoute(String start, String destination) {
        System.out.println("🌱 Building ECO-FRIENDLY route...");
        System.out.println("   From: " + start);
        System.out.println("   To: " + destination);
        System.out.println("   Route: Bike lanes → Green corridors → Low emission zones");

        this.distance = 40.0;
        this.estimatedTime = 40;

        System.out.println("   Distance: " + distance + " km");
        System.out.println("   Estimated time: " + estimatedTime + " minutes");
        System.out.println("   CO2 saved: 2.5 kg");
        System.out.println("   Fuel efficiency: +15%");
    }

    @Override
    public String getRouteType() {
        return "Eco-Friendly Route";
    }

    @Override
    public int getEstimatedTime() {
        return estimatedTime;
    }

    @Override
    public double getDistance() {
        return distance;
    }
}

// ============================================================================
// CONTEXT
// ============================================================================

/**
 * Context - GPS Navigator that uses a route strategy
 */
class GPSNavigator {
    private RouteStrategy routeStrategy;

    public void setRouteStrategy(RouteStrategy strategy) {
        this.routeStrategy = strategy;
        System.out.println("\n🗺️  Navigation mode: " + strategy.getRouteType());
    }

    public void navigate(String start, String destination) {
        if (routeStrategy == null) {
            System.out.println("❌ Please select a navigation mode!");
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        routeStrategy.buildRoute(start, destination);
        System.out.println("   ✓ Route calculated successfully!");
        System.out.println("=".repeat(60));
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing different navigation strategies
 */
public class NavigationStrategyDemo {

    public static void main(String[] args) {
        System.out.println("=== Strategy Pattern Demo - GPS Navigation ===\n");

        GPSNavigator navigator = new GPSNavigator();
        String start = "Downtown Office";
        String destination = "Beach Resort";

        // Example 1: Fastest Route
        System.out.println("--- Example 1: Fastest Route (Time Priority) ---");
        navigator.setRouteStrategy(new FastestRouteStrategy());
        navigator.navigate(start, destination);

        // Example 2: Shortest Route
        System.out.println("\n--- Example 2: Shortest Route (Distance Priority) ---");
        navigator.setRouteStrategy(new ShortestRouteStrategy());
        navigator.navigate(start, destination);

        // Example 3: Scenic Route
        System.out.println("\n--- Example 3: Scenic Route (Leisure Trip) ---");
        navigator.setRouteStrategy(new ScenicRouteStrategy());
        navigator.navigate(start, destination);

        // Example 4: Eco-Friendly Route
        System.out.println("\n--- Example 4: Eco-Friendly Route (Green Travel) ---");
        navigator.setRouteStrategy(new EcoFriendlyRouteStrategy());
        navigator.navigate(start, destination);

        // Example 5: User preference simulation
        System.out.println("\n--- Example 5: User Preference Based Selection ---");
        simulateUserPreference(navigator, start, destination);

        System.out.println("\n✅ Demo completed!");
    }

    private static void simulateUserPreference(GPSNavigator navigator, String start, String destination) {
        System.out.println("\n👤 User preferences:");
        System.out.println("   Priority: Time");
        System.out.println("   Budget: Limited (avoid tolls)");
        System.out.println("   Mood: Relaxed");

        // Based on preferences, choose strategy
        System.out.println("\n🤖 AI Recommendation: Shortest Route");
        System.out.println("   Reason: No tolls, reasonable time, good balance");

        navigator.setRouteStrategy(new ShortestRouteStrategy());
        navigator.navigate(start, destination);
    }
}
