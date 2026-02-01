# Liskov Substitution Principle (LSP)

## Overview

The Liskov Substitution Principle (LSP) is one of the five SOLID principles of object-oriented design. It states that objects of a superclass should be replaceable with objects of a subclass without breaking the application. In other words, a subclass should enhance, not replace, the behavior of its parent class.

## Principle Statement

**"If S is a subtype of T, then objects of type T may be replaced with objects of type S without altering the correctness of the program."**

- Formulated by Barbara Liskov in 1987
- Part of SOLID principles (the "L")
- Foundation for polymorphism
- Ensures inheritance is used correctly

## Problem Statement

When inheritance is misused:
- Subclasses break contracts established by parent classes
- Replacing parent with child causes unexpected behavior
- Code becomes fragile and error-prone
- Violates expectations of polymorphism
- Difficult to extend and maintain

**Example:** Making `Bicycle` inherit from `Vehicle` with `hasEngine()` method forces `Bicycle` to lie about having an engine or throw exceptions.

## Solution

The LSP guides proper inheritance by:
1. Subclasses must honor parent class contracts
2. Subclasses can only strengthen preconditions, not weaken them
3. Subclasses can only weaken postconditions, not strengthen them
4. Invariants of parent class must be preserved
5. Design hierarchies based on behavior, not just data

## LSP Rules

### 1. Method Signature Rules
- Subclass method parameters should be contravariant
- Subclass method return types should be covariant
- Subclass should not throw new checked exceptions

### 2. Behavioral Rules
- Preconditions cannot be strengthened
- Postconditions cannot be weakened
- Invariants must be preserved
- History constraint must be respected

## Implementation Example

### Vehicle Hierarchy Design

Located in: `src/VehicleHierarchyDesign/`

**Problem:** A naive vehicle hierarchy makes all vehicles inherit engine-related methods, but bicycles don't have engines.

**Bad Design (LSP Violation):**
```java
class Vehicle {
    int getWheels();
    boolean hasEngine(); // Problem: not all vehicles have engines!
}

class Car extends Vehicle {
    boolean hasEngine() { return true; } // OK
}

class Bicycle extends Vehicle {
    boolean hasEngine() { return false; } // Violates LSP!
    // Or throws exception - even worse!
}
```

**Good Design (LSP Compliant):**

**Components:**

**Base Abstraction:**
- `Vehicle` - Base class with common behavior
  - `getWheels()` - All vehicles have wheels

**Specialized Interface:**
- `VehicleEngine` - Interface for engine capabilities
  - `hasEngine()` - Only for vehicles with engines

**Concrete Classes:**
- `Car extends Vehicle implements VehicleEngine` - Has engine
- `Motorcycle extends Vehicle implements VehicleEngine` - Has engine
- `Bicycle extends Vehicle` - No engine, doesn't implement VehicleEngine

**Corrected Architecture:**
```
        Vehicle
       (abstract)
      |-- getWheels()
           |
           |-- Bicycle
           |     |-- getWheels() -> 2
           |
           |-- Car (implements VehicleEngine)
           |     |-- getWheels() -> 4
           |     |-- hasEngine() -> true
           |
           |-- Motorcycle (implements VehicleEngine)
                 |-- getWheels() -> 2
                 |-- hasEngine() -> true

    VehicleEngine
     (interface)
     |-- hasEngine()
```

**Usage:**
```java
// All vehicles can report wheels
List<Vehicle> vehicles = Arrays.asList(
    new Car(),
    new Bicycle(),
    new Motorcycle()
);

for (Vehicle vehicle : vehicles) {
    System.out.println(vehicle.getWheels()); // Works for all
}

// Only engine vehicles have engine methods
List<VehicleEngine> engineVehicles = Arrays.asList(
    new Car(),
    new Motorcycle()
    // Bicycle not included - doesn't have engine
);

for (VehicleEngine vehicle : engineVehicles) {
    System.out.println(vehicle.hasEngine()); // Safe, all have engines
}
```

## When to Apply LSP

- When designing class hierarchies
- Before using inheritance
- When creating subclasses
- During code reviews
- When experiencing brittle inheritance structures
- To ensure polymorphism works correctly

## Benefits

1. **Robust Inheritance** - Hierarchies work as expected
2. **Safe Polymorphism** - Can substitute child for parent safely
3. **Better Design** - Forces thinking about contracts
4. **Maintainable Code** - Clear expectations for subclasses
5. **Reduced Bugs** - Prevents unexpected behavior
6. **Flexible Extensions** - New subclasses integrate smoothly

## LSP Violations - Common Mistakes

### 1. Throwing Unexpected Exceptions
```java
class Bird {
    void fly() { /* flying logic */ }
}

class Penguin extends Bird {
    void fly() {
        throw new UnsupportedOperationException(); // LSP violation!
    }
}
```

### 2. Strengthening Preconditions
```java
class Rectangle {
    void setWidth(int width) { /* accepts any positive width */ }
}

class Square extends Rectangle {
    void setWidth(int width) {
        if (width != height) throw new Exception(); // Stronger precondition!
    }
}
```

