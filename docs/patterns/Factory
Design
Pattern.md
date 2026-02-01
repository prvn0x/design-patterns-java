# Factory Design Pattern

## Overview

The Factory pattern is a creational design pattern that provides an interface for creating objects without specifying their exact classes. It delegates the instantiation logic to subclasses or factory methods.

## Problem Statement

Creating objects directly using `new` keyword leads to:
- Tight coupling between client code and concrete classes
- Difficulty in managing object creation logic
- Hard to extend or modify object creation
- Violation of Open/Closed Principle

## Solution

The Factory pattern solves this by:
1. Defining an interface for creating objects
2. Letting subclasses decide which class to instantiate
3. Encapsulating object creation logic in one place
4. Client code depends on abstractions, not concrete classes

## UML Structure

```
Creator (Factory)
  |-- factoryMethod()
  |
  |-- ConcreteCreatorA
  |-- ConcreteCreatorB
       |
       creates --> Product (interface)
                     |
                     |-- ConcreteProductA
                     |-- ConcreteProductB
```

## Types of Factory Patterns

### 1. Simple Factory
- Single factory class with methods to create objects
- Not a formal design pattern, but commonly used

### 2. Factory Method
- Defines interface for creating objects
- Subclasses decide which class to instantiate

### 3. Abstract Factory
- Creates families of related objects
- See [Abstract Factory Pattern](../Abstract%20Factory%20Pattern) for details

## When to Use

- When you don't know the exact types of objects needed at compile time
- When object creation is complex or requires specific logic
- When you want to centralize object creation
- When you need to add new types without modifying existing code
- When you want to enforce consistent object creation

## Benefits

1. **Loose Coupling** - Client code doesn't depend on concrete classes
2. **Single Responsibility** - Object creation logic is centralized
3. **Open/Closed Principle** - Easy to add new product types
4. **Code Reusability** - Creation logic is reused across application
5. **Flexibility** - Easy to change which objects are created

## Real-World Use Cases

- **Database Connections** - Creating different database connections (MySQL, PostgreSQL, MongoDB)
- **Document Generators** - Creating different document types (PDF, Word, Excel)
- **UI Components** - Creating platform-specific UI elements (Windows, Mac, Linux)
- **Logistics** - Creating different transport types (Truck, Ship, Plane)
- **Payment Processing** - Creating different payment processors (Stripe, PayPal, Square)
- **Notification Systems** - Creating different notification types (Email, SMS, Push)

## Code Example

```java
// Product interface
interface Vehicle {
    void drive();
}

// Concrete products
class Car implements Vehicle {
    public void drive() {
        System.out.println("Driving a car");
    }
}

class Bike implements Vehicle {
    public void drive() {
        System.out.println("Riding a bike");
    }
}

// Factory
class VehicleFactory {
    public static Vehicle createVehicle(String type) {
        if (type.equals("car")) {
            return new Car();
        } else if (type.equals("bike")) {
            return new Bike();
        }
        return null;
    }
}

// Usage
Vehicle vehicle = VehicleFactory.createVehicle("car");
vehicle.drive(); // Output: Driving a car
```

## How to Run

```bash
# Navigate to the directory
cd "Factory Design Pattern/src"

# Compile
javac *.java

# Run
java Main
```

## Comparison with Other Patterns

| Pattern | Purpose |
|---------|---------|
| Factory Method | Creates objects through inheritance |
| Abstract Factory | Creates families of related objects |
| Builder | Constructs complex objects step by step |
| Prototype | Creates objects by cloning |

## Key Takeaways

- Encapsulate object creation
- Program to interface, not implementation
- Client code is decoupled from concrete classes
- Makes code more flexible and maintainable
- One of the most commonly used design patterns in software development
