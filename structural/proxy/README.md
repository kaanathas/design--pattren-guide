# Proxy Pattern

## 📚 Overview

The **Proxy Pattern** is a structural design pattern that provides a surrogate or placeholder for another object to control access to it. The proxy acts as an intermediary, adding an extra level of indirection to support controlled access, lazy initialization, logging, caching, or other operations.

## 🎯 Intent

- Provide a surrogate or placeholder for another object to control access to it
- Add functionality before/after accessing the real object
- Delay expensive object creation until needed (lazy initialization)
- Control access to the original object
- Add logging, caching, or security checks

## 🏗️ Structure

```
┌─────────────┐
│   Client    │
└──────┬──────┘
       │ uses
       ▼
┌─────────────┐
│   Subject   │◄─────────────┐
│ (interface) │              │
└──────┬──────┘              │
       △                     │
       │                     │
   ┌───┴────┐                │
   │        │                │
┌──┴──┐  ┌──┴────┐           │
│Real │  │ Proxy │───────────┘
│Subject│ │       │ contains
└─────┘  └───────┘
```

## 🔑 Key Components

1. **Subject** - Interface for both RealSubject and Proxy
2. **RealSubject** - The actual object that the proxy represents
3. **Proxy** - Maintains reference to RealSubject, controls access to it
4. **Client** - Works with objects through Subject interface

## 📋 Types of Proxies

### 1. **Virtual Proxy** 
- Controls access to expensive-to-create objects
- Creates object only when needed (lazy initialization)
- Example: Loading large images on demand

### 2. **Protection Proxy**
- Controls access based on permissions
- Checks access rights before forwarding requests
- Example: Access control for sensitive operations

### 3. **Remote Proxy**
- Represents object in different address space
- Handles communication with remote objects
- Example: RMI, web services

### 4. **Caching Proxy**
- Caches results of expensive operations
- Returns cached results when possible
- Example: Database query caching

### 5. **Logging Proxy**
- Logs all requests to the real object
- Useful for debugging and monitoring
- Example: Method call logging

### 6. **Smart Reference Proxy**
- Performs additional actions when object is accessed
- Example: Reference counting, lazy loading

## ✅ When to Use

Use the Proxy pattern when:

- You need lazy initialization (virtual proxy)
- You need access control (protection proxy)
- You need to represent remote objects (remote proxy)
- You want to add logging or caching
- You need reference counting or smart pointers
- You want to add functionality without changing the original class

## ❌ When Not to Use

Avoid the Proxy pattern when:

- The overhead of proxy is not justified
- Direct access is simpler and sufficient
- You don't need the extra indirection
- Performance is critical and proxy adds latency

## 💡 Real-World Analogies

1. **Credit Card** - Proxy for bank account (you don't carry cash)
2. **Check** - Proxy for payment (represents money transfer)
3. **Lawyer** - Proxy for you in legal matters
4. **Ambassador** - Proxy for a country in foreign relations
5. **Thumbnail** - Proxy for full-size image

## 🎨 Implementation Example

```java
// Subject interface
interface Image {
    void display();
}

// RealSubject
class RealImage implements Image {
    private String filename;
    
    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }
    
    private void loadFromDisk() {
        System.out.println("Loading " + filename);
    }
    
    public void display() {
        System.out.println("Displaying " + filename);
    }
}

// Proxy
class ProxyImage implements Image {
    private RealImage realImage;
    private String filename;
    
    public ProxyImage(String filename) {
        this.filename = filename;
    }
    
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename);
        }
        realImage.display();
    }
}

// Client
public class Client {
    public static void main(String[] args) {
        Image image = new ProxyImage("photo.jpg");
        
        // Image loaded only when displayed
        image.display(); // Loads and displays
        image.display(); // Just displays (already loaded)
    }
}
```

## ✨ Advantages

1. **Lazy Initialization** - Create expensive objects only when needed
2. **Access Control** - Control who can access the real object
3. **Separation of Concerns** - Proxy handles cross-cutting concerns
4. **Performance** - Can cache results or delay operations
5. **Security** - Add authentication/authorization
6. **Open/Closed Principle** - Add functionality without modifying real object

## ⚠️ Disadvantages

1. **Complexity** - Adds extra layer of abstraction
2. **Performance Overhead** - Extra indirection can slow things down
3. **Response Time** - May increase latency
4. **Maintenance** - More classes to maintain

## 🔄 Related Patterns

- **Adapter** - Changes interface; Proxy keeps same interface
- **Decorator** - Adds responsibilities; Proxy controls access
- **Facade** - Simplifies interface; Proxy controls access to single object
- **Flyweight** - Can use proxy for lazy initialization

## 📊 Comparison: Proxy vs Decorator vs Adapter

| Aspect | Proxy | Decorator | Adapter |
|--------|-------|-----------|---------|
| **Intent** | Control access | Add responsibilities | Convert interface |
| **Interface** | Same as subject | Same as component | Different interface |
| **Purpose** | Access control | Enhancement | Compatibility |
| **Creation** | May create object | Wraps existing | Wraps existing |

## 🎯 Best Practices

1. **Use Interface** - Both proxy and real subject should implement same interface
2. **Lazy Loading** - Create real object only when needed
3. **Transparent** - Client shouldn't know it's using a proxy
4. **Single Responsibility** - Each proxy type should have one purpose
5. **Thread Safety** - Consider synchronization for lazy initialization
6. **Caching Strategy** - Implement appropriate cache invalidation

## 🚀 Common Use Cases

1. **Virtual Proxy** - Lazy loading of large images, documents
2. **Protection Proxy** - Access control, authentication, authorization
3. **Remote Proxy** - RMI, web services, distributed systems
4. **Caching Proxy** - Database queries, API calls, expensive computations
5. **Logging Proxy** - Method call logging, debugging
6. **Smart Reference** - Reference counting, copy-on-write
7. **Firewall Proxy** - Network security, filtering

## 📖 Examples in This Package

1. **ImageProxyDemo.java** - Virtual proxy for lazy image loading
2. **DocumentAccessDemo.java** - Protection proxy with access control
3. **DatabaseProxyDemo.java** - Caching proxy for database queries
4. **BankAccountProxyDemo.java** - Protection proxy with transaction logging

## 🔍 Key Takeaways

- Proxy controls access to another object
- Different proxy types serve different purposes
- Maintains same interface as real subject
- Useful for lazy loading, access control, caching
- Essential for distributed systems and performance optimization

## 📚 Further Reading

- "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
- "Head First Design Patterns" by Freeman & Freeman
- Java's dynamic proxies (java.lang.reflect.Proxy)

---

**Remember**: The Proxy pattern is like a bodyguard - it stands between you and the real object, controlling access and adding protection! 🛡️
