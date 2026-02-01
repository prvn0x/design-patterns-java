# Facade Design Pattern

## Overview

The Facade pattern provides a unified, simplified interface to a complex subsystem. It defines a higher-level interface that makes the subsystem easier to use by wrapping a complicated system with a simpler interface.

## Problem Statement

When working with complex subsystems or libraries:
- Clients need to interact with many different classes
- Complex dependencies between subsystem classes
- Difficult for clients to understand and use the subsystem
- Tight coupling between client and subsystem implementation
- Too much knowledge required to use the subsystem

**Example:** Processing an order requires coordinating multiple services (payment, inventory, invoice, notification), creating complexity for clients.

## Solution

The Facade pattern solves this by:
1. Creating a facade class that provides a simple interface
2. Facade delegates client requests to appropriate subsystem objects
3. Clients interact only with the facade
4. Hides complexity and implementation details from clients
5. Provides a single entry point to the subsystem

## UML Structure

```
Client
  |
  uses --> Facade
             |
             coordinates --> SubsystemClass1
             |             |-- operation1()
             |
             coordinates --> SubsystemClass2
             |             |-- operation2()
             |
             coordinates --> SubsystemClass3
                           |-- operation3()
```

## Implementation Example

### Order Processing System

Located in: `src/OrderProcessingSystem/`

**Problem:** Processing an order involves multiple complex steps across different services. Client shouldn't need to know about all these details.

**Components:**

**Subsystem Classes:**
- `ProductService` - Validates product availability
- `PaymentService` - Processes payment
- `InvoiceService` - Generates invoice
- `NotificationService` - Sends order confirmation

**Facade:**
- `OrderFacade` - Provides simple `processOrder()` method
  - Coordinates all subsystem services
  - Handles the complete order workflow
  - Hides complexity from client

**Architecture:**
```
Client
  |
  calls processOrder()
  |
  v
OrderFacade
  |
  |-- delegates --> ProductService.validateProduct()
  |-- delegates --> PaymentService.processPayment()
  |-- delegates --> InvoiceService.generateInvoice()
  |-- delegates --> NotificationService.sendConfirmation()
```

**Without Facade (Complex):**
```java
// Client needs to know and coordinate all services
ProductService productService = new ProductService();
PaymentService paymentService = new PaymentService();
InvoiceService invoiceService = new InvoiceService();
NotificationService notificationService = new NotificationService();

// Client must coordinate the workflow
productService.validateProduct(productId);
paymentService.processPayment(amount);
invoiceService.generateInvoice(orderId);
notificationService.sendOrderConfirmation(orderId);
```

**With Facade (Simple):**
```java
// Client uses simple facade interface
OrderFacade orderFacade = new OrderFacade();
orderFacade.processOrder(orderId, amount);

// Facade handles all complexity internally
```

## When to Use

- When you want to provide a simple interface to a complex subsystem
- When there are many dependencies between clients and implementation classes
- When you want to layer your subsystems
- When you need to reduce coupling between subsystem and clients
- When you want to wrap a poorly designed collection of APIs
- For simplifying third-party library usage
- When subsystem is complex but most clients need only part of it

## Benefits

1. **Simplified Interface** - Easy-to-use interface for complex subsystem
2. **Decoupling** - Isolates clients from subsystem components
3. **Reduced Dependencies** - Clients depend only on facade
4. **Layered Architecture** - Promotes subsystem independence
5. **Easier Testing** - Can mock facade for unit tests
6. **Flexibility** - Can change subsystem without affecting clients
7. **Improved Maintainability** - Changes localized to subsystem

## Drawbacks

1. **God Object Risk** - Facade can become too large and complex
2. **Limited Functionality** - May not expose all subsystem features
3. **Additional Layer** - Adds another level of abstraction
4. **Tight Coupling to Facade** - Clients depend on facade

## Real-World Use Cases

