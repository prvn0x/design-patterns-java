# Chain of Responsibility Design Pattern

## Overview

The Chain of Responsibility pattern passes a request along a chain of handlers. Each handler decides either to process the request or to pass it to the next handler in the chain. This decouples the sender of a request from its receivers.

## Problem Statement

When you need to process requests through multiple handlers:
- Tight coupling between sender and receiver
- Multiple handlers need to process the same request
- Handler selection logic is scattered throughout code
- Adding/removing handlers requires code changes
- No flexibility in the order of processing

**Example:** In a logging system, different log levels (INFO, DEBUG, ERROR) need different handling, but determining which handler to use creates complex if-else chains.

## Solution

The Chain of Responsibility pattern solves this by:
1. Creating a chain of handler objects
2. Each handler has a reference to the next handler
3. Request is passed along the chain until handled
4. Handlers can choose to process or pass the request

## UML Structure

```
Client --> Handler (abstract/interface)
             |-- handleRequest()
             |-- nextHandler
             |
             |-- ConcreteHandler1
             |-- ConcreteHandler2
             |-- ConcreteHandler3

Request flows: Handler1 -> Handler2 -> Handler3
```

## Implementation Examples

### 1. Logging System

Located in: `src/LoggingSystem/`

**Problem:** Different log levels need different handling mechanisms. Hard-coding which logger handles which level creates maintenance issues.

**Components:**
- `LogProcessor` - Abstract base class defining the chain structure
- `InfoLogProcessor` - Handles INFO level logs
- `DebugLogProcessor` - Handles DEBUG level logs
- `ErrorLogProcessor` - Handles ERROR level logs

**Flow:**
```
Log Request --> InfoLogProcessor --> DebugLogProcessor --> ErrorLogProcessor
                     |                      |                      |
                 Check Level           Check Level           Check Level
                 Process/Pass          Process/Pass          Process/Pass
```

**Usage:**
```java
// Create chain: Info -> Debug -> Error
LogProcessor logChain = new InfoLogProcessor(
    new DebugLogProcessor(
        new ErrorLogProcessor(null)
    )
);

// All requests go through the chain
logChain.log(LogProcessor.INFO, "Information message");
logChain.log(LogProcessor.DEBUG, "Debug message");
logChain.log(LogProcessor.ERROR, "Error message");
```

### 2. Cash Withdrawal System

Located in: `src/CashWithdrawal/`

**Problem:** ATM needs to dispense cash using different denominations. Each handler dispenses what it can and passes the remainder.

**Components:**
- `CurrencyHandler` - Abstract handler for currency dispensing
- `TwoThousandHandler` - Dispenses 2000 rupee notes
- `FiveHundredHandler` - Dispenses 500 rupee notes
- `HundredHandler` - Dispenses 100 rupee notes

**Chain Structure:**
```
Withdrawal Request
    |
    v
2000 Handler --> 500 Handler --> 100 Handler
    |               |                |
Dispense 2000s  Dispense 500s    Dispense 100s
Pass Remainder  Pass Remainder   Complete
```

## When to Use

- When multiple objects can handle a request, but handler is unknown
- When you want to issue a request without specifying receiver
- When the set of handlers should be dynamic
- When you want to decouple sender from receivers
- For implementing pipeline processing
- For implementing middleware or filter chains
- When order of processing matters

## Benefits

1. **Reduced Coupling** - Sender doesn't need to know which handler will process request
2. **Flexibility** - Can add/remove handlers dynamically
3. **Single Responsibility** - Each handler focuses on specific processing
4. **Open/Closed Principle** - Can add new handlers without modifying existing code
5. **Dynamic Chain** - Can rearrange handler order at runtime
6. **Request Enrichment** - Each handler can add context to request

## Drawbacks

1. **No Guarantee** - Request might not be handled if chain ends
2. **Performance** - May traverse entire chain before finding handler
3. **Debugging Difficulty** - Hard to trace request flow through chain
4. **Chain Misconfiguration** - Broken links can cause issues

## Real-World Use Cases

- **Logging Frameworks** - Log4j, SLF4J with different log levels
- **Event Handling** - GUI event propagation (click events bubble up DOM)
- **Middleware Chains** - Express.js, Spring MVC filter chains
- **Authentication** - Multi-factor authentication with fallback methods
- **Exception Handling** - Try-catch blocks with multiple exception handlers
- **Approval Systems** - Expense approval (Manager -> Director -> VP)
- **Request Filtering** - Web filters (authentication, logging, compression)
- **ATM Machines** - Dispensing cash with multiple denominations
- **Customer Support** - Ticket escalation (L1 -> L2 -> L3)

## Variations

### Pure Chain
- Each handler either processes the request completely or passes it
- Only one handler processes the request

### Impure Chain
- Multiple handlers can process the same request
- Request continues through chain regardless

## Code Example

```java
// Handler abstract class
abstract class LogProcessor {
    public static int INFO = 1;
    public static int DEBUG = 2;
    public static int ERROR = 3;

    LogProcessor nextProcessor;

    LogProcessor(LogProcessor nextProcessor) {
        this.nextProcessor = nextProcessor;
    }

    public void log(int logLevel, String message) {
        if (nextProcessor != null) {
            nextProcessor.log(logLevel, message);
        }
    }
}

// Concrete handlers
class InfoLogProcessor extends LogProcessor {
    InfoLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
    }

    public void log(int logLevel, String message) {
        if (logLevel == INFO) {
            System.out.println("INFO: " + message);
        } else {
            super.log(logLevel, message);
        }
    }
}

class ErrorLogProcessor extends LogProcessor {
    ErrorLogProcessor(LogProcessor nextProcessor) {
        super(nextProcessor);
    }

    public void log(int logLevel, String message) {
        if (logLevel == ERROR) {
            System.out.println("ERROR: " + message);
        } else {
            super.log(logLevel, message);
        }
    }
}
```

## How to Run

```bash
# Navigate to the directory
cd "Chain of Responsibility Design Pattern/src/LoggingSystem"

# Compile all Java files
javac *.java

# Run the logging demo
java LoggingSystem.Main

# Or run the cash withdrawal demo
cd ../CashWithdrawal
javac *.java
java CashWithdrawal.Main
```

## Related Patterns

- **Decorator Pattern** - Similar chain structure but different intent
- **Command Pattern** - Can use chain to determine command executor
- **Composite Pattern** - Can use chain for traversing hierarchy

## Key Takeaways

- Decouples sender from receivers
- Creates a chain of processing objects
- Request propagates until handled
- Handlers can be added/removed dynamically
- Essential for building flexible processing pipelines
- Common in middleware and filter architectures
- Remember: Chain of Responsibility is about passing requests, not transforming objects
- Think of it as a "try this, if not try that" pattern
