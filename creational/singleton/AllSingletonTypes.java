package creational.singleton;

/**
 * This file demonstrates ALL different ways to implement Singleton pattern in
 * Java
 * Each approach has its own use case and trade-offs
 */

// ============================================================================
// 1. EAGER INITIALIZATION
//
// Pros: Simple, thread-safe
// Cons: Instance created even if never used (wastes resources)
// ============================================================================
class EagerSingleton {
    // Instance created at class loading time
    private static final EagerSingleton INSTANCE = new EagerSingleton();

    private EagerSingleton() {
        System.out.println("EagerSingleton instance created");
    }

    public static EagerSingleton getInstance() {
        return INSTANCE;
    }
}

// ============================================================================
// 2. LAZY INITIALIZATION (Not Thread-Safe)
//
// Pros: Instance created only when needed
// Cons: NOT thread-safe - multiple threads can create multiple instances
// Use: Single-threaded applications only
// ============================================================================
class LazySingleton {
    private static LazySingleton instance;

    private LazySingleton() {
        System.out.println("LazySingleton instance created");
    }

    public static LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }
}

// ============================================================================
// 3. THREAD-SAFE SINGLETON (Synchronized Method)
//
// Pros: Thread-safe, lazy initialization
// Cons: Synchronized method reduces performance (every call is synchronized)
// Use: When thread safety is needed but performance is not critical
// ============================================================================
class ThreadSafeSingleton {
    private static ThreadSafeSingleton instance;

    private ThreadSafeSingleton() {
        System.out.println("ThreadSafeSingleton instance created");
    }

    // Synchronized method - thread-safe but slow
    public static synchronized ThreadSafeSingleton getInstance() {
        if (instance == null) {
            instance = new ThreadSafeSingleton();
        }
        return instance;
    }
}

// ============================================================================
// 4. DOUBLE-CHECKED LOCKING
//
// Pros: Thread-safe, better performance than synchronized method
// Cons: Complex, requires volatile keyword (Java 5+)
// Use: High-performance multithreaded applications
// ============================================================================
class DoubleCheckedLockingSingleton {
    // volatile ensures visibility across threads
    private static volatile DoubleCheckedLockingSingleton instance;

    private DoubleCheckedLockingSingleton() {
        System.out.println("DoubleCheckedLockingSingleton instance created");
    }

    public static DoubleCheckedLockingSingleton getInstance() {
        // First check (no locking)
        if (instance == null) {
            // Synchronize only when instance is null
            synchronized (DoubleCheckedLockingSingleton.class) {
                // Second check (with locking)
                if (instance == null) {
                    instance = new DoubleCheckedLockingSingleton();
                }
            }
        }
        return instance;
    }
}

// ============================================================================
// 5. BILL PUGH SINGLETON (Inner Static Helper Class)
//
// Pros: Thread-safe, lazy initialization, no synchronization overhead
// Cons: None significant
// Use: RECOMMENDED for most cases
// ============================================================================
class BillPughSingleton {

    private BillPughSingleton() {
        System.out.println("BillPughSingleton instance created");
    }

    // Inner static class - loaded only when getInstance() is called
    private static class SingletonHelper {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    public static BillPughSingleton getInstance() {
        return SingletonHelper.INSTANCE;
    }
}

// ============================================================================
// 6. ENUM SINGLETON
//
// Pros: Thread-safe, prevents reflection & serialization attacks, simplest
// Cons: Not lazy loaded, cannot extend a class
// Use: MOST ROBUST approach, recommended by Joshua Bloch (Effective Java)
// ============================================================================
enum EnumSingleton {
    INSTANCE;

    EnumSingleton() {
        System.out.println("EnumSingleton instance created");
    }

    public void doSomething() {
        System.out.println("Doing something...");
    }
}

// ============================================================================
// DEMO CLASS
// ============================================================================
public class AllSingletonTypes {

    public static void main(String[] args) {
        System.out.println("=== Demonstrating All Singleton Types ===\n");

        // 1. Eager Initialization
        System.out.println("1. Eager Initialization:");
        EagerSingleton eager1 = EagerSingleton.getInstance();
        EagerSingleton eager2 = EagerSingleton.getInstance();
        System.out.println("Same instance? " + (eager1 == eager2));

        System.out.println("\n2. Lazy Initialization:");
        LazySingleton lazy1 = LazySingleton.getInstance();
        LazySingleton lazy2 = LazySingleton.getInstance();
        System.out.println("Same instance? " + (lazy1 == lazy2));

        System.out.println("\n3. Thread-Safe Singleton:");
        ThreadSafeSingleton ts1 = ThreadSafeSingleton.getInstance();
        ThreadSafeSingleton ts2 = ThreadSafeSingleton.getInstance();
        System.out.println("Same instance? " + (ts1 == ts2));

        System.out.println("\n4. Double-Checked Locking:");
        DoubleCheckedLockingSingleton dcl1 = DoubleCheckedLockingSingleton.getInstance();
        DoubleCheckedLockingSingleton dcl2 = DoubleCheckedLockingSingleton.getInstance();
        System.out.println("Same instance? " + (dcl1 == dcl2));

        System.out.println("\n5. Bill Pugh Singleton:");
        BillPughSingleton bp1 = BillPughSingleton.getInstance();
        BillPughSingleton bp2 = BillPughSingleton.getInstance();
        System.out.println("Same instance? " + (bp1 == bp2));

        System.out.println("\n6. Enum Singleton:");
        EnumSingleton enum1 = EnumSingleton.INSTANCE;
        EnumSingleton enum2 = EnumSingleton.INSTANCE;
        System.out.println("Same instance? " + (enum1 == enum2));
        enum1.doSomething();

        System.out.println("\n=== Summary ===");
        System.out.println("✅ Recommended: Bill Pugh Singleton or Enum Singleton");
        System.out.println("✅ Most Robust: Enum Singleton");
        System.out.println("⚠️  Avoid: Lazy Singleton (not thread-safe)");
    }
}
