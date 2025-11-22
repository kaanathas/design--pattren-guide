package structural.adapter;

/**
 * Adapter Pattern - Database Driver Example
 * 
 * Demonstrates adapting different database APIs to a common interface
 */

import java.util.HashMap;
import java.util.Map;

// ============================================================================
// TARGET INTERFACE
// ============================================================================

/**
 * Target interface - Common database interface
 */
interface Database {
    void connect(String connectionString);

    void executeQuery(String query);

    void disconnect();
}

// ============================================================================
// ADAPTEES
// ============================================================================

/**
 * Adaptee 1 - MySQL Database (has different method names)
 */
class MySQLDatabase {
    private boolean connected = false;

    public void openConnection(String host, String username, String password) {
        System.out.println("🐬 MySQL: Opening connection to " + host);
        System.out.println("   Username: " + username);
        connected = true;
    }

    public void runSQL(String sql) {
        if (connected) {
            System.out.println("🐬 MySQL: Executing SQL: " + sql);
        } else {
            System.out.println("❌ MySQL: Not connected!");
        }
    }

    public void closeConnection() {
        System.out.println("🐬 MySQL: Closing connection");
        connected = false;
    }
}

/**
 * Adaptee 2 - MongoDB (NoSQL with completely different interface)
 */
class MongoDB {
    private boolean isConnected = false;

    public void establish(String uri) {
        System.out.println("🍃 MongoDB: Establishing connection to " + uri);
        isConnected = true;
    }

    public void find(String collection, String filter) {
        if (isConnected) {
            System.out.println("🍃 MongoDB: Finding in collection '" +
                    collection + "' with filter: " + filter);
        } else {
            System.out.println("❌ MongoDB: Not connected!");
        }
    }

    public void terminate() {
        System.out.println("🍃 MongoDB: Terminating connection");
        isConnected = false;
    }
}

/**
 * Adaptee 3 - PostgreSQL
 */
class PostgreSQLDatabase {
    private String connectionInfo;

    public void initConnection(String connString) {
        System.out.println("🐘 PostgreSQL: Initializing connection");
        System.out.println("   Connection string: " + connString);
        this.connectionInfo = connString;
    }

    public void performQuery(String queryString) {
        if (connectionInfo != null) {
            System.out.println("🐘 PostgreSQL: Performing query: " + queryString);
        } else {
            System.out.println("❌ PostgreSQL: Not initialized!");
        }
    }

    public void shutdownConnection() {
        System.out.println("🐘 PostgreSQL: Shutting down connection");
        connectionInfo = null;
    }
}

// ============================================================================
// ADAPTERS
// ============================================================================

/**
 * Adapter 1 - MySQL Adapter
 */
class MySQLAdapter implements Database {
    private MySQLDatabase mysqlDb;
    private Map<String, String> connectionParams;

    public MySQLAdapter() {
        this.mysqlDb = new MySQLDatabase();
        this.connectionParams = new HashMap<>();
    }

    @Override
    public void connect(String connectionString) {
        // Parse connection string: "host=localhost;user=root;pass=secret"
        String[] parts = connectionString.split(";");
        for (String part : parts) {
            String[] kv = part.split("=");
            if (kv.length == 2) {
                connectionParams.put(kv[0], kv[1]);
            }
        }

        mysqlDb.openConnection(
                connectionParams.getOrDefault("host", "localhost"),
                connectionParams.getOrDefault("user", "root"),
                connectionParams.getOrDefault("pass", ""));
    }

    @Override
    public void executeQuery(String query) {
        mysqlDb.runSQL(query);
    }

    @Override
    public void disconnect() {
        mysqlDb.closeConnection();
    }
}

/**
 * Adapter 2 - MongoDB Adapter
 */
class MongoDBAdapter implements Database {
    private MongoDB mongoDB;

    public MongoDBAdapter() {
        this.mongoDB = new MongoDB();
    }

    @Override
    public void connect(String connectionString) {
        mongoDB.establish(connectionString);
    }

    @Override
    public void executeQuery(String query) {
        // Convert SQL-like query to MongoDB format
        // Simplified: just extract collection and filter
        if (query.toLowerCase().contains("select")) {
            String collection = "users"; // Simplified
            String filter = "{}"; // Simplified
            mongoDB.find(collection, filter);
        } else {
            mongoDB.find("default", query);
        }
    }

    @Override
    public void disconnect() {
        mongoDB.terminate();
    }
}

/**
 * Adapter 3 - PostgreSQL Adapter
 */
class PostgreSQLAdapter implements Database {
    private PostgreSQLDatabase postgresDb;

    public PostgreSQLAdapter() {
        this.postgresDb = new PostgreSQLDatabase();
    }

    @Override
    public void connect(String connectionString) {
        postgresDb.initConnection(connectionString);
    }

    @Override
    public void executeQuery(String query) {
        postgresDb.performQuery(query);
    }

    @Override
    public void disconnect() {
        postgresDb.shutdownConnection();
    }
}

// ============================================================================
// CLIENT
// ============================================================================

/**
 * Client - Application using database
 */
class Application {
    private Database database;

    public void setDatabase(Database db) {
        this.database = db;
    }

    public void performDatabaseOperations(String connectionString) {
        System.out.println("\n📊 Starting database operations...");

        database.connect(connectionString);
        database.executeQuery("SELECT * FROM users WHERE active = true");
        database.executeQuery("INSERT INTO logs (message) VALUES ('test')");
        database.disconnect();

        System.out.println("✅ Operations completed\n");
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class DatabaseAdapterDemo {

    public static void main(String[] args) {
        System.out.println("=== Adapter Pattern Demo - Database Drivers ===\n");
        System.out.println("💾 Multi-Database Application\n");

        Application app = new Application();

        // Example 1: MySQL Database
        System.out.println("--- Example 1: Using MySQL ---");
        app.setDatabase(new MySQLAdapter());
        app.performDatabaseOperations("host=localhost;user=admin;pass=secret123");

        // Example 2: MongoDB
        System.out.println("--- Example 2: Using MongoDB ---");
        app.setDatabase(new MongoDBAdapter());
        app.performDatabaseOperations("mongodb://localhost:27017/myapp");

        // Example 3: PostgreSQL
        System.out.println("--- Example 3: Using PostgreSQL ---");
        app.setDatabase(new PostgreSQLAdapter());
        app.performDatabaseOperations("postgresql://localhost:5432/mydb");

        // Example 4: Switching databases at runtime
        System.out.println("--- Example 4: Runtime Database Switching ---");

        Database[] databases = {
                new MySQLAdapter(),
                new MongoDBAdapter(),
                new PostgreSQLAdapter()
        };

        String[] dbNames = { "MySQL", "MongoDB", "PostgreSQL" };
        String[] connections = {
                "host=prod-server;user=app;pass=prod123",
                "mongodb://prod-cluster:27017/production",
                "postgresql://prod-db:5432/app"
        };

        for (int i = 0; i < databases.length; i++) {
            System.out.println("\n🔄 Switching to " + dbNames[i] + "...");
            app.setDatabase(databases[i]);

            databases[i].connect(connections[i]);
            databases[i].executeQuery("SELECT COUNT(*) FROM users");
            databases[i].disconnect();
        }

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Adapter pattern allows our application to work with");
        System.out.println("   different database systems (MySQL, MongoDB, PostgreSQL)");
        System.out.println("   through a common Database interface. We can switch databases");
        System.out.println("   without changing the application code!");
    }
}
