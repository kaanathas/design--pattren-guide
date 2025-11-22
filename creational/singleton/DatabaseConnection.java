package creational.singleton;

/**
 * Thread-Safe Singleton using Bill Pugh Singleton Design
 * This is the recommended approach for implementing Singleton in Java.
 * 
 * Real-world example: Database Connection Manager
 */
public class DatabaseConnection {
    
    // Private constructor prevents instantiation from other classes
    private DatabaseConnection() {
        // Simulate expensive initialization
        System.out.println("Initializing Database Connection...");
        try {
            Thread.sleep(1000); // Simulate connection setup time
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Database Connection established!");
    }
    
    /**
     * Inner static helper class - loaded only when getInstance() is called
     * This approach is thread-safe without requiring synchronization
     */
    private static class SingletonHelper {
        // The instance is created when the class is loaded
        private static final DatabaseConnection INSTANCE = new DatabaseConnection();
    }
    
    /**
     * Global access point to get the singleton instance
     * @return the single instance of DatabaseConnection
     */
    public static DatabaseConnection getInstance() {
        return SingletonHelper.INSTANCE;
    }
    
    /**
     * Example business method
     */
    public void executeQuery(String query) {
        System.out.println("Executing query: " + query);
    }
    
    /**
     * Example business method
     */
    public void connect() {
        System.out.println("Connected to database");
    }
    
    /**
     * Example business method
     */
    public void disconnect() {
        System.out.println("Disconnected from database");
    }
    
    /**
     * Prevent cloning of singleton instance
     */
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Singleton instance cannot be cloned");
    }
}
