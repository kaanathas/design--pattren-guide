# Factory Method Pattern

## Overview

The Factory Method pattern defines an **interface for creating objects**, but lets **subclasses decide which class to instantiate**. It lets a class defer instantiation to subclasses.

## Problem It Solves

Imagine you're building a logistics app. Initially, you only handle truck transportation. Your code is tightly coupled to the `Truck` class. Later, you need to add ships, planes, and trains. How do you add new transport types without rewriting existing code?

**Without Factory Method:**
```java
// Tightly coupled - hard to extend
if (type.equals("truck")) {
    return new Truck();
} else if (type.equals("ship")) {
    return new Ship();
}
// Adding new types requires modifying this code!
```

**With Factory Method:**
```java
// Flexible - easy to extend
Transport transport = factory.createTransport();
// New types? Just create a new factory subclass!
```

## Structure

```
┌─────────────────────┐
│     Creator         │
├─────────────────────┤
│ + factoryMethod()   │◄─────────┐
│ + someOperation()   │          │
└─────────────────────┘          │
         △                       │
         │                       │ uses
         │                       │
┌────────┴─────────┐             │
│ ConcreteCreator  │             │
├──────────────────┤             │
│ + factoryMethod()├─────────────┘
└──────────────────┘      creates
                              │
                              ▼
                    ┌──────────────────┐
                    │    Product       │
                    ├──────────────────┤
                    │ + operation()    │
                    └──────────────────┘
                              △
                              │
                    ┌─────────┴──────────┐
                    │                    │
            ┌───────┴────────┐  ┌────────┴────────┐
            │ ConcreteProductA│  │ConcreteProductB │
            └─────────────────┘  └─────────────────┘
```

## Key Components

1. **Product** - Interface for objects the factory creates
2. **ConcreteProduct** - Specific implementations of Product
3. **Creator** - Declares the factory method
4. **ConcreteCreator** - Overrides factory method to create specific products

## When to Use

✅ **Use Factory Method when:**
- You don't know the exact types of objects your code will work with
- You want to provide a library of products and expose only their interfaces
- You want to save system resources by reusing existing objects
- You want to delegate object creation to subclasses

❌ **Avoid Factory Method when:**
- You only have one product type (use simple constructor)
- The creation logic is trivial
- You need more control over the creation process (consider Builder pattern)

## Real-World Examples

### In Java Standard Library:
- `Calendar.getInstance()` - Creates calendar based on locale
- `NumberFormat.getInstance()` - Creates number formatter
- `ResourceBundle.getBundle()` - Creates resource bundles
- `Charset.forName()` - Creates character set

### In Frameworks:
- **Spring Framework**: `BeanFactory` creates beans
- **JDBC**: `DriverManager.getConnection()` creates connections
- **Collections**: `Collections.synchronizedList()` creates thread-safe lists

## Comparison with Similar Patterns

| Pattern | Purpose | When to Use |
|---------|---------|-------------|
| **Factory Method** | Single object creation via inheritance | Need flexibility in object creation |
| **Abstract Factory** | Family of related objects | Need to create multiple related objects |
| **Builder** | Complex object construction | Object has many optional parameters |
| **Prototype** | Clone existing objects | Creating new objects is expensive |

## Pros and Cons

### Advantages
- ✅ **Open/Closed Principle** - Add new products without changing existing code
- ✅ **Single Responsibility** - Move creation logic to one place
- ✅ **Loose Coupling** - Code depends on interfaces, not concrete classes
- ✅ **Flexibility** - Easy to extend with new product types

### Disadvantages
- ❌ Code can become more complicated (more classes)
- ❌ Requires creating subclasses for each product type
- ❌ May be overkill for simple scenarios

## Common Use Cases

1. **Document Editors** - Creating different document types (PDF, Word, Excel)
2. **UI Frameworks** - Creating platform-specific UI components
3. **Database Connections** - Creating connections for different databases
4. **Payment Processing** - Creating different payment method handlers
5. **Notification Systems** - Creating different notification channels (Email, SMS, Push)
6. **Game Development** - Creating different enemy types, weapons, characters

## Implementation Tips

1. **Start with an interface** - Define the Product interface first
2. **Keep it simple** - Don't over-engineer if you only have 2-3 products
3. **Use enums** - For product types to avoid string comparisons
4. **Consider parameters** - Factory methods can accept parameters for customization
5. **Combine with Singleton** - Factories themselves can be singletons

## Next Steps

After understanding Factory Method, explore:
- **Abstract Factory** - For creating families of related objects
- **Builder Pattern** - For complex object construction
- Study the code examples in this folder
- Try creating your own factory for a notification system

---

Let's see the pattern in action with real-world examples!
