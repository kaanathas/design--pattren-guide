package creational.singleton;

/**
 * Demonstration of Singleton Pattern
 * Shows both Bill Pugh and Enum implementations
 */
public class SingletonDemo {

    public static void main(String[] args) {
        System.out.println("=== Singleton Pattern Demo ===\n");

        // Demo 1: Bill Pugh Singleton (DatabaseConnection)
        demonstrateDatabaseConnection();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Demo 2: Enum Singleton (ConfigurationManager)
        demonstrateConfigurationManager();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Demo 3: Thread Safety Test
        demonstrateThreadSafety();
    }

    /**
     * Demonstrates DatabaseConnection singleton
     */
    private static void demonstrateDatabaseConnection() {
        System.out.println("--- Database Connection Singleton ---\n");

        // First call - creates the instance
        System.out.println("Getting first instance...");
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        db1.connect();
        db1.executeQuery("SELECT * FROM users");

        System.out.println();

        // Second call - returns the same instance (no initialization message)
        System.out.println("Getting second instance...");
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        db2.executeQuery("INSERT INTO users VALUES (1, 'John')");

        System.out.println();

        // Verify both references point to the same object
        System.out.println("Are both instances the same? " + (db1 == db2));
        System.out.println("db1 hashCode: " + db1.hashCode());
        System.out.println("db2 hashCode: " + db2.hashCode());
    }

    /**
     * Demonstrates ConfigurationManager enum singleton
     */
    private static void demonstrateConfigurationManager() {
        System.out.println("--- Configuration Manager Singleton ---\n");

        // Get the singleton instance
        ConfigurationManager config = ConfigurationManager.INSTANCE;

        // Display all default configurations
        config.printAllConfigs();

        System.out.println();

        // Modify a configuration
        System.out.println("Updating database host...");
        config.setConfig("db.host", "production-server.com");

        // Get another reference
        ConfigurationManager config2 = ConfigurationManager.INSTANCE;

        // Verify the change is reflected (same instance)
        System.out.println("db.host from second reference: " +
                config2.getConfig("db.host"));

        System.out.println("\nAre both instances the same? " + (config == config2));
    }

    /**
     * Demonstrates thread safety of singleton
     */
    private static void demonstrateThreadSafety() {
        System.out.println("--- Thread Safety Test ---\n");

        System.out.println("Creating 5 threads to access DatabaseConnection...");

        // Create multiple threads trying to get the instance
        for (int i = 1; i <= 5; i++) {
            final int threadNum = i;
            new Thread(() -> {
                DatabaseConnection db = DatabaseConnection.getInstance();
                System.out.println("Thread " + threadNum + " got instance: " +
                        db.hashCode());
            }).start();
        }

        // Wait a bit for threads to complete
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nAll threads received the same instance!");
        System.out.println("(Notice: 'Initializing Database Connection...' appears only once)");
    }
}
