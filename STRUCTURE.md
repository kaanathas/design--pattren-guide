# Project Structure

This document describes the organized folder structure of the Design Patterns learning project.

## Directory Layout

```
design-pattern/
├── README.md                          # Main guide and overview
│
├── creational/                        # Creational Patterns
│   │
│   ├── singleton/                     # Singleton Pattern
│   │   ├── README.md                  # Theory and explanation
│   │   ├── DatabaseConnection.java   # Bill Pugh implementation
│   │   ├── ConfigurationManager.java # Enum implementation
│   │   ├── AllSingletonTypes.java    # All 6 implementation types
│   │   └── SingletonDemo.java        # Interactive demo
│   │
│   └── factory/                       # Factory Method Pattern
│       ├── README.md                  # Theory and explanation
│       ├── COMPARISON.md              # Simple Factory vs Factory Method
│       │
│       ├── notification/              # Example 1: Notification System
│       │   └── NotificationFactoryDemo.java
│       │       - Simple Factory pattern
│       │       - Email, SMS, Push, Slack notifications
│       │       - User registration flow
│       │
│       ├── document/                  # Example 2: Document Management
│       │   └── DocumentFactory.java
│       │       - True Factory Method pattern
│       │       - PDF, Word, Excel documents
│       │       - Polymorphic usage
│       │
│       └── payment/                   # Example 3: Payment Processing
│           └── PaymentFactoryDemo.java
│               - Parameterized factory
│               - Credit Card, PayPal, Crypto, Bank Transfer
│               - E-commerce checkout simulation
│
├── structural/                        # Structural Patterns (Coming Soon)
│   ├── adapter/
│   ├── decorator/
│   ├── facade/
│   └── ...
│
└── behavioral/                        # Behavioral Patterns (Coming Soon)
    ├── strategy/
    ├── observer/
    ├── command/
    └── ...
```

## Package Structure

All Java files follow proper package naming conventions:

- **Singleton**: `creational.singleton`
- **Factory - Notification**: `creational.factory.notification`
- **Factory - Document**: `creational.factory.document`
- **Factory - Payment**: `creational.factory.payment`

## How to Compile and Run

### Compile All Files

From the project root directory:

```bash
# Compile Singleton examples
javac creational/singleton/*.java

# Compile Factory examples
javac creational/factory/notification/*.java
javac creational/factory/document/*.java
javac creational/factory/payment/*.java
```

### Run Demos

```bash
# Singleton demos
java creational.singleton.SingletonDemo
java creational.singleton.AllSingletonTypes

# Factory demos
java creational.factory.notification.NotificationFactoryDemo
java creational.factory.document.DocumentFactory
java creational.factory.payment.PaymentFactoryDemo
```

## Clean Compiled Files

```bash
# Remove all .class files
find . -name "*.class" -type f -delete
```

## Learning Path

1. **Start Here**: Read the main [README.md](../README.md)
2. **Singleton Pattern**: Go to `creational/singleton/`
3. **Factory Pattern**: Go to `creational/factory/`
4. **Next Patterns**: Coming soon!

## File Naming Conventions

- **README.md**: Theory, explanation, when to use
- **COMPARISON.md**: Comparisons between related patterns
- **[PatternName].java**: Main implementation
- **[PatternName]Demo.java**: Demonstration and examples

## Notes

- Each pattern has its own directory with theory and examples
- Examples are self-contained (all classes in one file for simplicity)
- Each example can be compiled and run independently
- Documentation includes real-world use cases and best practices
