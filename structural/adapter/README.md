# Adapter Pattern

## 📚 Overview

The **Adapter Pattern** is a structural design pattern that allows objects with incompatible interfaces to collaborate. It acts as a bridge between two incompatible interfaces by wrapping an existing class with a new interface.

## 🎯 Intent

- Convert the interface of a class into another interface clients expect
- Allow classes to work together that couldn't otherwise because of incompatible interfaces
- Provide a wrapper with the desired interface

## 🏗️ Structure

```
┌─────────────┐
│   Client    │
└──────┬──────┘
       │ uses
       ▼
┌─────────────┐
│   Target    │ (Interface)
│  Interface  │
└──────▲──────┘
       │
       │ implements
┌──────┴──────┐
│   Adapter   │──────► ┌─────────────┐
└─────────────┘ wraps  │  Adaptee    │
                       │ (Existing)  │
                       └─────────────┘
```

## 🔑 Key Components

1. **Target** - The interface that the client expects
2. **Adapter** - Converts the interface of Adaptee to Target interface
3. **Adaptee** - The existing class with incompatible interface
4. **Client** - Collaborates with objects conforming to Target interface

## 📝 Types of Adapters

### 1. Object Adapter (Composition)
- Uses composition to wrap the adaptee
- More flexible (can adapt multiple adaptees)
- Recommended approach in Java

### 2. Class Adapter (Inheritance)
- Uses multiple inheritance to adapt interfaces
- Not possible in Java (single inheritance)
- Common in C++

## ✅ When to Use

Use the Adapter pattern when:

- You want to use an existing class with an incompatible interface
- You need to create a reusable class that cooperates with unrelated classes
- You need to use several existing subclasses but it's impractical to adapt their interface by subclassing
- You're integrating third-party libraries with incompatible interfaces
- You're working with legacy code that can't be modified

## ❌ When Not to Use

Avoid the Adapter pattern when:

- You can modify the source code of the incompatible class
- The adaptation is too complex and creates confusion
- You're just starting a new project (design interfaces properly from the start)

## 💡 Real-World Analogies

1. **Power Adapter** - Converts one country's electrical outlet to another
2. **Card Reader** - Adapts memory card interface to USB
3. **Language Translator** - Adapts one language to another
4. **Media Player** - Adapts different audio formats to a common interface

## 🎨 Implementation Examples

### Example 1: Media Player Adapter
```java
// Target interface
interface MediaPlayer {
    void play(String audioType, String fileName);
}

// Adaptee - Advanced player
interface AdvancedMediaPlayer {
    void playVlc(String fileName);
    void playMp4(String fileName);
}

// Adapter
class MediaAdapter implements MediaPlayer {
    AdvancedMediaPlayer advancedPlayer;
    
    public MediaAdapter(String audioType) {
        if (audioType.equals("vlc")) {
            advancedPlayer = new VlcPlayer();
        } else if (audioType.equals("mp4")) {
            advancedPlayer = new Mp4Player();
        }
    }
    
    public void play(String audioType, String fileName) {
        if (audioType.equals("vlc")) {
            advancedPlayer.playVlc(fileName);
        } else if (audioType.equals("mp4")) {
            advancedPlayer.playMp4(fileName);
        }
    }
}
```

## ✨ Advantages

1. **Single Responsibility Principle** - Separates interface conversion from business logic
2. **Open/Closed Principle** - Can introduce new adapters without changing existing code
3. **Flexibility** - Can adapt multiple incompatible interfaces
4. **Reusability** - Existing classes can be reused without modification
5. **Decoupling** - Client code is decoupled from concrete classes

## ⚠️ Disadvantages

1. **Complexity** - Increases overall code complexity
2. **Performance** - Additional layer may impact performance slightly
3. **Maintenance** - More classes to maintain
4. **Over-engineering** - Can be overkill for simple conversions

## 🔄 Related Patterns

- **Bridge** - Designed up-front to let abstraction and implementation vary independently
- **Decorator** - Enhances object without changing interface
- **Proxy** - Provides same interface, controls access
- **Facade** - Simplifies interface, may adapt multiple classes

## 📊 Comparison: Adapter vs Bridge vs Facade

| Aspect | Adapter | Bridge | Facade |
|--------|---------|--------|--------|
| **Intent** | Convert interface | Separate abstraction from implementation | Simplify complex system |
| **When** | After design | During design | Any time |
| **Interfaces** | Makes incompatible interfaces work | Lets abstraction and implementation vary | Provides unified interface |
| **Complexity** | Simple wrapper | More complex structure | Hides complexity |

## 🎯 Best Practices

1. **Use Object Adapter** - Prefer composition over inheritance
2. **Keep it Simple** - Don't over-complicate the adaptation logic
3. **Document Well** - Clearly explain what's being adapted and why
4. **Consider Two-Way Adapters** - If bidirectional communication is needed
5. **Test Thoroughly** - Ensure adapter correctly translates all operations

## 🚀 Common Use Cases

1. **Legacy System Integration** - Adapt old code to new interfaces
2. **Third-Party Library Integration** - Adapt external libraries
3. **API Versioning** - Support multiple API versions
4. **Database Drivers** - JDBC adapts different databases
5. **UI Frameworks** - Adapt different UI components
6. **Payment Gateways** - Adapt different payment providers
7. **Cloud Services** - Adapt different cloud provider APIs

## 📖 Examples in This Package

1. **MediaPlayerDemo.java** - Audio/video player with format adapters
2. **PaymentGatewayDemo.java** - Payment processing with gateway adapters
3. **TemperatureAdapterDemo.java** - Temperature unit conversion
4. **DatabaseAdapterDemo.java** - Database driver adaptation

## 🔍 Key Takeaways

- Adapter makes incompatible interfaces work together
- Use composition (Object Adapter) in Java
- Essential for integrating legacy code and third-party libraries
- Promotes code reusability and flexibility
- Adds a layer of indirection (slight performance cost)

## 📚 Further Reading

- "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
- "Head First Design Patterns" by Freeman & Freeman
- Java I/O streams are excellent examples of Adapter pattern

---

**Remember**: The Adapter pattern is like a translator - it doesn't change what the adaptee does, it just makes it speak a different language that the client understands! 🔌➡️🔌
