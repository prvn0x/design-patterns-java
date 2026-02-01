# Strategy Design Pattern

## Overview

The Strategy pattern defines a family of algorithms, encapsulates each one, and makes them interchangeable. This pattern lets the algorithm vary independently from clients that use it.

## Problem Statement

When you have multiple ways to perform an operation (e.g., different payment methods, sorting algorithms, or compression techniques), hardcoding them leads to:
- Tight coupling
- Difficult maintenance
- Code duplication
- Violation of Open/Closed Principle

## Solution

The Strategy pattern solves this by:
1. Defining a common interface for all strategies
2. Implementing each algorithm as a separate concrete class
3. Allowing the client to choose the strategy at runtime

## UML Structure

```
Context
  |
  |-- uses --> Strategy (interface)
                  |
                  |-- ConcreteStrategyA
                  |-- ConcreteStrategyB
                  |-- ConcreteStrategyC
```

## Implementation Examples

### 1. Payment Processing System

Located in: `src/PaymentProcessingSystem/`

**Problem:** A system needs to support multiple payment methods (UPI, Credit Card, etc.)

**Components:**
- `PaymentStrategy` - Interface defining payment behavior
- `UPIPaymentStrategy` - Concrete strategy for UPI payments
- `CardPaymentStrategy` - Concrete strategy for card payments
- `Payment` - Context class that uses strategies

**Usage:**
```java
// Client can switch payment methods easily
Payment payment1 = new UPIPayment();
payment1.processPayment();

Payment payment2 = new CardPayment();
payment2.processPayment();
```

### 2. Vehicle Selection System

Located in: `src/VehicleSelectionSystem/`

**Problem:** Different vehicles have different driving capabilities

**Components:**
- `DriveStrategy` - Interface defining drive behavior
- `SportDriveStrategy` - High-performance driving
- `NormalDriveStrategy` - Standard driving
- `Vehicle` - Base class using drive strategy
- `SportsCar`, `PassengerVehicle` - Concrete vehicles

## When to Use

- When you have multiple algorithms for a specific task
- When you want to avoid conditional statements (if-else, switch)
- When you want to add new algorithms without modifying existing code
- When algorithms should be selected at runtime

## Benefits

1. **Open/Closed Principle** - Easy to add new strategies without modifying existing code
2. **Single Responsibility** - Each strategy is isolated in its own class
3. **Runtime Flexibility** - Can switch strategies dynamically
4. **Eliminates Conditionals** - No need for complex if-else or switch statements

## Real-World Use Cases

- **Payment Systems** - Multiple payment gateways (PayPal, Stripe, Razorpay)
- **Compression** - Different compression algorithms (ZIP, RAR, 7Z)
- **Routing** - Navigation apps with different route strategies (fastest, shortest, scenic)
- **Sorting** - Different sorting algorithms based on data size
- **Authentication** - Multiple auth methods (OAuth, JWT, Basic Auth)

## How to Run

```bash
# Navigate to the directory
cd "Strategy Design Pattern/src/PaymentProcessingSystem"

# Compile
javac *.java

# Run
java PaymentProcessingSystem.Main
```

## Key Takeaways

- Encapsulate what varies (the algorithm)
- Favor composition over inheritance
- Program to an interface, not an implementation
- Strategies are interchangeable at runtime
