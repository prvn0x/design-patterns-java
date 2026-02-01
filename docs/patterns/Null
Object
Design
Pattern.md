# Null Object Design Pattern

## Overview

The Null Object pattern provides an object that represents the absence of a value by defining a neutral "do nothing" behavior. Instead of using null references, it uses an object that implements the expected interface but performs no action, eliminating the need for null checks throughout the code.

## Problem Statement

When dealing with optional objects or missing data:
- Code is cluttered with null checks
- NullPointerExceptions are common runtime errors
- Client code must handle null cases explicitly
- Difficult to maintain and read
- Breaks the flow of business logic
- Violates Tell, Don't Ask principle

**Example:** A vehicle factory returns null for unknown vehicle types, forcing clients to check for null before using the object.

## Solution

The Null Object pattern solves this by:
1. Creating a special null object that implements the same interface
2. Null object provides default "do nothing" behavior
3. Returning null object instead of null reference
4. Eliminating null checks in client code
5. Maintaining consistent interface contracts

## UML Structure

```
Client
  |
  uses --> AbstractObject (interface)
             |
             |-- RealObject
             |     |-- operation() -> performs action
             |
             |-- NullObject
                   |-- operation() -> does nothing or returns default
```

## Implementation Example

### Vehicle Factory System

Located in: `src/`

**Problem:** A factory creates vehicles based on type. For unknown types, it returns null, forcing clients to check for null.

**Without Null Object (Bad):**
```java
Vehicle vehicle = factory.createVehicle("Truck");

// Always need null checks!
if (vehicle != null) {
    System.out.println(vehicle.getFuelTankCapacity());
    System.out.println(vehicle.getSeatingCapacity());
} else {
    System.out.println("Vehicle not found");
}
```

**With Null Object (Good):**
```java
Vehicle vehicle = factory.createVehicle("Truck");

// No null check needed!
System.out.println(vehicle.getFuelTankCapacity()); // Returns 0 for null object
System.out.println(vehicle.getSeatingCapacity());  // Returns 0 for null object
```

**Components:**

**Interface:**
- `Vehicle` - Defines vehicle behavior
  - `getFuelTankCapacity()` - Returns fuel capacity
  - `getSeatingCapacity()` - Returns seating capacity

**Real Objects:**
- `Car` - Real vehicle implementation (fuel: 50L, seats: 5)
- `Bike` - Real vehicle implementation (fuel: 15L, seats: 2)

**Null Object:**
- `NullVehicle` - Represents absence of vehicle
  - `getFuelTankCapacity()` - Returns 0
  - `getSeatingCapacity()` - Returns 0
  - Could also return null, empty string, or throw exception

**Factory:**
- `VehicleFactory` - Creates vehicles or null object
  - Returns real object for known types
  - Returns `NullVehicle` for unknown types (instead of null)

**Usage:**
```java
VehicleFactory factory = new VehicleFactory();

// Known vehicle types
Vehicle car = factory.createVehicle("Car");
System.out.println("Fuel: " + car.getFuelTankCapacity()); // 50
System.out.println("Seats: " + car.getSeatingCapacity()); // 5

Vehicle bike = factory.createVehicle("Bike");
System.out.println("Fuel: " + bike.getFuelTankCapacity()); // 15
System.out.println("Seats: " + bike.getSeatingCapacity()); // 2

// Unknown vehicle type - returns null object
Vehicle truck = factory.createVehicle("Truck");
System.out.println("Fuel: " + truck.getFuelTankCapacity()); // 0 (no NPE!)
System.out.println("Seats: " + truck.getSeatingCapacity()); // 0 (no NPE!)

// No null checks needed anywhere!
```

## When to Use

- When you want to eliminate null checks
- When null represents "do nothing" or "default behavior"
- When you want consistent interface behavior
- For collections that shouldn't contain null
- When implementing optional behavior
- To simplify client code
- When null checks clutter your code

## Benefits

1. **Eliminates NullPointerExceptions** - No null references to check
2. **Cleaner Code** - No scattered null checks
3. **Consistent Interface** - All objects respond to same methods
4. **Simplified Testing** - No need to test null cases separately
5. **Readable Code** - Business logic not obscured by null handling
6. **Fail-Safe Behavior** - Provides safe defaults
7. **Tell, Don't Ask** - Objects do their job without interrogation

## Drawbacks

1. **Hidden Bugs** - Errors might go unnoticed (silent failures)
2. **Debugging Difficulty** - Harder to trace why nothing happens
3. **Multiple Null Objects** - May need different null objects for different contexts
4. **Memory Overhead** - Additional objects created
5. **Semantic Confusion** - "Nothing" is represented as "something"

## Real-World Use Cases

- **Collections** - Empty lists/sets instead of null
- **Optional Types** - Java Optional, Scala Option, Haskell Maybe
- **Logging** - NullLogger that does nothing
- **Strategy Pattern** - Default "do nothing" strategy
- **File Systems** - /dev/null in Unix
- **User Sessions** - Anonymous user instead of null
- **Database Results** - Empty result set instead of null
- **Graphics** - Invisible shapes or null renderers
- **Command Pattern** - NoOpCommand for disabled features
- **Chain of Responsibility** - Terminal null handler

