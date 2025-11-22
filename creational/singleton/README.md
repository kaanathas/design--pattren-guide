# Singleton Pattern

## Overview

The Singleton pattern ensures that a class has **only one instance** and provides a **global point of access** to that instance.

## Problem It Solves

Sometimes you need exactly one instance of a class:
- Database connections
- Configuration managers
- Logging services
- Thread pools
- Cache managers

Creating multiple instances would:
- Waste resources
- Cause inconsistent state
- Lead to bugs

## Structure

```
┌─────────────────────┐
│    Singleton        │
├─────────────────────┤
│ - instance: static  │
├─────────────────────┤
│ - Singleton()       │
│ + getInstance()     │
└─────────────────────┘
```

## Key Components

1. **Private Constructor** - Prevents direct instantiation
2. **Private Static Instance** - Holds the single instance
3. **Public Static Method** - Provides global access point

## Implementation Approaches

### 1. Eager Initialization
Instance created at class loading time.

### 2. Lazy Initialization
Instance created when first requested.

### 3. Thread-Safe Singleton
Handles concurrent access properly.

### 4. Bill Pugh Singleton (Best Practice)
Uses inner static helper class.

### 5. Enum Singleton (Most Robust)
Prevents reflection and serialization attacks.

## When to Use

✅ **Use Singleton when:**
- You need exactly one instance of a class
- You need global access to that instance
- The instance should be extensible by subclassing

❌ **Avoid Singleton when:**
- You might need multiple instances later
- It makes unit testing difficult
- It introduces global state (can be problematic)

## Real-World Examples

- **Java Runtime**: `Runtime.getRuntime()`
- **Spring Framework**: Beans are singletons by default
- **Logger**: `Logger.getLogger()`
- **Desktop**: `Desktop.getDesktop()`

## Pros and Cons

### Advantages
- ✅ Controlled access to single instance
- ✅ Reduced memory footprint
- ✅ Lazy initialization possible
- ✅ Global access point

### Disadvantages
- ❌ Violates Single Responsibility Principle
- ❌ Difficult to unit test
- ❌ Requires special treatment in multithreaded environment
- ❌ Can hide dependencies

## Common Pitfalls

1. **Not thread-safe** - Multiple threads might create multiple instances
2. **Reflection attacks** - Can break singleton using reflection
3. **Serialization issues** - Deserialization creates new instance
4. **Cloning** - Clone method can create new instance

## Next Steps

After understanding Singleton, move on to:
- **Factory Method Pattern** - Another creational pattern
- Study the code examples in this folder
- Try implementing your own singleton for a configuration manager

---

Check out the example files to see different implementations!
