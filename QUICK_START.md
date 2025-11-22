# Quick Reference Guide

## 🚀 Quick Start

### View the Structure
```bash
cat STRUCTURE.md
```

### Compile Everything
```bash
# From project root
javac creational/singleton/*.java
javac creational/factory/*/*.java
```

### Run All Demos
```bash
# Singleton Pattern
java creational.singleton.SingletonDemo
java creational.singleton.AllSingletonTypes

# Factory Pattern
java creational.factory.notification.NotificationFactoryDemo
java creational.factory.document.DocumentFactory
java creational.factory.payment.PaymentFactoryDemo
```

### Clean Up
```bash
find . -name "*.class" -delete
```

## 📚 Learning Order

1. Read [README.md](README.md) - Overview of all patterns
2. **Singleton** - [creational/singleton/README.md](creational/singleton/README.md)
3. **Factory Method** - [creational/factory/README.md](creational/factory/README.md)
4. More patterns coming soon!

## 📁 Project Structure

```
design-pattern/
├── README.md              # Main overview
├── STRUCTURE.md           # Detailed structure
├── QUICK_START.md         # This file
│
├── creational/
│   ├── singleton/         # ✅ Completed
│   │   ├── README.md
│   │   ├── DatabaseConnection.java
│   │   ├── ConfigurationManager.java
│   │   ├── AllSingletonTypes.java
│   │   └── SingletonDemo.java
│   │
│   └── factory/           # ✅ Completed
│       ├── README.md
│       ├── COMPARISON.md
│       ├── notification/
│       │   └── NotificationFactoryDemo.java
│       ├── document/
│       │   └── DocumentFactory.java
│       └── payment/
│           └── PaymentFactoryDemo.java
│
├── structural/            # 🔜 Coming Soon
└── behavioral/            # 🔜 Coming Soon
```

## 🎯 Pattern Summary

### Singleton Pattern
**Purpose**: Ensure only one instance of a class exists  
**Use Case**: Database connections, configuration managers, loggers  
**Example**: `DatabaseConnection.getInstance()`

### Factory Method Pattern
**Purpose**: Create objects without specifying exact class  
**Use Case**: Creating different types of notifications, documents, payments  
**Example**: `NotificationFactory.createNotification(EMAIL)`

## 💡 Tips

- Start with theory (README.md files)
- Run the demos to see patterns in action
- Try modifying examples to experiment
- Each pattern folder is self-contained
- All examples use real-world scenarios

## 🔗 Useful Commands

```bash
# Find all Java files
find . -name "*.java"

# Count lines of code
find . -name "*.java" -exec wc -l {} + | tail -1

# Search for a pattern
grep -r "Singleton" --include="*.java"

# View file tree (if tree is installed)
tree creational/
```

## ✅ Completed Patterns

- [x] Singleton (6 implementations)
- [x] Factory Method (3 examples)

## 📝 Next Steps

Choose your next pattern to learn:
- **Strategy Pattern** - Interchangeable algorithms
- **Observer Pattern** - Event notifications
- **Builder Pattern** - Complex object construction
- **Decorator Pattern** - Add functionality dynamically

---

**Happy Learning!** 🎓
