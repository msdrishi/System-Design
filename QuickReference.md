# Design Patterns Quick Reference

## SOLID Principles

| Principle | Description | Key Benefit |
|-----------|-------------|-------------|
| **S** - Single Responsibility | A class should have only one reason to change | High Cohesion |
| **O** - Open/Closed | Open for extension, closed for modification | Easy to extend |
| **L** - Liskov Substitution | Subclasses should be substitutable for their base classes | Proper inheritance |
| **I** - Interface Segregation | Don't force clients to depend on unused methods | Clean interfaces |
| **D** - Dependency Inversion | Depend on abstractions, not concretions | Loose coupling |

## Design Patterns

| Pattern | Purpose | Use Case |
|---------|---------|----------|
| **Singleton** | One instance | DB connection, Logger |
| **Factory** | Object creation | Vehicle types, Payment methods |
| **Builder** | Complex objects | User with many fields |
| **Adapter** | Interface conversion | Legacy system integration |
| **Decorator** | Add behavior | Coffee with add-ons |
| **Observer** | Event notification | Stock price updates |
| **Strategy** | Interchangeable algorithms | Sorting, Payment methods |

## System Design Examples

- **Parking Lot System** - Vehicle parking with different spot types
- **Library Management** - Book borrowing and member management  
- **ATM System** - Banking operations with card authentication

## Concurrency Patterns

- **Producer-Consumer** - Thread-safe queue operations
- **Thread-Safe Singleton** - Double-checked locking pattern

## Files Structure

```
Design Patterns/
├── SOLID Principles/
│   ├── SingleResponsibilityPrinciple.java
│   ├── OpenClosedPrinciple.java
│   ├── LiskovSubstitutionPrinciple.java
│   ├── InterfaceSegregationPrinciple.java
│   └── DependencyInversionPrinciple.java
├── Creational Patterns/
│   ├── SingletonPattern.java
│   ├── FactoryPattern.java
│   └── BuilderPattern.java
├── Structural Patterns/
│   ├── AdapterPattern.java
│   └── DecoratorPattern.java
├── Behavioral Patterns/
│   ├── ObserverPattern.java
│   └── StrategyPattern.java
├── System Design Examples/
│   ├── ParkingLotSystem.java
│   ├── LibraryManagementSystem.java
│   └── ATMSystem.java
└── Concurrency Patterns/
    ├── ProducerConsumerPattern.java
    └── ThreadSafeSingletonPattern.java
```

Each file contains:
- Clear comments explaining the pattern
- Simple, clean examples
- Runnable main methods for testing
- Both bad and good examples where applicable