package structural.proxy;

/**
 * Proxy Pattern - Caching Proxy Example (Database Queries)
 * 
 * Demonstrates using a Caching Proxy to cache expensive database queries
 * and improve performance.
 */

import java.util.HashMap;
import java.util.Map;

// ============================================================================
// DATA MODEL
// ============================================================================

class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', price=$" +
                String.format("%.2f", price) + "}";
    }
}

// ============================================================================
// SUBJECT INTERFACE
// ============================================================================

/**
 * Subject - Database interface
 */
interface ProductDatabase {
    Product getProductById(int id);

    Product[] searchProducts(String keyword);

    void clearCache();
}

// ============================================================================
// REAL SUBJECT
// ============================================================================

/**
 * RealSubject - Actual database connection
 */
class RealProductDatabase implements ProductDatabase {

    @Override
    public Product getProductById(int id) {
        System.out.println("🔍 Querying database for product ID: " + id);

        // Simulate expensive database query
        simulateDelay(500);

        // Simulate fetching from database
        Product product = new Product(id, "Product-" + id, 10.0 * id);
        System.out.println("   ✅ Retrieved from database: " + product);

        return product;
    }

    @Override
    public Product[] searchProducts(String keyword) {
        System.out.println("🔍 Searching database for: '" + keyword + "'");

        // Simulate expensive search query
        simulateDelay(800);

        // Simulate search results
        Product[] results = {
                new Product(1, keyword + " Item 1", 25.99),
                new Product(2, keyword + " Item 2", 35.99),
                new Product(3, keyword + " Item 3", 45.99)
        };

        System.out.println("   ✅ Found " + results.length + " products");
        return results;
    }

    @Override
    public void clearCache() {
        // Real database doesn't have cache
    }

    private void simulateDelay(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

// ============================================================================
// PROXY
// ============================================================================

/**
 * Proxy - Caches database query results
 */
class CachingDatabaseProxy implements ProductDatabase {
    private RealProductDatabase realDatabase;
    private Map<Integer, Product> productCache;
    private Map<String, Product[]> searchCache;
    private int cacheHits;
    private int cacheMisses;

    public CachingDatabaseProxy() {
        this.realDatabase = new RealProductDatabase();
        this.productCache = new HashMap<>();
        this.searchCache = new HashMap<>();
        this.cacheHits = 0;
        this.cacheMisses = 0;
    }

    @Override
    public Product getProductById(int id) {
        // Check cache first
        if (productCache.containsKey(id)) {
            cacheHits++;
            System.out.println("💾 Cache HIT for product ID: " + id);
            System.out.println("   ⚡ Retrieved from cache: " + productCache.get(id));
            return productCache.get(id);
        }

        // Cache miss - query database
        cacheMisses++;
        System.out.println("❌ Cache MISS for product ID: " + id);
        Product product = realDatabase.getProductById(id);

        // Store in cache
        productCache.put(id, product);
        System.out.println("   💾 Cached for future use");

        return product;
    }

    @Override
    public Product[] searchProducts(String keyword) {
        // Check cache first
        if (searchCache.containsKey(keyword)) {
            cacheHits++;
            System.out.println("💾 Cache HIT for search: '" + keyword + "'");
            System.out.println("   ⚡ Retrieved " + searchCache.get(keyword).length +
                    " results from cache");
            return searchCache.get(keyword);
        }

        // Cache miss - query database
        cacheMisses++;
        System.out.println("❌ Cache MISS for search: '" + keyword + "'");
        Product[] results = realDatabase.searchProducts(keyword);

        // Store in cache
        searchCache.put(keyword, results);
        System.out.println("   💾 Cached for future use");

        return results;
    }

    @Override
    public void clearCache() {
        productCache.clear();
        searchCache.clear();
        System.out.println("🗑️  Cache cleared");
    }

    public void printCacheStats() {
        int total = cacheHits + cacheMisses;
        double hitRate = total > 0 ? (cacheHits * 100.0 / total) : 0;

        System.out.println("\n📊 Cache Statistics:");
        System.out.println("   Cache Hits: " + cacheHits);
        System.out.println("   Cache Misses: " + cacheMisses);
        System.out.println("   Hit Rate: " + String.format("%.1f", hitRate) + "%");
        System.out.println("   Products Cached: " + productCache.size());
        System.out.println("   Searches Cached: " + searchCache.size());
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class DatabaseProxyDemo {

    public static void main(String[] args) {
        System.out.println("=== Proxy Pattern Demo - Caching Proxy (Database) ===\n");

        CachingDatabaseProxy db = new CachingDatabaseProxy();

        // Example 1: First access (cache miss)
        System.out.println("--- Example 1: First Access ---\n");

        long startTime = System.currentTimeMillis();
        Product p1 = db.getProductById(101);
        long firstAccessTime = System.currentTimeMillis() - startTime;

        // Example 2: Second access (cache hit)
        System.out.println("\n--- Example 2: Second Access (Same Product) ---\n");

        startTime = System.currentTimeMillis();
        Product p2 = db.getProductById(101);
        long secondAccessTime = System.currentTimeMillis() - startTime;

        System.out.println("\n⏱️  Performance Comparison:");
        System.out.println("   First access: " + firstAccessTime + "ms");
        System.out.println("   Second access: " + secondAccessTime + "ms");
        System.out.println("   Speedup: " + (firstAccessTime / (double) secondAccessTime) + "x faster");

        // Example 3: Multiple products
        System.out.println("\n--- Example 3: Multiple Products ---\n");

        db.getProductById(102);
        System.out.println();
        db.getProductById(103);
        System.out.println();
        db.getProductById(102); // Cache hit
        System.out.println();
        db.getProductById(101); // Cache hit

        // Example 4: Search queries
        System.out.println("\n--- Example 4: Search Queries ---\n");

        Product[] results1 = db.searchProducts("laptop");
        System.out.println();

        Product[] results2 = db.searchProducts("phone");
        System.out.println();

        Product[] results3 = db.searchProducts("laptop"); // Cache hit

        // Example 5: Cache statistics
        db.printCacheStats();

        // Example 6: Clear cache and re-query
        System.out.println("\n--- Example 5: Clear Cache ---\n");

        db.clearCache();
        System.out.println();

        db.getProductById(101); // Cache miss again

        db.printCacheStats();

        // Example 7: Performance test
        System.out.println("\n--- Example 6: Performance Test ---\n");

        CachingDatabaseProxy testDb = new CachingDatabaseProxy();

        System.out.println("🧪 Testing with 10 queries (5 unique products):\n");

        int[] productIds = { 1, 2, 3, 1, 2, 3, 1, 4, 5, 1 };

        startTime = System.currentTimeMillis();
        for (int id : productIds) {
            testDb.getProductById(id);
            System.out.println();
        }
        long totalTime = System.currentTimeMillis() - startTime;

        System.out.println("⏱️  Total time: " + totalTime + "ms");
        testDb.printCacheStats();

        System.out.println("\n💡 Without cache, this would take ~5000ms (10 queries × 500ms)");
        System.out.println("   With cache: " + totalTime + "ms");
        System.out.println("   Time saved: ~" + (5000 - totalTime) + "ms");

        System.out.println("\n✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Caching Proxy stores results of expensive database");
        System.out.println("   queries. Subsequent requests for the same data are served");
        System.out.println("   from cache, dramatically improving performance!");
    }
}
