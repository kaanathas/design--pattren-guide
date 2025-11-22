# Strategy Pattern

## 📚 Overview

The **Strategy Pattern** is a behavioral design pattern that defines a family of algorithms, encapsulates each one, and makes them interchangeable. Strategy lets the algorithm vary independently from clients that use it.

## 🎯 Intent

- Define family of algorithms
- Encapsulate each algorithm
- Make algorithms interchangeable
- Let algorithm vary independently from clients
- Replace conditional statements with polymorphism

## 🏗️ Structure

```
┌─────────────┐         ┌──────────────┐
│   Context   │────────►│   Strategy   │
│             │         │ (interface)  │
│- strategy   │         │              │
│+ execute()  │         │+ algorithm() │
└─────────────┘         └──────┬───────┘
                               △
                               │
                    ┌──────────┼──────────┐
                    │          │          │
             ┌──────┴───┐ ┌────┴────┐ ┌──┴──────┐
             │Concrete  │ │Concrete │ │Concrete │
             │StrategyA │ │StrategyB│ │StrategyC│
             │          │ │         │ │         │
             │+algorithm()│+algorithm()│+algorithm()
             └──────────┘ └─────────┘ └─────────┘
```

## 🔑 Key Components

1. **Strategy** - Interface common to all supported algorithms
2. **Concrete Strategies** - Implement different algorithms
3. **Context** - Maintains reference to Strategy, delegates to it

## ✅ When to Use

- Many related classes differ only in behavior
- Need different variants of an algorithm
- Algorithm uses data clients shouldn't know about
- Class has multiple conditional statements for behavior
- Want to avoid exposing complex algorithm-specific data

## ❌ When Not to Use

- Only one algorithm is needed
- Algorithms rarely change
- Clients must be aware of different strategies
- Simple conditional logic suffices

## 💡 Real-World Analogies

1. **Payment Methods** - Credit card, PayPal, crypto
2. **Transportation** - Walk, bike, car, train
3. **Sorting** - Bubble sort, quick sort, merge sort
4. **Compression** - ZIP, RAR, 7z
5. **Navigation** - Shortest route, scenic route, avoid highways

## ✨ Advantages

1. **Open/Closed Principle** - Add new strategies without changing context
2. **Runtime Selection** - Switch algorithms at runtime
3. **Eliminates Conditionals** - Replace if/switch with polymorphism
4. **Encapsulation** - Algorithm details hidden
5. **Testability** - Easy to test strategies independently

## ⚠️ Disadvantages

1. **Increased Classes** - More classes to maintain
2. **Client Awareness** - Clients must know about different strategies
3. **Communication Overhead** - Context and strategy must share data
4. **Overkill** - May be too much for simple cases

## 🔄 Related Patterns

- **State** - Similar structure but different intent (behavior vs state)
- **Template Method** - Uses inheritance; Strategy uses composition
- **Decorator** - Changes skin; Strategy changes guts
- **Command** - Can be used to parameterize strategies
- **Factory** - Can create strategies

## 📊 Comparison: Strategy vs State

| Aspect | Strategy | State |
|--------|----------|-------|
| **Intent** | Choose algorithm | Change behavior based on state |
| **Client Control** | Client chooses strategy | Context changes state |
| **Awareness** | Strategies independent | States may know about each other |
| **Transitions** | No transitions | State transitions |

## 🎯 Best Practices

1. **Interface Segregation** - Keep strategy interface focused
2. **Immutability** - Make strategies stateless when possible
3. **Factory Pattern** - Use factory to create strategies
4. **Default Strategy** - Provide sensible default
5. **Strategy Selection** - Consider enum or map for selection
6. **Null Strategy** - Use Null Object pattern for no-op

## 🚀 Common Use Cases

1. **Payment Processing** - Different payment methods
2. **Sorting Algorithms** - Different sorting strategies
3. **Validation** - Different validation rules
4. **Compression** - Different compression algorithms
5. **Routing** - Different route calculation methods
6. **Pricing** - Different pricing strategies
7. **Authentication** - Different auth methods

## 📖 Examples in This Package

1. **PaymentDemo.java** - Different payment strategies
2. **SortingDemo.java** - Different sorting algorithms
3. **CompressionDemo.java** - Different compression methods
4. **NavigationDemo.java** - Different routing strategies

## 🔍 Key Takeaways

- Strategy encapsulates algorithms
- Algorithms are interchangeable
- Eliminates conditional statements
- Enables runtime algorithm selection
- Essential for flexible behavior
- Composition over inheritance

---

**Remember**: The Strategy pattern is like choosing a route - same destination, different paths! 🗺️