## Null Object Variants

### 1. Silent Null Object
```java
class NullVehicle implements Vehicle {
    public int getFuelTankCapacity() {
        return 0; // Returns default, does nothing
    }
}
```

### 2. Logging Null Object
```java
class NullVehicle implements Vehicle {
    public int getFuelTankCapacity() {
        System.out.println("Vehicle not found");
        return 0;
    }
}
```

### 3. Exception-Throwing Null Object
```java
class NullVehicle implements Vehicle {
    public int getFuelTankCapacity() {
        throw new VehicleNotFoundException();
    }
}
```

## Code Example

```java
// Interface
interface Vehicle {
    int getFuelTankCapacity();
    int getSeatingCapacity();
}

// Real object
class Car implements Vehicle {
    public int getFuelTankCapacity() {
        return 50;
    }

    public int getSeatingCapacity() {
        return 5;
    }
}

// Null object
class NullVehicle implements Vehicle {
    public int getFuelTankCapacity() {
        return 0; // Default behavior
    }

    public int getSeatingCapacity() {
        return 0; // Default behavior
    }
}

// Factory
class VehicleFactory {
    public Vehicle createVehicle(String type) {
        if (type.equals("Car")) {
            return new Car();
        } else if (type.equals("Bike")) {
            return new Bike();
        }
        // Return null object instead of null
        return new NullVehicle();
    }
}

// Client - no null checks needed!
public class Main {
    public static void main(String[] args) {
        VehicleFactory factory = new VehicleFactory();

        Vehicle vehicle = factory.createVehicle("Truck");

        // Safe to call without null check
        System.out.println("Fuel: " + vehicle.getFuelTankCapacity());
        System.out.println("Seats: " + vehicle.getSeatingCapacity());
    }
}
```

## How to Run

```bash
# Navigate to the directory
cd "Null Object Design Pattern/src"

# Compile all Java files
javac *.java

# Run the demo
java Main
```

## Design Guidelines

### When to Use Null Object
- Null represents "no action" or "default"
- Null checks appear frequently
- Behavior can be safely defaulted
- Clients expect consistent interface

### When NOT to Use Null Object
- Null represents an error condition
- Absence of object is significant
- Different handling needed for missing data
- Silent failures could be dangerous

## Null Object vs Optional

| Aspect | Null Object | Optional |
|--------|-------------|----------|
| Purpose | Provide default behavior | Make absence explicit |
| Null checks | Eliminated | Still needed (isPresent) |
| Behavior | Active (does nothing) | Passive (container) |
| Java support | Manual implementation | Built-in (Java 8+) |

## Modern Alternatives

### Java Optional
```java
Optional<Vehicle> vehicle = factory.createVehicle("Car");
vehicle.ifPresent(v -> System.out.println(v.getFuelTankCapacity()));
vehicle.orElse(new NullVehicle()); // Can combine with Null Object!
```

### Kotlin Null Safety
```kotlin
val vehicle: Vehicle? = factory.createVehicle("Car")
println(vehicle?.getFuelTankCapacity() ?: 0) // Elvis operator
```

### Scala Option
```scala
val vehicle: Option[Vehicle] = factory.createVehicle("Car")
vehicle.map(_.getFuelTankCapacity).getOrElse(0)
```

## Singleton Pattern Integration

```java
// Null object often implemented as singleton
class NullVehicle implements Vehicle {
    private static final NullVehicle INSTANCE = new NullVehicle();

    private NullVehicle() {}

    public static NullVehicle getInstance() {
        return INSTANCE;
    }

    public int getFuelTankCapacity() {
        return 0;
    }

    public int getSeatingCapacity() {
        return 0;
    }
}

// Factory returns singleton
class VehicleFactory {
    public Vehicle createVehicle(String type) {
        if (type.equals("Car")) {
            return new Car();
        }
        return NullVehicle.getInstance(); // Reuse same instance
    }
}
```

## Related Patterns

- **Strategy Pattern** - Null object can be a default strategy
- **Factory Pattern** - Creates null objects instead of returning null
- **Singleton Pattern** - Null object often implemented as singleton
- **Special Case Pattern** - Null object is a special case
- **Proxy Pattern** - Similar structure, different intent

## Testing with Null Objects

```java
@Test
public void testUnknownVehicle() {
    VehicleFactory factory = new VehicleFactory();
    Vehicle vehicle = factory.createVehicle("Unknown");

    // No null check needed in test
    assertEquals(0, vehicle.getFuelTankCapacity());
    assertEquals(0, vehicle.getSeatingCapacity());
}
```

## Key Takeaways

- Replaces null references with objects that do nothing
- Eliminates null checks throughout codebase
- Provides safe default behavior
- Makes code cleaner and more readable
- Reduces NullPointerException risk
- Think "absence as a presence"
- Perfect for "optional" behavior that has sensible defaults
- Use when null means "do nothing" not "error"
- Can be combined with Optional for best results
- Remember: Silence can be golden or dangerous - choose wisely
- Null Object represents "nothing" as "something that does nothing"
