# Factory Method vs Simple Factory - Understanding the Difference

## What You've Learned

You've seen **two variations** of the Factory pattern:

### 1. **Simple Factory** (Static Factory)
Used in: `NotificationFactory.java` and `PaymentFactory.java`

```java
// Single factory class with static method
class NotificationFactory {
    public static Notification createNotification(NotificationType type) {
        switch (type) {
            case EMAIL: return new EmailNotification();
            case SMS: return new SMSNotification();
            // ...
        }
    }
}
```

**Characteristics:**
- ✅ Simple and straightforward
- ✅ One factory class handles all creation
- ✅ Uses static methods
- ❌ Not extensible (violates Open/Closed Principle)
- ❌ To add new types, you must modify the factory class

**When to use:** Small projects, limited product types, simplicity is key

---

### 2. **Factory Method Pattern** (True GoF Pattern)
Used in: `DocumentFactory.java`

```java
// Abstract creator with factory method
abstract class DocumentCreator {
    public abstract Document createDocument(String name);  // Factory method
}

// Concrete creators
class PDFDocumentCreator extends DocumentCreator {
    public Document createDocument(String name) {
        return new PDFDocument(name);
    }
}
```

**Characteristics:**
- ✅ Follows Open/Closed Principle
- ✅ Extensible - add new types without modifying existing code
- ✅ Uses inheritance and polymorphism
- ❌ More complex (more classes)
- ❌ Might be overkill for simple scenarios

**When to use:** Large projects, frameworks, when extensibility is important

---

## Side-by-Side Comparison

| Aspect | Simple Factory | Factory Method |
|--------|---------------|----------------|
| **Structure** | Single factory class | Abstract creator + concrete creators |
| **Method Type** | Static | Instance method (can be overridden) |
| **Extensibility** | Modify existing code | Add new subclass |
| **Complexity** | Low | Medium |
| **Use Case** | Small apps, utilities | Frameworks, libraries |
| **Example** | `Calendar.getInstance()` | Spring's `BeanFactory` |

---

## Which One Should You Use?

### Use **Simple Factory** when:
- 🎯 You have a small number of product types (2-5)
- 🎯 Product types are unlikely to change frequently
- 🎯 Simplicity and readability are priorities
- 🎯 You're building a utility or helper class

### Use **Factory Method** when:
- 🎯 You're building a framework or library
- 🎯 You expect to add new product types frequently
- 🎯 You want users to extend your code without modifying it
- 🎯 You need different creation logic for different contexts

---

## Real-World Analogy

**Simple Factory** = Fast Food Restaurant
- One counter, one menu
- Staff creates different items based on your order
- Simple, efficient, but limited menu

**Factory Method** = Restaurant Chain
- Each location can customize the menu
- Same interface, different implementations
- Extensible, but more complex management

---

## Practice Exercise

Try implementing both patterns for a **Vehicle Factory**:

### Products:
- Car
- Motorcycle
- Truck
- Bicycle

### Challenge:
1. Implement using **Simple Factory** first
2. Then refactor to **Factory Method** pattern
3. Add a new vehicle type (e.g., Scooter) to both
4. Notice the difference in how you add new types!

---

## Key Takeaway

> **Simple Factory** is practical and widely used in real projects.  
> **Factory Method** is the "official" GoF pattern and more flexible.

Both are valid! Choose based on your needs. In many real-world Java projects, you'll see Simple Factory more often because it's pragmatic and sufficient for most cases.

---

## Next Pattern to Learn

After mastering Factory patterns, move on to:
- **Strategy Pattern** - Define a family of algorithms
- **Builder Pattern** - Construct complex objects step by step
- **Observer Pattern** - Subscribe to events and notifications
