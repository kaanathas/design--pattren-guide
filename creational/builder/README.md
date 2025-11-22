# Builder Pattern

## 📚 Overview

The **Builder Pattern** is a creational design pattern that lets you construct complex objects step by step. It allows you to produce different types and representations of an object using the same construction code.

## 🎯 Intent

- Separate construction of complex object from its representation
- Construct objects step by step
- Allow different representations using same construction process
- Provide control over construction process
- Create immutable objects with many parameters

## 🏗️ Structure

```
┌─────────┐        ┌──────────────┐
│Director │───────►│   Builder    │
│         │        │ (interface)  │
│+construct()│      │              │
└─────────┘        │+ buildPart() │
                   └──────┬───────┘
                          △
                          │
                   ┌──────┴────────┐
                   │Concrete       │
                   │Builder        │
                   │               │
                   │+ buildPart()  │
                   │+ getResult()  │
                   └───────────────┘
                          │
                          │ creates
                          ▼
                   ┌──────────────┐
                   │   Product    │
                   └──────────────┘
```

## 🔑 Key Components

1. **Builder** - Interface for creating parts of Product
2. **Concrete Builder** - Constructs and assembles parts
3. **Director** - Constructs object using Builder interface
4. **Product** - Complex object being built

## ✅ When to Use

- Object has many parameters (especially optional ones)
- Construction process must allow different representations
- Want to isolate complex construction code
- Need to create immutable objects
- Avoid telescoping constructors

## ❌ When Not to Use

- Simple objects with few parameters
- Object structure rarely changes
- All parameters are required
- Performance is critical (builder adds overhead)

## 💡 Real-World Analogies

1. **House Construction** - Build step by step (foundation, walls, roof)
2. **Meal Preparation** - Burger + drink + fries
3. **Computer Assembly** - CPU + RAM + Storage + GPU
4. **Document Creation** - Header + body + footer

## ✨ Advantages

1. **Readability** - Clear, readable construction code
2. **Flexibility** - Construct different representations
3. **Control** - Fine control over construction process
4. **Immutability** - Easy to create immutable objects
5. **Single Responsibility** - Separate construction from representation

## ⚠️ Disadvantages

1. **Complexity** - Increases number of classes
2. **Verbosity** - More code than simple constructors
3. **Overhead** - Additional objects created
4. **Mutability** - Builder itself is mutable

## 🔄 Related Patterns

- **Abstract Factory** - Emphasizes family of products; Builder constructs step by step
- **Composite** - Builder can build composite trees
- **Prototype** - Alternative way to construct objects
- **Singleton** - Director can be singleton

## 🎯 Best Practices

1. **Fluent Interface** - Return `this` for method chaining
2. **Validation** - Validate in build() method
3. **Required Parameters** - Pass in constructor, optional in builder
4. **Immutability** - Make product immutable
5. **Inner Class** - Builder as static inner class of product
6. **Default Values** - Provide sensible defaults

## 🚀 Common Use Cases

1. **Configuration Objects** - Complex configurations
2. **HTTP Requests** - URL, headers, body, params
3. **SQL Queries** - SELECT, FROM, WHERE, ORDER BY
4. **UI Components** - Complex UI with many options
5. **Test Data** - Create test objects with many fields
6. **Immutable Objects** - Objects with many optional fields

## 📖 Examples in This Package

1. **ComputerBuilderDemo.java** - Build computers with different specs
2. **MealBuilderDemo.java** - Build meals with items and drinks
3. **HouseBuilderDemo.java** - Build houses with different features
4. **HTTPRequestDemo.java** - Build HTTP requests

## 🔍 Key Takeaways

- Builder separates construction from representation
- Enables step-by-step construction
- Fluent interface improves readability
- Perfect for objects with many parameters
- Essential for creating immutable objects
- Avoids telescoping constructors

---

**Remember**: The Builder pattern is like LEGO - you assemble complex objects piece by piece! 🧱