- **Database Frameworks** - JDBC, Hibernate simplify database operations
- **Web Services** - REST API facades over complex backend systems
- **Computer Systems** - Operating system provides facade over hardware
- **Media Libraries** - ffmpeg library facades for video processing
- **E-commerce** - Checkout process coordinating payment, inventory, shipping
- **Home Automation** - Single interface to control multiple devices
- **Compiler Systems** - Front-end facade for lexer, parser, semantic analyzer
- **Game Engines** - Simplified API over complex rendering, physics, audio
- **Logging Frameworks** - SLF4J facade over multiple logging implementations
- **Cloud Services** - AWS SDK provides facade over complex REST APIs

## Facade vs Adapter vs Decorator

| Pattern | Purpose | Structure |
|---------|---------|-----------|
| Facade | Simplify complex subsystem | One-to-many (facade to subsystems) |
| Adapter | Make incompatible interfaces compatible | One-to-one (adapter to adaptee) |
| Decorator | Add responsibilities to objects | Wraps single object |

## Code Example

```java
// Subsystem classes
class PaymentService {
    public void processPayment(int amount) {
        System.out.println("Processing payment: $" + amount);
    }
}

class InvoiceService {
    public void generateInvoice(int orderId) {
        System.out.println("Generating invoice for order: " + orderId);
    }
}

class NotificationService {
    public void sendOrderConfirmation(int orderId) {
        System.out.println("Sending confirmation for order: " + orderId);
    }
}

// Facade
class OrderFacade {
    private PaymentService paymentService;
    private InvoiceService invoiceService;
    private NotificationService notificationService;

    public OrderFacade() {
        this.paymentService = new PaymentService();
        this.invoiceService = new InvoiceService();
        this.notificationService = new NotificationService();
    }

    // Simple interface hiding complexity
    public void processOrder(int orderId, int amount) {
        System.out.println("Processing order: " + orderId);
        paymentService.processPayment(amount);
        invoiceService.generateInvoice(orderId);
        notificationService.sendOrderConfirmation(orderId);
        System.out.println("Order processed successfully!");
    }
}

// Client code
public class Main {
    public static void main(String[] args) {
        OrderFacade orderFacade = new OrderFacade();
        orderFacade.processOrder(12345, 250);
    }
}
```

## How to Run

```bash
# Navigate to the directory
cd "Facade Design Pattern/src/OrderProcessingSystem"

# Compile all Java files
javac *.java

# Run the demo
java OrderProcessingSystem.Main
```

## Design Guidelines

### Good Facade Design
- Keep interface simple and focused
- Don't expose all subsystem functionality
- Allow advanced users to access subsystem directly
- One facade per subsystem
- Stateless when possible

### Bad Facade Design
- Trying to hide too much
- Becoming a god object
- Adding business logic to facade
- Making facade a required dependency

## Advanced Usage

### Multiple Facades
```java
// Different facades for different client needs
class SimplifiedOrderFacade {
    public void quickOrder(int orderId, int amount) {
        // Minimal workflow
    }
}

class AdvancedOrderFacade {
    public void customOrder(OrderDetails details) {
        // Complete workflow with options
    }
}
```

### Facade with Dependency Injection
```java
class OrderFacade {
    private final PaymentService paymentService;
    private final InvoiceService invoiceService;

    public OrderFacade(PaymentService payment, InvoiceService invoice) {
        this.paymentService = payment;
        this.invoiceService = invoice;
    }
}
```

## Related Patterns

- **Abstract Factory** - Can provide interface for creating subsystems
- **Mediator** - Similar but coordinates communication between components
- **Singleton** - Facade is often implemented as singleton
- **Adapter** - Facade simplifies, adapter makes compatible

## Facade in Modern Development

- **Microservices** - API Gateway acts as facade
- **Backend for Frontend (BFF)** - Facade pattern for client-specific APIs
- **SDK Libraries** - Simplify complex API interactions
- **Wrapper Classes** - Java's Collections facade over arrays

## Key Takeaways

- Simplifies complex subsystems with unified interface
- Reduces coupling between clients and subsystems
- Doesn't prevent accessing subsystem directly
- Essential for creating clean architectural layers
- Think "simple interface over complexity"
- Facade is about simplification, not hiding
- One of the most commonly used structural patterns
- Remember: Facade doesn't add functionality, it simplifies access
- Client can still access subsystem directly if needed