### 3. Weakening Postconditions
```java
class Account {
    void withdraw(int amount) { /* guarantees balance >= 0 */ }
}

class PremiumAccount extends Account {
    void withdraw(int amount) { /* allows negative balance */ } // Weaker postcondition!
}
```

### 4. Changing Invariants
```java
class Stack {
    // Invariant: Last In, First Out
}

class PriorityStack extends Stack {
    // Changes to priority-based ordering - breaks invariant!
}
```

## Real-World Examples

### LSP Compliant
- **Collections Framework** - ArrayList can replace List
- **Stream API** - All streams follow same contracts
- **JDBC Drivers** - Any driver can replace another
- **Servlet API** - HttpServlet implementations are interchangeable

### LSP Violations
- **Rectangle-Square Problem** - Classic example of violation
- **Bird-Penguin Problem** - Penguins can't fly
- **Account Types** - Different withdrawal rules
- **File Systems** - Read-only vs read-write files

## Code Example

```java
// Base class with core functionality
abstract class Vehicle {
    int getWheels() {
        return 0;
    }
}

// Specialized interface for engine vehicles
interface VehicleEngine {
    boolean hasEngine();
}

// LSP Compliant: Bicycle only has wheels
class Bicycle extends Vehicle {
    int getWheels() {
        return 2;
    }
    // No engine method - doesn't claim to have one
}

// LSP Compliant: Car has wheels and engine
class Car extends Vehicle implements VehicleEngine {
    int getWheels() {
        return 4;
    }

    public boolean hasEngine() {
        return true;
    }
}

// LSP Compliant: Motorcycle has wheels and engine
class Motorcycle extends Vehicle implements VehicleEngine {
    int getWheels() {
        return 2;
    }

    public boolean hasEngine() {
        return true;
    }
}

// Usage - All substitutions work correctly
public class Main {
    public static void main(String[] args) {
        // Can use all vehicles polymorphically
        List<Vehicle> vehicleList = Arrays.asList(
            new Car(),
            new Bicycle(),
            new Motorcycle()
        );

        // Safe - all vehicles have wheels
        for (Vehicle vehicle : vehicleList) {
            System.out.println(vehicle.getWheels());
        }

        // Safe - only engine vehicles in this list
        List<VehicleEngine> engineVehicles = Arrays.asList(
            new Car(),
            new Motorcycle()
        );

        for (VehicleEngine vehicle : engineVehicles) {
            System.out.println(vehicle.hasEngine());
        }
    }
}
```

## How to Run

```bash
# Navigate to the directory
cd "Liskov Substitution Principle/src/VehicleHierarchyDesign"

# Compile all Java files
javac *.java

# Run the demo
java VehicleHierarchyDesign.Main
```

## Testing for LSP Compliance

### Unit Test Approach
```java
@Test
public void testVehicleSubstitution() {
    Vehicle car = new Car();
    Vehicle bicycle = new Bicycle();

    // Should work for all Vehicle subtypes
    assertNotNull(car.getWheels());
    assertNotNull(bicycle.getWheels());
}
```

### Design by Contract
- Use assertions to verify preconditions
- Use assertions to verify postconditions
- Document invariants clearly

## Fixing LSP Violations

### Strategy 1: Use Composition
```java
// Instead of inheritance, use composition
class Car {
    private Engine engine;
    private Wheels wheels;
}

class Bicycle {
    private Wheels wheels;
    // No engine - doesn't have one
}
```

### Strategy 2: Separate Interfaces
```java
// Split capabilities into focused interfaces
interface Wheeled {
    int getWheels();
}

interface Motorized {
    boolean hasEngine();
}

class Car implements Wheeled, Motorized { }
class Bicycle implements Wheeled { }
```

### Strategy 3: Redesign Hierarchy
```java
// Base class only contains truly common behavior
abstract class Vehicle {
    abstract int getWheels();
}

// Separate hierarchies for engine vehicles
abstract class MotorVehicle extends Vehicle {
    abstract boolean hasEngine();
}
```

## Related SOLID Principles

- **Single Responsibility** - Classes have one reason to change
- **Open/Closed** - Open for extension, closed for modification
- **Liskov Substitution** - Subtypes must be substitutable
- **Interface Segregation** - Many specific interfaces over one general
- **Dependency Inversion** - Depend on abstractions, not concretions

## Design Guidelines

1. **Favor Composition Over Inheritance** - Reduces LSP violations
2. **Design by Contract** - Explicitly document expectations
3. **Use Interfaces** - For capability-based design
4. **Test Substitutability** - Verify subclasses work as parents
5. **Think Behavioral Compatibility** - Not just structural
6. **Follow "Is-A" Test** - But behaviorally, not just semantically

## Key Takeaways

- Subclasses must be substitutable for their parent classes
- Inheritance should extend behavior, not change it
- Violations lead to fragile, error-prone code
- Essential for correct polymorphism
- Part of the SOLID foundation
- Think "behavioral compatibility" not just "structural compatibility"
- When in doubt, use composition over inheritance
- LSP ensures "is-a" relationship is behaviorally correct
- Testing substitutability is crucial
- Remember: A square is NOT a rectangle (in programming!)
- Design hierarchies based on what things DO, not what they ARE
