# Decorator Pattern

## 📚 Overview

The **Decorator Pattern** is a structural design pattern that lets you attach new behaviors to objects by placing these objects inside special wrapper objects that contain the behaviors. It provides a flexible alternative to subclassing for extending functionality.

## 🎯 Intent

- Add responsibilities to objects dynamically
- Provide a flexible alternative to subclassing
- Wrap objects to add new functionality
- Follow the Open/Closed Principle
- Combine behaviors flexibly at runtime

## 🏗️ Structure

```
┌──────────────┐
│  Component   │
│ (interface)  │
│              │
│+ operation() │
└──────┬───────┘
       △
       │
   ┌───┴────────────────┐
   │                    │
┌──┴────────┐    ┌──────┴────────┐
│Concrete   │    │   Decorator   │
│Component  │    │  (abstract)   │
│           │    │               │
│+operation()│    │- component   │
└───────────┘    │+ operation() │
                 └──────┬────────┘
                        △
                        │
                 ┌──────┴──────┐
                 │             │
          ┌──────┴──────┐ ┌───┴────────┐
          │Concrete     │ │Concrete    │
          │Decorator A  │ │Decorator B │
          │             │ │            │
          │+ operation()│ │+operation()│
          └─────────────┘ └────────────┘
```

## 🔑 Key Components

1. **Component** - Interface for objects that can have responsibilities added
2. **Concrete Component** - Object to which additional responsibilities can be attached
3. **Decorator** - Maintains reference to Component and defines interface conforming to Component
4. **Concrete Decorators** - Add responsibilities to the component

## ✅ When to Use

- Add responsibilities to individual objects dynamically
- Responsibilities should be withdrawable
- Extension by subclassing is impractical
- Need flexible combination of behaviors
- Want to avoid class explosion from subclassing

## ❌ When Not to Use

- Simple inheritance would suffice
- Object identity is important (decorators change identity)
- Too many small classes would result
- Performance is critical (wrapping adds overhead)

## 💡 Real-World Analogies

1. **Coffee Shop** - Base coffee + milk + sugar + whipped cream
2. **Clothing** - Person + shirt + jacket + scarf
3. **Pizza** - Base pizza + cheese + pepperoni + mushrooms
4. **Text Formatting** - Plain text + bold + italic + underline

## ✨ Advantages

1. **Flexibility** - More flexible than static inheritance
2. **Single Responsibility** - Divide functionality among classes
3. **Runtime Configuration** - Add/remove responsibilities at runtime
4. **Open/Closed Principle** - Extend without modifying existing code
5. **Combination** - Combine multiple decorators

## ⚠️ Disadvantages

1. **Complexity** - Many small objects
2. **Identity** - Decorated object != original object
3. **Order Dependency** - Order of decorators matters
4. **Debugging** - Hard to trace through layers

## 🔄 Related Patterns

- **Adapter** - Changes interface; Decorator adds responsibilities
- **Composite** - Decorator can be viewed as degenerate composite
- **Strategy** - Changes guts; Decorator changes skin
- **Proxy** - Controls access; Decorator adds functionality

## 🎯 Best Practices

1. **Keep Decorators Simple** - Each decorator should add one responsibility
2. **Component Interface** - Keep interface focused
3. **Transparent Enclosure** - Decorator should be transparent to client
4. **Avoid Deep Nesting** - Too many layers hurt performance
5. **Immutability** - Consider making decorators immutable

## 🚀 Common Use Cases

1. **I/O Streams** - BufferedInputStream, DataInputStream
2. **GUI Components** - Scrollbars, borders
3. **Text Formatting** - Bold, italic, underline
4. **Caching** - Add caching to data sources
5. **Logging** - Add logging to operations
6. **Compression** - Add compression to streams

## 📖 Examples in This Package

1. **CoffeeShopDemo.java** - Coffee with various add-ons
2. **TextFormattingDemo.java** - Text with formatting decorators
3. **DataStreamDemo.java** - Data streams with compression/encryption
4. **PizzaDemo.java** - Pizza with toppings

## 🔍 Key Takeaways

- Decorator wraps objects to add behavior
- More flexible than inheritance
- Decorators can be stacked
- Maintains component interface
- Essential for flexible object composition

---

**Remember**: The Decorator pattern is like gift wrapping - you can add multiple layers, each adding something new! 🎁
