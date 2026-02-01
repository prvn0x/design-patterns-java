# Observer Design Pattern

## Overview

The Observer pattern defines a one-to-many dependency between objects. When one object (the subject) changes state, all its dependents (observers) are notified and updated automatically.

## Problem Statement

When you need to maintain consistency between related objects without making them tightly coupled:
- Multiple objects need to be updated when one object changes
- You don't know in advance how many objects need to be notified
- You want to avoid tight coupling between the subject and observers

## Solution

The Observer pattern provides:
1. A **Subject** that maintains a list of observers
2. **Observers** that register themselves with the subject
3. Automatic notification when the subject's state changes
4. Loose coupling between subject and observers

## UML Structure

```
Subject (Observable)
  |-- attach(Observer)
  |-- detach(Observer)
  |-- notify()
  |
  |<-- Observer (interface)
         |-- update()
         |
         |-- ConcreteObserver1
         |-- ConcreteObserver2
```

## Implementation Example

### Weather Station Notification System

Located in: `src/WeatherStationNotification/`

**Problem:** A weather station needs to notify multiple displays (mobile, TV, desktop) when temperature changes.

**Components:**
- `Observable` - Interface for the subject (weather station)
- `Observer` - Interface for observers (displays)
- `TemperatureImpl` - Concrete subject that tracks temperature
- `MobileObserverImpl` - Concrete observer for mobile devices

**Flow:**
1. Observers register with the Observable (weather station)
2. When temperature changes, Observable notifies all registered observers
3. Each observer receives the update and displays new temperature

## When to Use

- When a change to one object requires updating others
- When you don't know how many objects need to be notified
- When you want loose coupling between components
- For implementing event handling systems
- For pub-sub (publish-subscribe) architectures

## Benefits

1. **Loose Coupling** - Subject and observers are loosely coupled
2. **Dynamic Relationships** - Observers can be added/removed at runtime
3. **Broadcast Communication** - One-to-many notification
4. **Open/Closed Principle** - Add new observers without modifying subject

## Real-World Use Cases

- **Event Systems** - GUI event handling (button clicks, mouse movements)
- **News Feeds** - Social media notifications (Twitter, Facebook)
- **Stock Market** - Price updates to multiple traders
- **Weather Apps** - Temperature updates to multiple displays
- **MVC Architecture** - Model notifies views of data changes
- **Message Queues** - Kafka, RabbitMQ pub-sub systems

## Code Example

```java
// Create subject (weather station)
Observable weatherStation = new TemperatureImpl();

// Create and register observers
Observer mobileDisplay = new MobileObserverImpl();
Observer tvDisplay = new TVObserverImpl();

weatherStation.attach(mobileDisplay);
weatherStation.attach(tvDisplay);

// When temperature changes, all observers get notified
weatherStation.setTemperature(25.5);
```

## How to Run

```bash
# Navigate to the directory
cd "Observer Design Pattern/src/WeatherStationNotification"

# Compile
javac *.java

# Run
java WeatherStationNotification.Main
```

## Related Patterns

- **Mediator Pattern** - Similar but centralizes communication
- **Pub-Sub Pattern** - Event-driven variant with a message broker

## Key Takeaways

- Defines one-to-many dependency
- Subject maintains list of observers
- Observers are notified automatically on state changes
- Essential for event-driven programming
- Core pattern in reactive programming (RxJava, ReactiveX)
