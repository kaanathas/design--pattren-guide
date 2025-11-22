# Template Method Pattern

## 📚 Overview

The **Template Method Pattern** is a behavioral design pattern that defines the skeleton of an algorithm in a base class, letting subclasses override specific steps of the algorithm without changing its structure. It's one of the most commonly used patterns in framework design.

## 🎯 Intent

- Define the skeleton of an algorithm in an operation, deferring some steps to subclasses
- Let subclasses redefine certain steps of an algorithm without changing its structure
- Promote code reuse by putting common algorithm structure in a base class
- Control the points at which subclasses can extend behavior (hooks)

## 🏗️ Structure

```
┌─────────────────────┐
│  Abstract Class     │
│                     │
│ + templateMethod()  │◄─── Defines algorithm skeleton
│ # step1()           │◄─── Abstract methods
│ # step2()           │
│ # hook()            │◄─── Optional hooks
└──────────┬──────────┘
           △
           │
    ┌──────┴──────┐
    │             │
┌───┴────┐   ┌───┴────┐
│Concrete│   │Concrete│
│Class A │   │Class B │
│        │   │        │
│+ step1()│   │+ step1()│
│+ step2()│   │+ step2()│
└────────┘   └────────┘
```

## 🔑 Key Components

1. **Abstract Class** - Defines the template method and declares abstract primitive operations
2. **Template Method** - Defines the algorithm skeleton, calls primitive operations
3. **Primitive Operations** - Abstract methods that subclasses must implement
4. **Hook Operations** - Optional methods with default implementation that can be overridden
5. **Concrete Class** - Implements the primitive operations

## ✅ When to Use

Use the Template Method pattern when:

- You have an algorithm with invariant parts and variant parts
- Multiple classes share similar algorithm structure but differ in details
- You want to control subclass extensions (only at specific points)
- You want to avoid code duplication by factoring out common behavior
- You're building a framework and want to define extension points

## ❌ When Not to Use

Avoid the Template Method pattern when:

- The algorithm doesn't have a clear fixed structure
- Each subclass needs completely different algorithm
- You need more flexibility than inheritance provides (consider Strategy instead)
- The inheritance hierarchy becomes too complex

## 💡 Real-World Analogies

1. **Recipe** - Steps are fixed (preheat, mix, bake), but ingredients vary
2. **House Construction** - Process is fixed (foundation, walls, roof), but materials vary
3. **Morning Routine** - Steps are fixed (wake up, shower, breakfast), but details vary
4. **Game** - Game loop is fixed (initialize, play, end), but game logic varies

## 🎨 Implementation Example

```java
// Abstract Class
abstract class DataProcessor {
    // Template Method - defines algorithm skeleton
    public final void process() {
        readData();
        processData();
        writeData();
    }
    
    // Primitive operations - must be implemented by subclasses
    protected abstract void readData();
    protected abstract void processData();
    protected abstract void writeData();
}

// Concrete Class 1
class CSVDataProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("Reading CSV data");
    }
    
    @Override
    protected void processData() {
        System.out.println("Processing CSV data");
    }
    
    @Override
    protected void writeData() {
        System.out.println("Writing CSV data");
    }
}

// Concrete Class 2
class XMLDataProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("Reading XML data");
    }
    
    @Override
    protected void processData() {
        System.out.println("Processing XML data");
    }
    
    @Override
    protected void writeData() {
        System.out.println("Writing XML data");
    }
}

// Client
public class Client {
    public static void main(String[] args) {
        DataProcessor csv = new CSVDataProcessor();
        csv.process();
        
        DataProcessor xml = new XMLDataProcessor();
        xml.process();
    }
}
```

## ✨ Advantages

1. **Code Reuse** - Common algorithm structure in one place
2. **Control** - Parent class controls algorithm structure
3. **Flexibility** - Subclasses can customize specific steps
4. **Open/Closed Principle** - Open for extension, closed for modification
5. **Inversion of Control** - Framework calls subclass methods (Hollywood Principle)

## ⚠️ Disadvantages

1. **Inheritance Required** - Tight coupling through inheritance
2. **Limited Flexibility** - Can't change algorithm structure
3. **Liskov Substitution** - Subclasses must maintain parent's contract
4. **Debugging** - Can be harder to trace execution flow
5. **Template Method Bloat** - Can become complex with many steps

## 🔄 Related Patterns

- **Strategy** - Both encapsulate algorithms; Strategy uses composition, Template Method uses inheritance
- **Factory Method** - Often called by template methods
- **Hook Method** - Optional steps in template method
- **Command** - Can parameterize template method steps

## 📊 Comparison: Template Method vs Strategy

| Aspect | Template Method | Strategy |
|--------|----------------|----------|
| **Mechanism** | Inheritance | Composition |
| **Flexibility** | Less flexible | More flexible |
| **Runtime** | Fixed at compile time | Can change at runtime |
| **Coupling** | Tight (inheritance) | Loose (composition) |
| **Use Case** | Fixed algorithm structure | Interchangeable algorithms |

## 🎯 Best Practices

1. **Make Template Method Final** - Prevent subclasses from changing algorithm structure
2. **Minimize Primitive Operations** - Keep number of abstract methods small
3. **Use Hooks Wisely** - Provide hooks for optional behavior
4. **Document Clearly** - Explain which methods to override and when
5. **Naming Convention** - Use clear names (do*, process*, etc.)
6. **Protected Access** - Make primitive operations protected, not public

## 🚀 Common Use Cases

1. **Frameworks** - Servlet lifecycle, JUnit test execution
2. **Data Processing** - Read, process, write pipelines
3. **Game Development** - Game loop (initialize, update, render)
4. **Document Generation** - Header, body, footer structure
5. **Build Systems** - Compile, link, package steps
6. **UI Components** - Paint, layout, event handling
7. **Sorting Algorithms** - Compare operation varies, sort structure fixed

## 📖 Examples in This Package

1. **BeverageDemo.java** - Coffee and tea preparation with hooks
2. **DataMiningDemo.java** - Data mining from different sources
3. **GameDemo.java** - Game template with different game types
4. **ReportGeneratorDemo.java** - Report generation with different formats

## 🔍 Key Takeaways

- Template Method defines algorithm skeleton in base class
- Subclasses implement specific steps without changing structure
- Uses inheritance to achieve code reuse
- Template method should be final to prevent structure changes
- Hooks provide optional customization points
- Essential pattern for framework design

## 📚 Further Reading

- "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
- "Head First Design Patterns" by Freeman & Freeman
- Java's AbstractList, AbstractSet use Template Method pattern

---

**Remember**: The Template Method pattern is like a recipe - the steps are fixed, but you can customize the ingredients and techniques! 👨‍🍳
