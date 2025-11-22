package creational.singleton;

import java.util.HashMap;
import java.util.Map;

/**
 * Enum Singleton - The most robust way to implement Singleton
 * Automatically handles serialization and prevents reflection attacks
 * 
 * Real-world example: Application Configuration Manager
 */
public enum ConfigurationManager {
    INSTANCE; // This is the singleton instance

    private Map<String, String> configurations;

    // Constructor is called only once when enum is initialized
    ConfigurationManager() {
        configurations = new HashMap<>();
        loadDefaultConfigurations();
    }

    /**
     * Load default application configurations
     */
    private void loadDefaultConfigurations() {
        configurations.put("app.name", "Design Pattern Demo");
        configurations.put("app.version", "1.0.0");
        configurations.put("db.host", "localhost");
        configurations.put("db.port", "5432");
        configurations.put("db.name", "myapp_db");
        configurations.put("max.connections", "100");
        configurations.put("timeout", "30");
    }

    /**
     * Get a configuration value by key
     * 
     * @param key the configuration key
     * @return the configuration value, or null if not found
     */
    public String getConfig(String key) {
        return configurations.get(key);
    }

    /**
     * Set a configuration value
     * 
     * @param key   the configuration key
     * @param value the configuration value
     */
    public void setConfig(String key, String value) {
        configurations.put(key, value);
    }

    /**
     * Get all configurations
     * 
     * @return map of all configurations
     */
    public Map<String, String> getAllConfigs() {
        return new HashMap<>(configurations); // Return a copy
    }

    /**
     * Print all configurations
     */
    public void printAllConfigs() {
        System.out.println("=== Application Configurations ===");
        configurations.forEach((key, value) -> System.out.println(key + " = " + value));
        System.out.println("==================================");
    }
}
