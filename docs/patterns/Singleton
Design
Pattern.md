# Singleton Design Pattern

## Overview

The Singleton pattern ensures that a class has only one instance throughout the application and provides a global point of access to that instance.

## Problem Statement

Sometimes you need exactly one instance of a class:
- Multiple instances would waste resources (e.g., database connections)
- Multiple instances could cause inconsistent state
- You need centralized control over a resource
- Creating multiple instances doesn't make logical sense

## Solution

The Singleton pattern achieves this by:
1. Making the constructor private (prevents direct instantiation)
2. Creating a static method that returns the single instance
3. Storing the instance as a static variable
4. Lazily or eagerly initializing the instance

## Implementation Types

### 1. Eager Initialization
```java
public class Singleton {
    private static final Singleton instance = new Singleton();

    private Singleton() {}

    public static Singleton getInstance() {
        return instance;
    }
}
```

### 2. Lazy Initialization (Not Thread-Safe)
```java
public class Singleton {
    private static Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

### 3. Thread-Safe Singleton (Double-Checked Locking)
```java
public class Singleton {
    private static volatile Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
```

### 4. Bill Pugh Singleton (Best Practice)
```java
public class Singleton {
    private Singleton() {}

    private static class SingletonHelper {
        private static final Singleton INSTANCE = new Singleton();
    }

    public static Singleton getInstance() {
        return SingletonHelper.INSTANCE;
    }
}
```

### 5. Enum Singleton (Most Secure)
```java
public enum Singleton {
    INSTANCE;

    public void doSomething() {
        // Your code here
    }
}
```

## When to Use

- Configuration management (single config object)
- Database connection pools
- Logger classes
- Cache management
- Thread pools
- File managers
- Device drivers

## Benefits

1. **Controlled Access** - Single point of access to the instance
2. **Lazy Loading** - Instance created only when needed (in lazy versions)
3. **Global Access** - Available throughout the application
4. **Memory Efficient** - Only one instance exists

## Drawbacks

1. **Global State** - Can make testing difficult
2. **Hidden Dependencies** - Classes depend on global state
3. **Tight Coupling** - Hard to replace with mock objects
4. **Violates Single Responsibility** - Manages its own lifecycle

## Real-World Use Cases

- **Runtime Environment** - `java.lang.Runtime`
- **Desktop Environment** - Single instance of desktop manager
- **Print Spooler** - One queue for all print jobs
- **Application Config** - Single configuration object
- **Logger** - Single logging instance (Log4j, SLF4J)
- **Database Connection Pool** - Single pool manager

## Anti-Patterns to Avoid

1. **Don't use Singleton for everything** - Only when truly needed
2. **Be careful with multithreading** - Use proper synchronization
3. **Consider dependency injection** - More testable alternative
4. **Watch out for serialization** - Implement readResolve() method

## Testing Considerations

Singletons can be hard to test because:
- They maintain state across tests
- Hard to mock or stub
- Create hidden dependencies

**Solutions:**
- Use dependency injection instead
- Provide a way to reset the instance
- Use interfaces for better testability

## Key Takeaways

- Ensures only one instance of a class exists
- Provides global access point
- Use Bill Pugh or Enum implementation for thread safety
- Consider alternatives like dependency injection for better testability
- Most controversial pattern - use sparingly
